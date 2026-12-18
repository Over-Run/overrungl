// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct STBTT__buf {
        unsigned char* data;
        int cursor;
        int size;
    }""")
public interface STBTT__buf {
    StructBinder<STBTT__buf> $ = ffmStruct(STBTT__buf.class)
        .m("data", unsigned_char.p())
        .m("cursor", cint)
        .m("size", cint)
        .build();
    MemorySegment data();
    int cursor();
    int size();
    STBTT__buf data(@FFMNullable MemorySegment data);
    STBTT__buf cursor(int cursor);
    STBTT__buf size(int size);
}
