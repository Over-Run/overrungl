// This file is auto-generated. DO NOT EDIT!
package overrungl.vma;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("VkBool32 (*VmaCheckDefragmentationBreakFunction)(void* pUserData)")
@FunctionalInterface
public interface VmaCheckDefragmentationBreakFunction {
    UpcallBinder<VmaCheckDefragmentationBreakFunction> $ = ffmUpcall(VmaCheckDefragmentationBreakFunction.class);
    int invoke(@FFMNullable MemorySegment pUserData);
}
