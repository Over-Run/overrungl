// This file is auto-generated. DO NOT EDIT!
package overrungl.vma;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct VmaAllocationInfo2 {
        VmaAllocationInfo allocationInfo;
        VkDeviceSize blockSize;
        VkBool32 dedicatedMemory;
    }""")
public interface VmaAllocationInfo2 {
    StructBinder<VmaAllocationInfo2> $ = ffmStruct(VmaAllocationInfo2.class)
        .m("allocationInfo", VmaAllocationInfo.$)
        .m("blockSize", uint64_t)
        .m("dedicatedMemory", uint32_t)
        .build();
    MemorySegment allocationInfo();
    long blockSize();
    int dedicatedMemory();
    VmaAllocationInfo2 allocationInfo(@FFMNullable MemorySegment allocationInfo);
    VmaAllocationInfo2 blockSize(long blockSize);
    VmaAllocationInfo2 dedicatedMemory(int dedicatedMemory);
}
