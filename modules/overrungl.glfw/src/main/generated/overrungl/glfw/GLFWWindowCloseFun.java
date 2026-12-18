// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*GLFWWindowCloseFun)(GLFWwindow* window)")
@FunctionalInterface
public interface GLFWWindowCloseFun {
    UpcallBinder<GLFWWindowCloseFun> $ = ffmUpcall(GLFWWindowCloseFun.class);
    void invoke(@FFMNullable MemorySegment window);
}
