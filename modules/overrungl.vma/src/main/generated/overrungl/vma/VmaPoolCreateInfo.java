// This file is auto-generated. DO NOT EDIT!
package overrungl.vma;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct VmaPoolCreateInfo {
        uint32_t memoryTypeIndex;
        VmaPoolCreateFlags flags;
        VkDeviceSize blockSize;
        size_t minBlockCount;
        size_t maxBlockCount;
        float priority;
        VkDeviceSize minAllocationAlignment;
        void* pMemoryAllocateNext;
    }""")
public interface VmaPoolCreateInfo {
    StructBinder<VmaPoolCreateInfo> $ = ffmStruct(VmaPoolCreateInfo.class)
        .m("memoryTypeIndex", uint32_t)
        .m("flags", uint32_t)
        .m("blockSize", uint64_t)
        .m("minBlockCount", size_t)
        .m("maxBlockCount", size_t)
        .m("priority", float32)
        .m("minAllocationAlignment", uint64_t)
        .m("pMemoryAllocateNext", opaque.p())
        .build();
    int memoryTypeIndex();
    int flags();
    long blockSize();
    @FFMCLong long minBlockCount();
    @FFMCLong long maxBlockCount();
    float priority();
    long minAllocationAlignment();
    MemorySegment pMemoryAllocateNext();
    VmaPoolCreateInfo memoryTypeIndex(int memoryTypeIndex);
    VmaPoolCreateInfo flags(int flags);
    VmaPoolCreateInfo blockSize(long blockSize);
    VmaPoolCreateInfo minBlockCount(@FFMCLong long minBlockCount);
    VmaPoolCreateInfo maxBlockCount(@FFMCLong long maxBlockCount);
    VmaPoolCreateInfo priority(float priority);
    VmaPoolCreateInfo minAllocationAlignment(long minAllocationAlignment);
    VmaPoolCreateInfo pMemoryAllocateNext(@FFMNullable MemorySegment pMemoryAllocateNext);
}
