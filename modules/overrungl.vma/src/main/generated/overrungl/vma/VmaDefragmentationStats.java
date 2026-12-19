// This file is auto-generated. DO NOT EDIT!
package overrungl.vma;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct VmaDefragmentationStats {
        VkDeviceSize bytesMoved;
        VkDeviceSize bytesFreed;
        uint32_t allocationsMoved;
        uint32_t deviceMemoryBlocksFreed;
    }""")
public interface VmaDefragmentationStats {
    StructBinder<VmaDefragmentationStats> $ = ffmStruct(VmaDefragmentationStats.class)
        .m("bytesMoved", uint64_t)
        .m("bytesFreed", uint64_t)
        .m("allocationsMoved", uint32_t)
        .m("deviceMemoryBlocksFreed", uint32_t)
        .build();
    long bytesMoved();
    long bytesFreed();
    int allocationsMoved();
    int deviceMemoryBlocksFreed();
    VmaDefragmentationStats bytesMoved(long bytesMoved);
    VmaDefragmentationStats bytesFreed(long bytesFreed);
    VmaDefragmentationStats allocationsMoved(int allocationsMoved);
    VmaDefragmentationStats deviceMemoryBlocksFreed(int deviceMemoryBlocksFreed);
}
