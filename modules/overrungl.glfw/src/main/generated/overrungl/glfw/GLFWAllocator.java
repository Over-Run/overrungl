// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct GLFWAllocator {
        GLFWallocatefun allocate;
        GLFWreallocatefun reallocate;
        GLFWdeallocatefun deallocate;
        void* user;
    }""")
public interface GLFWAllocator {
    StructBinder<GLFWAllocator> $ = ffmStruct(GLFWAllocator.class)
        .m("allocate", opaque.p().typedef("GLFWAllocateFun"))
        .m("reallocate", opaque.p().typedef("GLFWReallocateFun"))
        .m("deallocate", opaque.p().typedef("GLFWDeallocateFun"))
        .m("user", opaque.p())
        .build();
    MemorySegment allocate();
    MemorySegment reallocate();
    MemorySegment deallocate();
    MemorySegment user();
    GLFWAllocator allocate(@FFMNullable MemorySegment allocate);
    GLFWAllocator reallocate(@FFMNullable MemorySegment reallocate);
    GLFWAllocator deallocate(@FFMNullable MemorySegment deallocate);
    GLFWAllocator user(@FFMNullable MemorySegment user);
}
