// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*GLFWWindowFocusFun)(GLFWwindow* window, GLFWboolean focused)")
@FunctionalInterface
public interface GLFWWindowFocusFun {
    UpcallBinder<GLFWWindowFocusFun> $ = ffmUpcall(GLFWWindowFocusFun.class);
    void invoke(@FFMNullable MemorySegment window, @FFMBooleanInt boolean focused);
}
