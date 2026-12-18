// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("STBbool (*STBIIOEof)(void* user)")
@FunctionalInterface
public interface STBIIOEof {
    UpcallBinder<STBIIOEof> $ = ffmUpcall(STBIIOEof.class);
    @FFMBooleanInt boolean invoke(@FFMNullable MemorySegment user);
}
