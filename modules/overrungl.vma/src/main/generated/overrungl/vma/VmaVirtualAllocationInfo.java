// This file is auto-generated. DO NOT EDIT!
package overrungl.vma;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct VmaVirtualAllocationInfo {
        VkDeviceSize offset;
        VkDeviceSize size;
        void* pUserData;
    }""")
public interface VmaVirtualAllocationInfo {
    StructBinder<VmaVirtualAllocationInfo> $ = ffmStruct(VmaVirtualAllocationInfo.class)
        .m("offset", uint64_t)
        .m("size", uint64_t)
        .m("pUserData", opaque.p())
        .build();
    long offset();
    long size();
    MemorySegment pUserData();
    VmaVirtualAllocationInfo offset(long offset);
    VmaVirtualAllocationInfo size(long size);
    VmaVirtualAllocationInfo pUserData(@FFMNullable MemorySegment pUserData);
}
