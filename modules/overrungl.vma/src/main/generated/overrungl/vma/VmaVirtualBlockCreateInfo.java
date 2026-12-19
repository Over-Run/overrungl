// This file is auto-generated. DO NOT EDIT!
package overrungl.vma;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct VmaVirtualBlockCreateInfo {
        VkDeviceSize size;
        VmaVirtualBlockCreateFlags flags;
        const VkAllocationCallbacks* pAllocationCallbacks;
    }""")
public interface VmaVirtualBlockCreateInfo {
    StructBinder<VmaVirtualBlockCreateInfo> $ = ffmStruct(VmaVirtualBlockCreateInfo.class)
        .m("size", uint64_t)
        .m("flags", uint32_t)
        .m("pAllocationCallbacks", opaque.p())
        .build();
    long size();
    int flags();
    MemorySegment pAllocationCallbacks();
    VmaVirtualBlockCreateInfo size(long size);
    VmaVirtualBlockCreateInfo flags(int flags);
    VmaVirtualBlockCreateInfo pAllocationCallbacks(@FFMNullable MemorySegment pAllocationCallbacks);
}
