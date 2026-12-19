// This file is auto-generated. DO NOT EDIT!
package overrungl.vma;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

import static overrungl.vulkan.VK10.*;

@FFMDefinition("""
    struct VmaTotalStatistics {
        VmaDetailedStatistics memoryType[VK_MAX_MEMORY_TYPES];
        VmaDetailedStatistics memoryHeap[VK_MAX_MEMORY_HEAPS];
        VmaDetailedStatistics total;
    }""")
public interface VmaTotalStatistics {
    StructBinder<VmaTotalStatistics> $ = ffmStruct(VmaTotalStatistics.class)
        .m("memoryType", VmaDetailedStatistics.$.array(VK_MAX_MEMORY_TYPES))
        .m("memoryHeap", VmaDetailedStatistics.$.array(VK_MAX_MEMORY_HEAPS))
        .m("total", VmaDetailedStatistics.$)
        .build();
    MemorySegment memoryType();
    MemorySegment memoryHeap();
    MemorySegment total();
    VmaTotalStatistics memoryType(@FFMNullable MemorySegment memoryType);
    VmaTotalStatistics memoryHeap(@FFMNullable MemorySegment memoryHeap);
    VmaTotalStatistics total(@FFMNullable MemorySegment total);
}
