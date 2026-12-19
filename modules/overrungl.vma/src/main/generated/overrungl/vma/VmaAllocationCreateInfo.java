// This file is auto-generated. DO NOT EDIT!
package overrungl.vma;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct VmaAllocationCreateInfo {
        VmaAllocationCreateFlags flags;
        VmaMemoryUsage usage;
        VkMemoryPropertyFlags requiredFlags;
        VkMemoryPropertyFlags preferredFlags;
        uint32_t memoryTypeBits;
        VmaPool pool;
        void* pUserData;
        float priority;
    }""")
public interface VmaAllocationCreateInfo {
    StructBinder<VmaAllocationCreateInfo> $ = ffmStruct(VmaAllocationCreateInfo.class)
        .m("flags", uint32_t)
        .m("usage", cint.typedef("VmaMemoryUsage"))
        .m("requiredFlags", uint32_t)
        .m("preferredFlags", uint32_t)
        .m("memoryTypeBits", uint32_t)
        .m("pool", opaque.p())
        .m("pUserData", opaque.p())
        .m("priority", float32)
        .build();
    int flags();
    int usage();
    int requiredFlags();
    int preferredFlags();
    int memoryTypeBits();
    MemorySegment pool();
    MemorySegment pUserData();
    float priority();
    VmaAllocationCreateInfo flags(int flags);
    VmaAllocationCreateInfo usage(int usage);
    VmaAllocationCreateInfo requiredFlags(int requiredFlags);
    VmaAllocationCreateInfo preferredFlags(int preferredFlags);
    VmaAllocationCreateInfo memoryTypeBits(int memoryTypeBits);
    VmaAllocationCreateInfo pool(@FFMNullable MemorySegment pool);
    VmaAllocationCreateInfo pUserData(@FFMNullable MemorySegment pUserData);
    VmaAllocationCreateInfo priority(float priority);
}
