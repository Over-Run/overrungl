// This file is auto-generated. DO NOT EDIT!
package overrungl.vma;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct VmaAllocationInfo {
        uint32_t memoryType;
        VkDeviceMemory deviceMemory;
        VkDeviceSize offset;
        VkDeviceSize size;
        void* pMappedData;
        void* pUserData;
        const char* pName;
    }""")
public interface VmaAllocationInfo {
    StructBinder<VmaAllocationInfo> $ = ffmStruct(VmaAllocationInfo.class)
        .m("memoryType", uint32_t)
        .m("deviceMemory", uint64_t)
        .m("offset", uint64_t)
        .m("size", uint64_t)
        .m("pMappedData", opaque.p())
        .m("pUserData", opaque.p())
        .m("pName", cchar.p())
        .build();
    int memoryType();
    long deviceMemory();
    long offset();
    long size();
    MemorySegment pMappedData();
    MemorySegment pUserData();
    MemorySegment pName();
    VmaAllocationInfo memoryType(int memoryType);
    VmaAllocationInfo deviceMemory(long deviceMemory);
    VmaAllocationInfo offset(long offset);
    VmaAllocationInfo size(long size);
    VmaAllocationInfo pMappedData(@FFMNullable MemorySegment pMappedData);
    VmaAllocationInfo pUserData(@FFMNullable MemorySegment pUserData);
    VmaAllocationInfo pName(@FFMNullable MemorySegment pName);
}
