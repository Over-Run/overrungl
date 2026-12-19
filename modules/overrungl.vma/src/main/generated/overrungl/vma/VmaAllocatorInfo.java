// This file is auto-generated. DO NOT EDIT!
package overrungl.vma;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct VmaAllocatorInfo {
        VkInstance instance;
        VkPhysicalDevice physicalDevice;
        VkDevice device;
    }""")
public interface VmaAllocatorInfo {
    StructBinder<VmaAllocatorInfo> $ = ffmStruct(VmaAllocatorInfo.class)
        .m("instance", opaque.p())
        .m("physicalDevice", opaque.p())
        .m("device", opaque.p())
        .build();
    MemorySegment instance();
    MemorySegment physicalDevice();
    MemorySegment device();
    VmaAllocatorInfo instance(@FFMNullable MemorySegment instance);
    VmaAllocatorInfo physicalDevice(@FFMNullable MemorySegment physicalDevice);
    VmaAllocatorInfo device(@FFMNullable MemorySegment device);
}
