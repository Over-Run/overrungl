// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct STBTT__bitmap {
        int w;
        int h;
        int stride;
        unsigned char* pixels;
    }""")
public interface STBTT__bitmap {
    StructBinder<STBTT__bitmap> $ = ffmStruct(STBTT__bitmap.class)
        .m("w", cint)
        .m("h", cint)
        .m("stride", cint)
        .m("pixels", unsigned_char.p())
        .build();
    int w();
    int h();
    int stride();
    MemorySegment pixels();
    STBTT__bitmap w(int w);
    STBTT__bitmap h(int h);
    STBTT__bitmap stride(int stride);
    STBTT__bitmap pixels(@FFMNullable MemorySegment pixels);
}
