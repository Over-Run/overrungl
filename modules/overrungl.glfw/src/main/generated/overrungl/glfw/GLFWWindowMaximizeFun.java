// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*GLFWWindowMaximizeFun)(GLFWwindow* window, GLFWboolean maximized)")
@FunctionalInterface
public interface GLFWWindowMaximizeFun {
    UpcallBinder<GLFWWindowMaximizeFun> $ = ffmUpcall(GLFWWindowMaximizeFun.class);
    void invoke(@FFMNullable MemorySegment window, @FFMBooleanInt boolean maximized);
}
