// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*GLFWScrollFun)(GLFWwindow* window, double xoffset, double yoffset)")
@FunctionalInterface
public interface GLFWScrollFun {
    UpcallBinder<GLFWScrollFun> $ = ffmUpcall(GLFWScrollFun.class);
    void invoke(@FFMNullable MemorySegment window, double xoffset, double yoffset);
}
