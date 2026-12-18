// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct STBVorbisAlloc {
        char* alloc_buffer;
        int alloc_buffer_length_in_bytes;
    }""")
public interface STBVorbisAlloc {
    StructBinder<STBVorbisAlloc> $ = ffmStruct(STBVorbisAlloc.class)
        .m("alloc_buffer", cchar.p())
        .m("alloc_buffer_length_in_bytes", cint)
        .build();
    MemorySegment alloc_buffer();
    int alloc_buffer_length_in_bytes();
    STBVorbisAlloc alloc_buffer(@FFMNullable MemorySegment alloc_buffer);
    STBVorbisAlloc alloc_buffer_length_in_bytes(int alloc_buffer_length_in_bytes);
}
