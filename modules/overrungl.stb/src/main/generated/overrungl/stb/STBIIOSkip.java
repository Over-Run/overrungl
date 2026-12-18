// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*STBIIOSkip)(void* user, int n)")
@FunctionalInterface
public interface STBIIOSkip {
    UpcallBinder<STBIIOSkip> $ = ffmUpcall(STBIIOSkip.class);
    void invoke(@FFMNullable MemorySegment user, int n);
}
