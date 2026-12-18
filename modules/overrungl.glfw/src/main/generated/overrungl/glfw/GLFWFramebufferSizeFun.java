// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*GLFWFramebufferSizeFun)(GLFWwindow* window, int width, int height)")
@FunctionalInterface
public interface GLFWFramebufferSizeFun {
    UpcallBinder<GLFWFramebufferSizeFun> $ = ffmUpcall(GLFWFramebufferSizeFun.class);
    void invoke(@FFMNullable MemorySegment window, int width, int height);
}
