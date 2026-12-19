// This file is auto-generated. DO NOT EDIT!
package overrungl.vma;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*VmaFreeDeviceMemoryFunction)(VmaAllocator allocator, uint32_t memoryType, VkDeviceMemory memory, VkDeviceSize size, void* pUserData)")
@FunctionalInterface
public interface VmaFreeDeviceMemoryFunction {
    UpcallBinder<VmaFreeDeviceMemoryFunction> $ = ffmUpcall(VmaFreeDeviceMemoryFunction.class);
    void invoke(@FFMNullable MemorySegment allocator, int memoryType, long memory, long size, @FFMNullable MemorySegment pUserData);
}
