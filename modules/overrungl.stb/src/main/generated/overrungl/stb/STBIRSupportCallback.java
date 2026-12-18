// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("float (*STBIRSupportCallback)(float scale, void* user_data)")
@FunctionalInterface
public interface STBIRSupportCallback {
    UpcallBinder<STBIRSupportCallback> $ = ffmUpcall(STBIRSupportCallback.class);
    float invoke(float scale, @FFMNullable MemorySegment user_data);
}
