// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void* (*GLFWAllocateFun)(size_t size, void* user)")
@FunctionalInterface
public interface GLFWAllocateFun {
    UpcallBinder<GLFWAllocateFun> $ = ffmUpcall(GLFWAllocateFun.class);
    MemorySegment invoke(@FFMCLong long size, @FFMNullable MemorySegment user);
}
