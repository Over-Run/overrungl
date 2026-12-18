// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*GLFWErrorFun)(int error_code, const char* description)")
@FunctionalInterface
public interface GLFWErrorFun {
    UpcallBinder<GLFWErrorFun> $ = ffmUpcall(GLFWErrorFun.class);
    void invoke(int error_code, @FFMNullable MemorySegment description);
}
