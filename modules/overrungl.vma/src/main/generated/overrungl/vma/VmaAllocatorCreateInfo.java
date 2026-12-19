// This file is auto-generated. DO NOT EDIT!
package overrungl.vma;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct VmaAllocatorCreateInfo {
        VmaAllocatorCreateFlags flags;
        VkPhysicalDevice physicalDevice;
        VkDevice device;
        VkDeviceSize preferredLargeHeapBlockSize;
        const VkAllocationCallbacks* pAllocationCallbacks;
        const VmaDeviceMemoryCallbacks* pDeviceMemoryCallbacks;
        const VkDeviceSize* pHeapSizeLimit;
        const VmaVulkanFunctions* pVulkanFunctions;
        VkInstance instance;
        uint32_t vulkanApiVersion;
        const VkExternalMemoryHandleTypeFlagsKHR* pTypeExternalMemoryHandleTypes;
    }""")
public interface VmaAllocatorCreateInfo {
    StructBinder<VmaAllocatorCreateInfo> $ = ffmStruct(VmaAllocatorCreateInfo.class)
        .m("flags", uint32_t)
        .m("physicalDevice", opaque.p())
        .m("device", opaque.p())
        .m("preferredLargeHeapBlockSize", uint64_t)
        .m("pAllocationCallbacks", opaque.p())
        .m("pDeviceMemoryCallbacks", VmaDeviceMemoryCallbacks.$.p())
        .m("pHeapSizeLimit", uint64_t.p())
        .m("pVulkanFunctions", VmaVulkanFunctions.$.p())
        .m("instance", opaque.p())
        .m("vulkanApiVersion", uint32_t)
        .m("pTypeExternalMemoryHandleTypes", uint32_t.p())
        .build();
    int flags();
    MemorySegment physicalDevice();
    MemorySegment device();
    long preferredLargeHeapBlockSize();
    MemorySegment pAllocationCallbacks();
    @Nullable VmaDeviceMemoryCallbacks pDeviceMemoryCallbacks();
    MemorySegment pHeapSizeLimit();
    @Nullable VmaVulkanFunctions pVulkanFunctions();
    MemorySegment instance();
    int vulkanApiVersion();
    MemorySegment pTypeExternalMemoryHandleTypes();
    VmaAllocatorCreateInfo flags(int flags);
    VmaAllocatorCreateInfo physicalDevice(@FFMNullable MemorySegment physicalDevice);
    VmaAllocatorCreateInfo device(@FFMNullable MemorySegment device);
    VmaAllocatorCreateInfo preferredLargeHeapBlockSize(long preferredLargeHeapBlockSize);
    VmaAllocatorCreateInfo pAllocationCallbacks(@FFMNullable MemorySegment pAllocationCallbacks);
    VmaAllocatorCreateInfo pDeviceMemoryCallbacks(@Nullable VmaDeviceMemoryCallbacks pDeviceMemoryCallbacks);
    VmaAllocatorCreateInfo pHeapSizeLimit(@FFMNullable MemorySegment pHeapSizeLimit);
    VmaAllocatorCreateInfo pVulkanFunctions(@Nullable VmaVulkanFunctions pVulkanFunctions);
    VmaAllocatorCreateInfo instance(@FFMNullable MemorySegment instance);
    VmaAllocatorCreateInfo vulkanApiVersion(int vulkanApiVersion);
    VmaAllocatorCreateInfo pTypeExternalMemoryHandleTypes(@FFMNullable MemorySegment pTypeExternalMemoryHandleTypes);
}
