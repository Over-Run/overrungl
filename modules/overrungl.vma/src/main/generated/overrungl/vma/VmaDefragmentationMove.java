// This file is auto-generated. DO NOT EDIT!
package overrungl.vma;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct VmaDefragmentationMove {
        VmaDefragmentationMoveOperation operation;
        VmaAllocation srcAllocation;
        VmaAllocation dstTmpAllocation;
    }""")
public interface VmaDefragmentationMove {
    StructBinder<VmaDefragmentationMove> $ = ffmStruct(VmaDefragmentationMove.class)
        .m("operation", cint.typedef("VmaDefragmentationMoveOperation"))
        .m("srcAllocation", opaque.p())
        .m("dstTmpAllocation", opaque.p())
        .build();
    int operation();
    MemorySegment srcAllocation();
    MemorySegment dstTmpAllocation();
    VmaDefragmentationMove operation(int operation);
    VmaDefragmentationMove srcAllocation(@FFMNullable MemorySegment srcAllocation);
    VmaDefragmentationMove dstTmpAllocation(@FFMNullable MemorySegment dstTmpAllocation);
}
