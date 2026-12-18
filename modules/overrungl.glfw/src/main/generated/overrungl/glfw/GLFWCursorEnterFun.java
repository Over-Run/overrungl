// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*GLFWCursorEnterFun)(GLFWwindow* window, GLFWboolean entered)")
@FunctionalInterface
public interface GLFWCursorEnterFun {
    UpcallBinder<GLFWCursorEnterFun> $ = ffmUpcall(GLFWCursorEnterFun.class);
    void invoke(@FFMNullable MemorySegment window, @FFMBooleanInt boolean entered);
}
