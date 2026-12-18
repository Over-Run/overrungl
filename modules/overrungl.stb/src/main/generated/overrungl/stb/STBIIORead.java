// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("int (*STBIIORead)(void* user, char* data, int size)")
@FunctionalInterface
public interface STBIIORead {
    UpcallBinder<STBIIORead> $ = ffmUpcall(STBIIORead.class);
    int invoke(@FFMNullable MemorySegment user, @FFMNullable MemorySegment data, int size);
}
