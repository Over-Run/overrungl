// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*GLFWDeallocateFun)(void* block, void* user)")
@FunctionalInterface
public interface GLFWDeallocateFun {
    UpcallBinder<GLFWDeallocateFun> $ = ffmUpcall(GLFWDeallocateFun.class);
    void invoke(@FFMNullable MemorySegment block, @FFMNullable MemorySegment user);
}
