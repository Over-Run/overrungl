// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*GLFWWindowIconifyFun)(GLFWwindow* window, GLFWboolean iconified)")
@FunctionalInterface
public interface GLFWWindowIconifyFun {
    UpcallBinder<GLFWWindowIconifyFun> $ = ffmUpcall(GLFWWindowIconifyFun.class);
    void invoke(@FFMNullable MemorySegment window, @FFMBooleanInt boolean iconified);
}
