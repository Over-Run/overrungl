// This file is auto-generated. DO NOT EDIT!
package overrungl.openal;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*ALDebugProcEXT)(ALenum source, ALenum type, ALuint id, ALenum severity, ALsizei length, const ALchar* message, void* userParam)")
@FunctionalInterface
public interface ALDebugProcEXT {
    UpcallBinder<ALDebugProcEXT> $ = ffmUpcall(ALDebugProcEXT.class);
    void invoke(int source, int type, int id, int severity, int length, @FFMNullable MemorySegment message, @FFMNullable MemorySegment userParam);
}
