// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*GLFWCursorPosFun)(GLFWwindow* window, double xpos, double ypos)")
@FunctionalInterface
public interface GLFWCursorPosFun {
    UpcallBinder<GLFWCursorPosFun> $ = ffmUpcall(GLFWCursorPosFun.class);
    void invoke(@FFMNullable MemorySegment window, double xpos, double ypos);
}
