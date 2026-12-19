// This file is auto-generated. DO NOT EDIT!
package overrungl.vma;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct VmaBudget {
        VmaStatistics statistics;
        VkDeviceSize usage;
        VkDeviceSize budget;
    }""")
public interface VmaBudget {
    StructBinder<VmaBudget> $ = ffmStruct(VmaBudget.class)
        .m("statistics", VmaStatistics.$)
        .m("usage", uint64_t)
        .m("budget", uint64_t)
        .build();
    MemorySegment statistics();
    long usage();
    long budget();
    VmaBudget statistics(@FFMNullable MemorySegment statistics);
    VmaBudget usage(long usage);
    VmaBudget budget(long budget);
}
