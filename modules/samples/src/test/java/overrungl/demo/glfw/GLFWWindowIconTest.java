/*
 * MIT License
 *
 * Copyright (c) 2022-2026 Overrun Organization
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

package overrungl.demo.glfw;

import org.lwjgl.system.SegmentStack;
import overrungl.demo.util.IOUtil;
import overrungl.glfw.GLFWErrorCallback;
import overrungl.glfw.GLFWImage;
import overrungl.opengl.GL;
import overrungl.opengl.GL10;
import overrungl.util.MemoryUtil;

import java.io.IOException;
import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static java.lang.foreign.ValueLayout.JAVA_INT;
import static overrungl.demo.Libraries.glfw;
import static overrungl.demo.Libraries.stbi;
import static overrungl.glfw.GLFW.*;
import static overrungl.opengl.GL10.GL_COLOR_BUFFER_BIT;
import static overrungl.opengl.GL10.GL_DEPTH_BUFFER_BIT;
import static overrungl.stb.STBImage.STBI_rgb_alpha;

/**
 * Tests GLFW window icon and STB image
 *
 * @author squid233
 * @since 0.1.0
 */
public final class GLFWWindowIconTest {
    private Arena windowArena;
    private MemorySegment window;
    private GL10 gl;

    public void run() {
        try (var arena = Arena.ofShared()) {
            init(arena);
            load();
        }
        loop();

        glfw.DestroyWindow(window);
        windowArena.close();

        glfw.Terminate();
        glfw.SetErrorCallback(MemorySegment.NULL);
    }

    private void init(Arena arena) {
        glfw.SetErrorCallback(Arena.global(), GLFWErrorCallback.createPrint());
        if (!glfw.Init()) throw new IllegalStateException("Unable to initialize GLFW");
        glfw.DefaultWindowHints();
        glfw.WindowHint(GLFW_VISIBLE, GLFW_FALSE);
        glfw.WindowHint(GLFW_RESIZABLE, GLFW_TRUE);
        windowArena = Arena.ofConfined();
        window = glfw.CreateWindow(300, 300, MemoryUtil.allocString("Hello World!"), MemorySegment.NULL, MemorySegment.NULL);
        if (MemoryUtil.isNullPointer(window)) throw new IllegalStateException("Failed to create the GLFW window");

        try {
            var px = arena.allocate(JAVA_INT);
            var py = arena.allocate(JAVA_INT);
            var pc = arena.allocate(JAVA_INT);
            MemorySegment buffer = IOUtil.ioResourceToSegment(arena, "image.png");
            var data = stbi.load_from_memory(
                buffer, Math.toIntExact(buffer.byteSize()),
                px, py, pc, STBI_rgb_alpha
            );
            glfw.SetWindowIcon(window, 1, GLFWImage.$.allocate(arena)
                .width(px.get(JAVA_INT, 0))
                .height(py.get(JAVA_INT, 0))
                .pixels(data));
            stbi.image_free(data);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        glfw.SetKeyCallback(windowArena, window, (_, key, _, action, _) -> {
            if (key == GLFW_KEY_ESCAPE && action == GLFW_RELEASE) {
                glfw.SetWindowShouldClose(window, true);
            }
        });
        glfw.SetFramebufferSizeCallback(windowArena, window, (_, width, height) ->
            gl.Viewport(0, 0, width, height));
        var vidMode = glfw.GetVideoMode(glfw.GetPrimaryMonitor());
        if (vidMode != null) {
            try (var stack = SegmentStack.stackPush()) {
                MemorySegment width = stack.allocate(JAVA_INT);
                MemorySegment height = stack.allocate(JAVA_INT);
                glfw.GetWindowSize(window, width, height);
                glfw.SetWindowPos(
                    window,
                    (vidMode.width() - width.get(JAVA_INT, 0)) / 2,
                    (vidMode.height() - height.get(JAVA_INT, 0)) / 2
                );
            }
        }

        glfw.MakeContextCurrent(window);
        glfw.SwapInterval(1);

        glfw.ShowWindow(window);
    }

    private void load() {
        gl = GL.load(GL10.class, glfw::GetProcAddress);

        gl.ClearColor(0.4f, 0.6f, 0.9f, 1.0f);
    }

    private void loop() {
        while (!glfw.WindowShouldClose(window)) {
            gl.Clear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);

            glfw.SwapBuffers(window);

            glfw.PollEvents();
        }
    }

    static void main() {
        new GLFWWindowIconTest().run();
    }
}
