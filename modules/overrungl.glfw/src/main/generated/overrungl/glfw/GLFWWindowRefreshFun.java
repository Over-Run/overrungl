// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*GLFWWindowRefreshFun)(GLFWwindow* window)")
@FunctionalInterface
public interface GLFWWindowRefreshFun {
    UpcallBinder<GLFWWindowRefreshFun> $ = ffmUpcall(GLFWWindowRefreshFun.class);
    void invoke(@FFMNullable MemorySegment window);
}
