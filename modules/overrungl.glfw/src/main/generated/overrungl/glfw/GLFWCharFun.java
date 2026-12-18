// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*GLFWCharFun)(GLFWwindow* window, unsigned int codepoint)")
@FunctionalInterface
public interface GLFWCharFun {
    UpcallBinder<GLFWCharFun> $ = ffmUpcall(GLFWCharFun.class);
    void invoke(@FFMNullable MemorySegment window, int codepoint);
}
