// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*STBIWriteFunc)(void* context, void* data, int size)")
@FunctionalInterface
public interface STBIWriteFunc {
    UpcallBinder<STBIWriteFunc> $ = ffmUpcall(STBIWriteFunc.class);
    void invoke(@FFMNullable MemorySegment context, @FFMNullable MemorySegment data, int size);
}
