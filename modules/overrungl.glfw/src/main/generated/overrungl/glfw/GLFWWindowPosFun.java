// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*GLFWWindowPosFun)(GLFWwindow* window, int xpos, int ypos)")
@FunctionalInterface
public interface GLFWWindowPosFun {
    UpcallBinder<GLFWWindowPosFun> $ = ffmUpcall(GLFWWindowPosFun.class);
    void invoke(@FFMNullable MemorySegment window, int xpos, int ypos);
}
