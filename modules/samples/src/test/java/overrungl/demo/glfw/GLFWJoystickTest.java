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

import overrungl.glfw.*;
import overrungl.util.MemoryUtil;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;

import static overrungl.demo.Libraries.glfw;
import static overrungl.glfw.GLFW.*;

/**
 * Tests GLFW joystick
 *
 * @author squid233
 * @since 0.1.0
 */
public final class GLFWJoystickTest {
    private Arena windowArena;
    private MemorySegment window;

    public void run() {
        init();
        loop();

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
        glfw.WindowHint(GLFW_CLIENT_API, GLFW_NO_API);
        windowArena = Arena.ofConfined();
        window = glfw.CreateWindow(200, 100, MemoryUtil.allocString("Holder"), MemorySegment.NULL, MemorySegment.NULL);
        if (MemoryUtil.isNullPointer(window)) throw new IllegalStateException("Failed to create the GLFW window");
        glfw.SetKeyCallback(windowArena, window, (_, key, _, action, _) -> {
            if (key == GLFW_KEY_ESCAPE && action == GLFW_RELEASE) {
                glfw.SetWindowShouldClose(window, true);
            }
        });
        glfw.SetJoystickCallback(Arena.global(), (jid, event) -> {
            switch (event) {
                case GLFW_CONNECTED -> {
                    boolean isGamepad = glfw.JoystickIsGamepad(jid);
                    var prefix = isGamepad ? "Gamepad " : "Joystick ";
                    System.out.println(prefix + jid + ": \"" + (isGamepad ? glfw.GetGamepadName(jid) : glfw.GetJoystickName(jid)) + "\" has connected");
                }
                case GLFW_DISCONNECTED -> System.out.println("Joystick " + jid + " has disconnected");
            }
        });

        glfw.ShowWindow(window);
    }

    private void loop() {
        try (Arena arena = Arena.ofConfined()) {
            var states = new GLFWGamepadState[GLFW_JOYSTICK_LAST + 1];
            for (int i = 0; i < states.length; i++) {
                states[i] = GLFWGamepadState.$.allocate(arena);
            }
            while (!glfw.WindowShouldClose(window)) {
                for (int i = 0; i <= GLFW_JOYSTICK_LAST; i++) {
                    if (glfw.JoystickPresent(i)) {
                        if (glfw.JoystickIsGamepad(i)) {
                            var state = states[i];
                            if (glfw.GetGamepadState(i, state)) {
                                System.out.printf("""
                                        Get gamepad state for [jid=%d,name=%s] successful:
                                        Buttons: [A(Cross)=%d, B(Circle)=%d, X(Square)=%d, Y(Triangle)=%d,
                                        Left bumper=%d, Right bumper=%d, Back=%d, Start=%d,
                                        Guide=%d, Left thumb=%d, Right thumb=%d,
                                        DPAD(up=%d, right=%d, down=%d, left=%d)],
                                        Axis: [Left(x=%f, y=%f), Right(x=%f, y=%f), Trigger(left=%f, right%f)]
                                        %n""",
                                    i,
                                    glfw.GetGamepadName(i),
                                    gpsButton(state, GLFW_GAMEPAD_BUTTON_A),
                                    gpsButton(state, GLFW_GAMEPAD_BUTTON_B),
                                    gpsButton(state, GLFW_GAMEPAD_BUTTON_X),
                                    gpsButton(state, GLFW_GAMEPAD_BUTTON_Y),
                                    gpsButton(state, GLFW_GAMEPAD_BUTTON_LEFT_BUMPER),
                                    gpsButton(state, GLFW_GAMEPAD_BUTTON_RIGHT_BUMPER),
                                    gpsButton(state, GLFW_GAMEPAD_BUTTON_BACK),
                                    gpsButton(state, GLFW_GAMEPAD_BUTTON_START),
                                    gpsButton(state, GLFW_GAMEPAD_BUTTON_GUIDE),
                                    gpsButton(state, GLFW_GAMEPAD_BUTTON_LEFT_THUMB),
                                    gpsButton(state, GLFW_GAMEPAD_BUTTON_RIGHT_THUMB),
                                    gpsButton(state, GLFW_GAMEPAD_BUTTON_DPAD_UP),
                                    gpsButton(state, GLFW_GAMEPAD_BUTTON_DPAD_RIGHT),
                                    gpsButton(state, GLFW_GAMEPAD_BUTTON_DPAD_DOWN),
                                    gpsButton(state, GLFW_GAMEPAD_BUTTON_DPAD_LEFT),
                                    gpsAxe(state, GLFW_GAMEPAD_AXIS_LEFT_X),
                                    gpsAxe(state, GLFW_GAMEPAD_AXIS_LEFT_Y),
                                    gpsAxe(state, GLFW_GAMEPAD_AXIS_RIGHT_X),
                                    gpsAxe(state, GLFW_GAMEPAD_AXIS_RIGHT_Y),
                                    gpsAxe(state, GLFW_GAMEPAD_AXIS_LEFT_TRIGGER),
                                    gpsAxe(state, GLFW_GAMEPAD_AXIS_RIGHT_TRIGGER));
                            }
                        }
                    }
                }
                glfw.WaitEventsTimeout(3);
            }
        }
    }

    private static byte gpsButton(GLFWGamepadState state, int button) {
        return state.buttons().getAtIndex(ValueLayout.JAVA_BYTE, button);
    }

    private static float gpsAxe(GLFWGamepadState state, int axis) {
        return state.axes().getAtIndex(ValueLayout.JAVA_FLOAT, axis);
    }

    static void main() {
        new GLFWJoystickTest().run();
    }
}
