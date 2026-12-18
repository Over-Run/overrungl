// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("float (*STBIRKernelCallback)(float x, float scale, void* user_data)")
@FunctionalInterface
public interface STBIRKernelCallback {
    UpcallBinder<STBIRKernelCallback> $ = ffmUpcall(STBIRKernelCallback.class);
    float invoke(float x, float scale, @FFMNullable MemorySegment user_data);
}
