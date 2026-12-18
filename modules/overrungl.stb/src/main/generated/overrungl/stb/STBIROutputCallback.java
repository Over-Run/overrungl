// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*STBIROutputCallback)(void const * output_ptr, int num_pixels, int y, void* context)")
@FunctionalInterface
public interface STBIROutputCallback {
    UpcallBinder<STBIROutputCallback> $ = ffmUpcall(STBIROutputCallback.class);
    void invoke(@FFMNullable MemorySegment output_ptr, int num_pixels, int y, @FFMNullable MemorySegment context);
}
