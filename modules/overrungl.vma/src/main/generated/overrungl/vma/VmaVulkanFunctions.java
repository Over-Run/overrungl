// This file is auto-generated. DO NOT EDIT!
package overrungl.vma;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct VmaVulkanFunctions {
        PFN_vkGetInstanceProcAddr vkGetInstanceProcAddr;
        PFN_vkGetDeviceProcAddr vkGetDeviceProcAddr;
        PFN_vkGetPhysicalDeviceProperties vkGetPhysicalDeviceProperties;
        PFN_vkGetPhysicalDeviceMemoryProperties vkGetPhysicalDeviceMemoryProperties;
        PFN_vkAllocateMemory vkAllocateMemory;
        PFN_vkFreeMemory vkFreeMemory;
        PFN_vkMapMemory vkMapMemory;
        PFN_vkUnmapMemory vkUnmapMemory;
        PFN_vkFlushMappedMemoryRanges vkFlushMappedMemoryRanges;
        PFN_vkInvalidateMappedMemoryRanges vkInvalidateMappedMemoryRanges;
        PFN_vkBindBufferMemory vkBindBufferMemory;
        PFN_vkBindImageMemory vkBindImageMemory;
        PFN_vkGetBufferMemoryRequirements vkGetBufferMemoryRequirements;
        PFN_vkGetImageMemoryRequirements vkGetImageMemoryRequirements;
        PFN_vkCreateBuffer vkCreateBuffer;
        PFN_vkDestroyBuffer vkDestroyBuffer;
        PFN_vkCreateImage vkCreateImage;
        PFN_vkDestroyImage vkDestroyImage;
        PFN_vkCmdCopyBuffer vkCmdCopyBuffer;
        PFN_vkGetBufferMemoryRequirements2KHR vkGetBufferMemoryRequirements2KHR;
        PFN_vkGetImageMemoryRequirements2KHR vkGetImageMemoryRequirements2KHR;
        PFN_vkBindBufferMemory2KHR vkBindBufferMemory2KHR;
        PFN_vkBindImageMemory2KHR vkBindImageMemory2KHR;
        PFN_vkGetPhysicalDeviceMemoryProperties2KHR vkGetPhysicalDeviceMemoryProperties2KHR;
        PFN_vkGetDeviceBufferMemoryRequirementsKHR vkGetDeviceBufferMemoryRequirements;
        PFN_vkGetDeviceImageMemoryRequirementsKHR vkGetDeviceImageMemoryRequirements;
        PFN_vkGetMemoryWin32HandleKHR vkGetMemoryWin32HandleKHR;
    }""")
public interface VmaVulkanFunctions {
    StructBinder<VmaVulkanFunctions> $ = ffmStruct(VmaVulkanFunctions.class)
        .m("vkGetInstanceProcAddr", opaque.p())
        .m("vkGetDeviceProcAddr", opaque.p())
        .m("vkGetPhysicalDeviceProperties", opaque.p())
        .m("vkGetPhysicalDeviceMemoryProperties", opaque.p())
        .m("vkAllocateMemory", opaque.p())
        .m("vkFreeMemory", opaque.p())
        .m("vkMapMemory", opaque.p())
        .m("vkUnmapMemory", opaque.p())
        .m("vkFlushMappedMemoryRanges", opaque.p())
        .m("vkInvalidateMappedMemoryRanges", opaque.p())
        .m("vkBindBufferMemory", opaque.p())
        .m("vkBindImageMemory", opaque.p())
        .m("vkGetBufferMemoryRequirements", opaque.p())
        .m("vkGetImageMemoryRequirements", opaque.p())
        .m("vkCreateBuffer", opaque.p())
        .m("vkDestroyBuffer", opaque.p())
        .m("vkCreateImage", opaque.p())
        .m("vkDestroyImage", opaque.p())
        .m("vkCmdCopyBuffer", opaque.p())
        .m("vkGetBufferMemoryRequirements2KHR", opaque.p())
        .m("vkGetImageMemoryRequirements2KHR", opaque.p())
        .m("vkBindBufferMemory2KHR", opaque.p())
        .m("vkBindImageMemory2KHR", opaque.p())
        .m("vkGetPhysicalDeviceMemoryProperties2KHR", opaque.p())
        .m("vkGetDeviceBufferMemoryRequirements", opaque.p())
        .m("vkGetDeviceImageMemoryRequirements", opaque.p())
        .m("vkGetMemoryWin32HandleKHR", opaque.p())
        .build();
    MemorySegment vkGetInstanceProcAddr();
    MemorySegment vkGetDeviceProcAddr();
    MemorySegment vkGetPhysicalDeviceProperties();
    MemorySegment vkGetPhysicalDeviceMemoryProperties();
    MemorySegment vkAllocateMemory();
    MemorySegment vkFreeMemory();
    MemorySegment vkMapMemory();
    MemorySegment vkUnmapMemory();
    MemorySegment vkFlushMappedMemoryRanges();
    MemorySegment vkInvalidateMappedMemoryRanges();
    MemorySegment vkBindBufferMemory();
    MemorySegment vkBindImageMemory();
    MemorySegment vkGetBufferMemoryRequirements();
    MemorySegment vkGetImageMemoryRequirements();
    MemorySegment vkCreateBuffer();
    MemorySegment vkDestroyBuffer();
    MemorySegment vkCreateImage();
    MemorySegment vkDestroyImage();
    MemorySegment vkCmdCopyBuffer();
    MemorySegment vkGetBufferMemoryRequirements2KHR();
    MemorySegment vkGetImageMemoryRequirements2KHR();
    MemorySegment vkBindBufferMemory2KHR();
    MemorySegment vkBindImageMemory2KHR();
    MemorySegment vkGetPhysicalDeviceMemoryProperties2KHR();
    MemorySegment vkGetDeviceBufferMemoryRequirements();
    MemorySegment vkGetDeviceImageMemoryRequirements();
    MemorySegment vkGetMemoryWin32HandleKHR();
    VmaVulkanFunctions vkGetInstanceProcAddr(@FFMNullable MemorySegment vkGetInstanceProcAddr);
    VmaVulkanFunctions vkGetDeviceProcAddr(@FFMNullable MemorySegment vkGetDeviceProcAddr);
    VmaVulkanFunctions vkGetPhysicalDeviceProperties(@FFMNullable MemorySegment vkGetPhysicalDeviceProperties);
    VmaVulkanFunctions vkGetPhysicalDeviceMemoryProperties(@FFMNullable MemorySegment vkGetPhysicalDeviceMemoryProperties);
    VmaVulkanFunctions vkAllocateMemory(@FFMNullable MemorySegment vkAllocateMemory);
    VmaVulkanFunctions vkFreeMemory(@FFMNullable MemorySegment vkFreeMemory);
    VmaVulkanFunctions vkMapMemory(@FFMNullable MemorySegment vkMapMemory);
    VmaVulkanFunctions vkUnmapMemory(@FFMNullable MemorySegment vkUnmapMemory);
    VmaVulkanFunctions vkFlushMappedMemoryRanges(@FFMNullable MemorySegment vkFlushMappedMemoryRanges);
    VmaVulkanFunctions vkInvalidateMappedMemoryRanges(@FFMNullable MemorySegment vkInvalidateMappedMemoryRanges);
    VmaVulkanFunctions vkBindBufferMemory(@FFMNullable MemorySegment vkBindBufferMemory);
    VmaVulkanFunctions vkBindImageMemory(@FFMNullable MemorySegment vkBindImageMemory);
    VmaVulkanFunctions vkGetBufferMemoryRequirements(@FFMNullable MemorySegment vkGetBufferMemoryRequirements);
    VmaVulkanFunctions vkGetImageMemoryRequirements(@FFMNullable MemorySegment vkGetImageMemoryRequirements);
    VmaVulkanFunctions vkCreateBuffer(@FFMNullable MemorySegment vkCreateBuffer);
    VmaVulkanFunctions vkDestroyBuffer(@FFMNullable MemorySegment vkDestroyBuffer);
    VmaVulkanFunctions vkCreateImage(@FFMNullable MemorySegment vkCreateImage);
    VmaVulkanFunctions vkDestroyImage(@FFMNullable MemorySegment vkDestroyImage);
    VmaVulkanFunctions vkCmdCopyBuffer(@FFMNullable MemorySegment vkCmdCopyBuffer);
    VmaVulkanFunctions vkGetBufferMemoryRequirements2KHR(@FFMNullable MemorySegment vkGetBufferMemoryRequirements2KHR);
    VmaVulkanFunctions vkGetImageMemoryRequirements2KHR(@FFMNullable MemorySegment vkGetImageMemoryRequirements2KHR);
    VmaVulkanFunctions vkBindBufferMemory2KHR(@FFMNullable MemorySegment vkBindBufferMemory2KHR);
    VmaVulkanFunctions vkBindImageMemory2KHR(@FFMNullable MemorySegment vkBindImageMemory2KHR);
    VmaVulkanFunctions vkGetPhysicalDeviceMemoryProperties2KHR(@FFMNullable MemorySegment vkGetPhysicalDeviceMemoryProperties2KHR);
    VmaVulkanFunctions vkGetDeviceBufferMemoryRequirements(@FFMNullable MemorySegment vkGetDeviceBufferMemoryRequirements);
    VmaVulkanFunctions vkGetDeviceImageMemoryRequirements(@FFMNullable MemorySegment vkGetDeviceImageMemoryRequirements);
    VmaVulkanFunctions vkGetMemoryWin32HandleKHR(@FFMNullable MemorySegment vkGetMemoryWin32HandleKHR);
}
