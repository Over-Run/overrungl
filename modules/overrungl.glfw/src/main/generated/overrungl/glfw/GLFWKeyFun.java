// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*GLFWKeyFun)(GLFWwindow* window, int key, int scancode, int action, int mods)")
@FunctionalInterface
public interface GLFWKeyFun {
    UpcallBinder<GLFWKeyFun> $ = ffmUpcall(GLFWKeyFun.class);
    void invoke(@FFMNullable MemorySegment window, int key, int scancode, int action, int mods);
}
