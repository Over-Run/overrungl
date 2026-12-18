// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*GLFWMonitorFun)(GLFWmonitor* monitor, int event)")
@FunctionalInterface
public interface GLFWMonitorFun {
    UpcallBinder<GLFWMonitorFun> $ = ffmUpcall(GLFWMonitorFun.class);
    void invoke(@FFMNullable MemorySegment monitor, int event);
}
