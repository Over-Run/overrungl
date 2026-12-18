// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*GLFWDropFun)(GLFWwindow* window, int path_count, const char** paths)")
@FunctionalInterface
public interface GLFWDropFun {
    UpcallBinder<GLFWDropFun> $ = ffmUpcall(GLFWDropFun.class);
    void invoke(@FFMNullable MemorySegment window, int path_count, @FFMNullable MemorySegment paths);
}
