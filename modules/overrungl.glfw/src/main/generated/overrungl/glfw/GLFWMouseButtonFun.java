// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*GLFWMouseButtonFun)(GLFWwindow* window, int button, int action, int mods)")
@FunctionalInterface
public interface GLFWMouseButtonFun {
    UpcallBinder<GLFWMouseButtonFun> $ = ffmUpcall(GLFWMouseButtonFun.class);
    void invoke(@FFMNullable MemorySegment window, int button, int action, int mods);
}
