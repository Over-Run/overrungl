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

package overrungl.demo.opengl;

import org.lwjgl.system.SegmentStack;
import overrungl.demo.util.IOUtil;
import overrungl.glfw.GLFWErrorCallback;
import overrungl.opengl.GL;
import overrungl.opengl.GL30;
import overrungl.util.MemoryUtil;

import java.io.IOException;
import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import static java.lang.foreign.ValueLayout.*;
import static overrungl.demo.Libraries.glfw;
import static overrungl.demo.Libraries.stbi;
import static overrungl.demo.util.IntSegmentConsumer.glDelete;
import static overrungl.demo.util.IntSegmentConsumer.glGen;
import static overrungl.glfw.GLFW.*;
import static overrungl.opengl.GL30.*;
import static overrungl.stb.STBImage.STBI_rgb;

/**
 * Tests OpenGL 3.0 vertex arrays
 *
 * @author squid233
 * @since 0.1.0
 */
public final class GL30Test {
    private Arena windowArena;
    private MemorySegment window;
    private GL30 gl;
    private int program;
    private int colorFactor;
    private int vao, vbo, ebo;
    private int tex;

    public void run() {
        try (var arena = Arena.ofShared()) {
            init();
            load(arena);
        }
        loop();

        gl.DeleteProgram(program);
        glDelete(vao, gl::DeleteVertexArrays);
        glDelete(vbo, gl::DeleteBuffers);
        glDelete(ebo, gl::DeleteBuffers);
        glDelete(tex, gl::DeleteTextures);

        glfw.DestroyWindow(window);
        windowArena.close();

        glfw.Terminate();
        glfw.SetErrorCallback(MemorySegment.NULL);
    }

    private void init() {
        glfw.SetErrorCallback(Arena.global(), GLFWErrorCallback.createPrint());
        if (!glfw.Init()) throw new IllegalStateException("Unable to initialize GLFW");
        glfw.DefaultWindowHints();
        glfw.WindowHint(GLFW_VISIBLE, GLFW_FALSE);
        glfw.WindowHint(GLFW_RESIZABLE, GLFW_TRUE);
        windowArena = Arena.ofConfined();
        window = glfw.CreateWindow(640, 480, MemoryUtil.allocString("OpenGL 3.0"), MemorySegment.NULL, MemorySegment.NULL);
        if (MemoryUtil.isNullPointer(window)) throw new IllegalStateException("Failed to create the GLFW window");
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

    private void load(Arena arena) {
        gl = GL.load(GL30.class, glfw::GetProcAddress);

        gl.ClearColor(0.4f, 0.6f, 0.9f, 1.0f);

        tex = glGen(gl::GenTextures);
        gl.BindTexture(GL_TEXTURE_2D, tex);
        gl.TexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_NEAREST);
        gl.TexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
        try (SegmentStack stack = SegmentStack.stackPush()) {
            var px = stack.allocate(JAVA_INT);
            var py = stack.allocate(JAVA_INT);
            var pc = stack.allocate(JAVA_INT);
            MemorySegment buffer = IOUtil.ioResourceToSegment(arena, "image.png");
            var data = stbi.load_from_memory(
                buffer,
                Math.toIntExact(buffer.byteSize()),
                px,
                py,
                pc,
                STBI_rgb
            );
            gl.TexImage2D(GL_TEXTURE_2D,
                0,
                GL_RGB,
                px.get(JAVA_INT, 0),
                py.get(JAVA_INT, 0),
                0,
                GL_RGB,
                GL_UNSIGNED_BYTE,
                data);
            stbi.image_free(data);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        gl.BindTexture(GL_TEXTURE_2D, 0);
        program = gl.CreateProgram();
        int vsh = gl.CreateShader(GL_VERTEX_SHADER);
        int fsh = gl.CreateShader(GL_FRAGMENT_SHADER);
        try (SegmentStack stack = SegmentStack.stackPush()) {
            gl.ShaderSource(vsh, 1, stack.allocateFrom(ADDRESS, stack.allocateFrom("""
                #version 130

                in vec3 position;
                in vec2 uv;

                out vec2 texCoord;

                void main() {
                    gl_Position = vec4(position, 1.0);
                    texCoord = uv;
                }
                """)), MemorySegment.NULL);
            gl.ShaderSource(fsh, 1, stack.allocateFrom(ADDRESS, stack.allocateFrom("""
                #version 130

                in vec2 texCoord;

                out vec4 fragColor;

                uniform sampler2D sampler;
                uniform float colorFactor;

                void main() {
                    fragColor = colorFactor * texture(sampler, texCoord);
                }
                """)), MemorySegment.NULL);
        }
        gl.CompileShader(vsh);
        gl.CompileShader(fsh);
        gl.AttachShader(program, vsh);
        gl.AttachShader(program, fsh);
        gl.BindAttribLocation(program, 0, MemoryUtil.allocString("position"));
        gl.BindAttribLocation(program, 1, MemoryUtil.allocString("uv"));
        gl.LinkProgram(program);
        gl.DetachShader(program, vsh);
        gl.DetachShader(program, fsh);
        gl.DeleteShader(vsh);
        gl.DeleteShader(fsh);
        gl.UseProgram(program);
        gl.Uniform1i(gl.GetUniformLocation(program, MemoryUtil.allocString("sampler")), 0);
        gl.UseProgram(0);

        vao = glGen(gl::GenVertexArrays);
        gl.BindVertexArray(vao);
        vbo = glGen(gl::GenBuffers);
        gl.BindBuffer(GL_ARRAY_BUFFER, vbo);
        MemorySegment segment = arena.allocateFrom(JAVA_FLOAT,
            // Vertex          UV
            -0.5f, 0.5f, 0.0f, 0.0f, 0.0f,
            -0.5f, -0.5f, 0.0f, 0.0f, 1.0f,
            0.5f, -0.5f, 0.0f, 1.0f, 1.0f,
            0.5f, 0.5f, 0.0f, 1.0f, 0.0f
        );
        gl.BufferData(GL_ARRAY_BUFFER, segment.byteSize(), segment, GL_STATIC_DRAW);
        ebo = glGen(gl::GenBuffers);
        gl.BindBuffer(GL_ELEMENT_ARRAY_BUFFER, ebo);
        MemorySegment segment1 = arena.allocateFrom(JAVA_BYTE, new byte[]{
            0, 1, 2, 0, 2, 3
        });
        gl.BufferData(GL_ELEMENT_ARRAY_BUFFER, segment1.byteSize(), segment1, GL_STATIC_DRAW);
        gl.EnableVertexAttribArray(0);
        gl.EnableVertexAttribArray(1);
        gl.VertexAttribPointer(0, 3, GL_FLOAT, false, 20, MemorySegment.NULL);
        gl.VertexAttribPointer(1, 2, GL_FLOAT, false, 20, MemorySegment.ofAddress(12));
        gl.BindBuffer(GL_ARRAY_BUFFER, 0);
        gl.BindVertexArray(0);

        colorFactor = gl.GetUniformLocation(program, MemoryUtil.allocString("colorFactor"));
    }

    private void loop() {
        while (!glfw.WindowShouldClose(window)) {
            gl.Clear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);

            // Draw triangle
            gl.BindTexture(GL_TEXTURE_2D, tex);
            gl.UseProgram(program);
            gl.Uniform1f(colorFactor, (float) ((Math.sin(glfw.GetTime() * 2) + 1 * 0.5) * 0.6 + 0.4));
            gl.BindVertexArray(vao);
            gl.DrawElements(GL_TRIANGLES, 6, GL_UNSIGNED_BYTE, MemorySegment.NULL);
            gl.BindVertexArray(0);
            gl.UseProgram(0);
            gl.BindTexture(GL_TEXTURE_2D, 0);

            glfw.SwapBuffers(window);

            glfw.PollEvents();
        }
    }

    static void main() {
        new GL30Test().run();
    }
}
