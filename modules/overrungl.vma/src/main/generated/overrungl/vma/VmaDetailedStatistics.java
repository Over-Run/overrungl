// This file is auto-generated. DO NOT EDIT!
package overrungl.vma;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct VmaDetailedStatistics {
        VmaStatistics statistics;
        uint32_t unusedRangeCount;
        VkDeviceSize allocationSizeMin;
        VkDeviceSize allocationSizeMax;
        VkDeviceSize unusedRangeSizeMin;
        VkDeviceSize unusedRangeSizeMax;
    }""")
public interface VmaDetailedStatistics {
    StructBinder<VmaDetailedStatistics> $ = ffmStruct(VmaDetailedStatistics.class)
        .m("statistics", VmaStatistics.$)
        .m("unusedRangeCount", uint32_t)
        .m("allocationSizeMin", uint64_t)
        .m("allocationSizeMax", uint64_t)
        .m("unusedRangeSizeMin", uint64_t)
        .m("unusedRangeSizeMax", uint64_t)
        .build();
    MemorySegment statistics();
    int unusedRangeCount();
    long allocationSizeMin();
    long allocationSizeMax();
    long unusedRangeSizeMin();
    long unusedRangeSizeMax();
    VmaDetailedStatistics statistics(@FFMNullable MemorySegment statistics);
    VmaDetailedStatistics unusedRangeCount(int unusedRangeCount);
    VmaDetailedStatistics allocationSizeMin(long allocationSizeMin);
    VmaDetailedStatistics allocationSizeMax(long allocationSizeMax);
    VmaDetailedStatistics unusedRangeSizeMin(long unusedRangeSizeMin);
    VmaDetailedStatistics unusedRangeSizeMax(long unusedRangeSizeMax);
}
