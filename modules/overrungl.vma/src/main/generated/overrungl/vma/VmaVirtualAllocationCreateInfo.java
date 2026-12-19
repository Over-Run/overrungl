// This file is auto-generated. DO NOT EDIT!
package overrungl.vma;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct VmaVirtualAllocationCreateInfo {
        VkDeviceSize size;
        VkDeviceSize alignment;
        VmaVirtualAllocationCreateFlags flags;
        void* pUserData;
    }""")
public interface VmaVirtualAllocationCreateInfo {
    StructBinder<VmaVirtualAllocationCreateInfo> $ = ffmStruct(VmaVirtualAllocationCreateInfo.class)
        .m("size", uint64_t)
        .m("alignment", uint64_t)
        .m("flags", uint32_t)
        .m("pUserData", opaque.p())
        .build();
    long size();
    long alignment();
    int flags();
    MemorySegment pUserData();
    VmaVirtualAllocationCreateInfo size(long size);
    VmaVirtualAllocationCreateInfo alignment(long alignment);
    VmaVirtualAllocationCreateInfo flags(int flags);
    VmaVirtualAllocationCreateInfo pUserData(@FFMNullable MemorySegment pUserData);
}
