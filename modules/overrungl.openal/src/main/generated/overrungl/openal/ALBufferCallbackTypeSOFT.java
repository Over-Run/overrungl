// This file is auto-generated. DO NOT EDIT!
package overrungl.openal;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("ALsizei (*ALBufferCallbackTypeSOFT)(ALvoid* userptr, ALvoid* sampledata, ALsizei numbytes)")
@FunctionalInterface
public interface ALBufferCallbackTypeSOFT {
    UpcallBinder<ALBufferCallbackTypeSOFT> $ = ffmUpcall(ALBufferCallbackTypeSOFT.class);
    int invoke(@FFMNullable MemorySegment userptr, @FFMNullable MemorySegment sampledata, int numbytes);
}
