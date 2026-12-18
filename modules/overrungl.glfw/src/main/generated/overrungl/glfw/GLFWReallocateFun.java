// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void* (*GLFWReallocateFun)(void* block, size_t size, void* user)")
@FunctionalInterface
public interface GLFWReallocateFun {
    UpcallBinder<GLFWReallocateFun> $ = ffmUpcall(GLFWReallocateFun.class);
    MemorySegment invoke(@FFMNullable MemorySegment block, @FFMCLong long size, @FFMNullable MemorySegment user);
}
