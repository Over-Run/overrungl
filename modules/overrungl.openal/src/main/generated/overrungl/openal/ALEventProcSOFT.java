// This file is auto-generated. DO NOT EDIT!
package overrungl.openal;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*ALEventProcSOFT)(ALenum eventType, ALuint object, ALuint param, ALsizei length, const ALchar* message, void* userParam)")
@FunctionalInterface
public interface ALEventProcSOFT {
    UpcallBinder<ALEventProcSOFT> $ = ffmUpcall(ALEventProcSOFT.class);
    void invoke(int eventType, int object, int param, int length, @FFMNullable MemorySegment message, @FFMNullable MemorySegment userParam);
}
