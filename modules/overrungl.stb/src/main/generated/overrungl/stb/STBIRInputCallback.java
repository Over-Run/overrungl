// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void const * (*STBIRInputCallback)(void* optional_output, void const * input_ptr, int num_pixels, int x, int y, void* context)")
@FunctionalInterface
public interface STBIRInputCallback {
    UpcallBinder<STBIRInputCallback> $ = ffmUpcall(STBIRInputCallback.class);
    MemorySegment invoke(@FFMNullable MemorySegment optional_output, @FFMNullable MemorySegment input_ptr, int num_pixels, int x, int y, @FFMNullable MemorySegment context);
}
