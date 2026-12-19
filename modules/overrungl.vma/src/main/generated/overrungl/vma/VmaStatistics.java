// This file is auto-generated. DO NOT EDIT!
package overrungl.vma;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct VmaStatistics {
        uint32_t blockCount;
        uint32_t allocationCount;
        VkDeviceSize blockBytes;
        VkDeviceSize allocationBytes;
    }""")
public interface VmaStatistics {
    StructBinder<VmaStatistics> $ = ffmStruct(VmaStatistics.class)
        .m("blockCount", uint32_t)
        .m("allocationCount", uint32_t)
        .m("blockBytes", uint64_t)
        .m("allocationBytes", uint64_t)
        .build();
    int blockCount();
    int allocationCount();
    long blockBytes();
    long allocationBytes();
    VmaStatistics blockCount(int blockCount);
    VmaStatistics allocationCount(int allocationCount);
    VmaStatistics blockBytes(long blockBytes);
    VmaStatistics allocationBytes(long allocationBytes);
}
