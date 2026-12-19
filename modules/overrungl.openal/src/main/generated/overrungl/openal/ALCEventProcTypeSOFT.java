// This file is auto-generated. DO NOT EDIT!
package overrungl.openal;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*ALCEventProcTypeSOFT)(ALCenum eventType, ALCenum deviceType, ALCdevice* device, ALCsizei length, const ALCchar* message, void* userParam)")
@FunctionalInterface
public interface ALCEventProcTypeSOFT {
    UpcallBinder<ALCEventProcTypeSOFT> $ = ffmUpcall(ALCEventProcTypeSOFT.class);
    void invoke(int eventType, int deviceType, @FFMNullable MemorySegment device, int length, @FFMNullable MemorySegment message, @FFMNullable MemorySegment userParam);
}
