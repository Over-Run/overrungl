/*
 * MIT License
 *
 * Copyright (c) 2024-2026 Overrun Organization
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

import overrungl.glfw.GLFW;
import overrungl.glfw.GLFWErrorCallback;
import overrungl.opengl.GL;
import overrungl.opengl.GL10;
import overrungl.util.MemoryUtil;

import static overrungl.glfw.GLFW.*;
import static overrungl.opengl.GL10.GL_COLOR_BUFFER_BIT;
import static overrungl.opengl.GL10.GL_DEPTH_BUFFER_BIT;

static final int INIT_WIDTH = 300;
static final int INIT_HEIGHT = 300;
static final GLFW glfw = GLFW.load();
/// The arena of the window
Arena windowArena = null;
/// The window handle
MemorySegment window = MemorySegment.NULL;
/// The OpenGL context.
/// We use scoped value to ensure OpenGL functions only be called from main thread
static final ScopedValue<GL10> GL_VALUE = ScopedValue.newInstance();

void start() {
    // Set up an error callback. The default implementation
    // will print the error message in System.err.
    // We simply use a global arena to manage the upcall stub.
    glfw.SetErrorCallback(Arena.global(), GLFWErrorCallback.createPrint());

    // Initialize GLFW. Most GLFW functions will not work before doing this.
    // If you are using Kotlin, you can use the builtin check function
    if (!glfw.Init()) {
        throw new IllegalStateException("Failed to initialize GLFW");
    }

    // Configure GLFW
    // optional, the current window hints are already the default
    glfw.DefaultWindowHints();
    // the window will be resizable
    glfw.WindowHint(GLFW_RESIZABLE, GLFW_TRUE);

    // Get the resolution of the primary monitor
    var vidMode = glfw.GetVideoMode(glfw.GetPrimaryMonitor());
    if (vidMode != null) {
        // Center the window
        glfw.WindowHint(GLFW_POSITION_X, (vidMode.width() - INIT_WIDTH) / 2);
        glfw.WindowHint(GLFW_POSITION_Y, (vidMode.height() - INIT_HEIGHT) / 2);
    }

    // The window arena for us to create window callbacks.
    // Callbacks cannot be accessed on other threads, so we use confined arena.
    windowArena = Arena.ofConfined();
    // Create the window
    // As glfwCreateWindow copies the string,
    // we can use MemoryUtil::allocString to allocate a string managed with GC.
    window = glfw.CreateWindow(INIT_WIDTH, INIT_HEIGHT, MemoryUtil.allocString("Hello World!"), MemorySegment.NULL, MemorySegment.NULL);
    if (MemoryUtil.isNullPointer(window)) {
        throw new IllegalStateException("Failed to create the GLFW window");
    }

    // Set up a key callback. It will be called every time a key is pressed, repeated or released.
    glfw.SetKeyCallback(windowArena, window, (handle, key, _, action, _) -> {
        if (key == GLFW_KEY_ESCAPE && action == GLFW_RELEASE) {
            // We will detect this in the rendering loop
            glfw.SetWindowShouldClose(handle, true);
        }
    });
    glfw.SetFramebufferSizeCallback(windowArena, window, (_, width, height) -> {
        // Resize the viewport
        if (GL_VALUE.isBound()) {
            GL_VALUE.get().Viewport(0, 0, width, height);
        }
    });

    // Make the OpenGL context current
    glfw.MakeContextCurrent(window);
    // Enable v-sync
    glfw.SwapInterval(1);

    // Load OpenGL capabilities with GLFW.
    // This uses core profile, which cannot access deprecated and removed functions.
    ScopedValue.where(GL_VALUE, GL.load(GL10.class, glfw::GetProcAddress))
        .run(() -> {
            initGL();
            run();
        });
}

void initGL() {
    var gl = GL_VALUE.get();
    // Set the clear color
    gl.ClearColor(0.4f, 0.6f, 0.9f, 1.0f);
}

void run() {
    // Run the rendering loop until the user has attempted to close
    // the window or has pressed the ESCAPE key.
    while (!glfw.WindowShouldClose(window)) {
        // Poll for window events. The key callback above will only be
        // invoked during this call.
        glfw.PollEvents();
        render();
    }
}

void render() {
    var gl = GL_VALUE.get();
    // clear the framebuffer
    gl.Clear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
    // swap the color buffers
    glfw.SwapBuffers(window);
}

void dispose() {
    // Destroy the window
    glfw.DestroyWindow(window);
    // Closes the window arena, which also releases callbacks
    windowArena.close();

    // Terminate GLFW
    glfw.Terminate();
}

void main() {
    try {
        start();
    } finally {
        dispose();
    }
}
