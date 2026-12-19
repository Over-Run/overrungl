// This file is auto-generated. DO NOT EDIT!
package overrungl.vma;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct VmaDefragmentationInfo {
        VmaDefragmentationFlags flags;
        VmaPool pool;
        VkDeviceSize maxBytesPerPass;
        uint32_t maxAllocationsPerPass;
        PFN_vmaCheckDefragmentationBreakFunction pfnBreakCallback;
        void* pBreakCallbackUserData;
    }""")
public interface VmaDefragmentationInfo {
    StructBinder<VmaDefragmentationInfo> $ = ffmStruct(VmaDefragmentationInfo.class)
        .m("flags", uint32_t)
        .m("pool", opaque.p())
        .m("maxBytesPerPass", uint64_t)
        .m("maxAllocationsPerPass", uint32_t)
        .m("pfnBreakCallback", opaque.p().typedef("VmaCheckDefragmentationBreakFunction"))
        .m("pBreakCallbackUserData", opaque.p())
        .build();
    int flags();
    MemorySegment pool();
    long maxBytesPerPass();
    int maxAllocationsPerPass();
    MemorySegment pfnBreakCallback();
    MemorySegment pBreakCallbackUserData();
    VmaDefragmentationInfo flags(int flags);
    VmaDefragmentationInfo pool(@FFMNullable MemorySegment pool);
    VmaDefragmentationInfo maxBytesPerPass(long maxBytesPerPass);
    VmaDefragmentationInfo maxAllocationsPerPass(int maxAllocationsPerPass);
    VmaDefragmentationInfo pfnBreakCallback(@FFMNullable MemorySegment pfnBreakCallback);
    VmaDefragmentationInfo pBreakCallbackUserData(@FFMNullable MemorySegment pBreakCallbackUserData);
}
