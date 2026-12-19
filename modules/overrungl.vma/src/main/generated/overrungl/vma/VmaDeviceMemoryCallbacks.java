// This file is auto-generated. DO NOT EDIT!
package overrungl.vma;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct VmaDeviceMemoryCallbacks {
        PFN_vmaAllocateDeviceMemoryFunction pfnAllocate;
        PFN_vmaFreeDeviceMemoryFunction pfnFree;
        void* pUserData;
    }""")
public interface VmaDeviceMemoryCallbacks {
    StructBinder<VmaDeviceMemoryCallbacks> $ = ffmStruct(VmaDeviceMemoryCallbacks.class)
        .m("pfnAllocate", opaque.p().typedef("VmaAllocateDeviceMemoryFunction"))
        .m("pfnFree", opaque.p().typedef("VmaFreeDeviceMemoryFunction"))
        .m("pUserData", opaque.p())
        .build();
    MemorySegment pfnAllocate();
    MemorySegment pfnFree();
    MemorySegment pUserData();
    VmaDeviceMemoryCallbacks pfnAllocate(@FFMNullable MemorySegment pfnAllocate);
    VmaDeviceMemoryCallbacks pfnFree(@FFMNullable MemorySegment pfnFree);
    VmaDeviceMemoryCallbacks pUserData(@FFMNullable MemorySegment pUserData);
}
