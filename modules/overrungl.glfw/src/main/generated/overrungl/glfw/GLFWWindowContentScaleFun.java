// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*GLFWWindowContentScaleFun)(GLFWwindow* window, float xscale, float yscale)")
@FunctionalInterface
public interface GLFWWindowContentScaleFun {
    UpcallBinder<GLFWWindowContentScaleFun> $ = ffmUpcall(GLFWWindowContentScaleFun.class);
    void invoke(@FFMNullable MemorySegment window, float xscale, float yscale);
}
