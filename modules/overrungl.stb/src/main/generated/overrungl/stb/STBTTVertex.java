// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct STBTTVertex {
        stbtt_vertex_type x;
        stbtt_vertex_type y;
        stbtt_vertex_type cx;
        stbtt_vertex_type cy;
        stbtt_vertex_type cx1;
        stbtt_vertex_type cy1;
        unsigned char type;
        unsigned char padding;
    }""")
public interface STBTTVertex {
    StructBinder<STBTTVertex> $ = ffmStruct(STBTTVertex.class)
        .m("x", cshort)
        .m("y", cshort)
        .m("cx", cshort)
        .m("cy", cshort)
        .m("cx1", cshort)
        .m("cy1", cshort)
        .m("type", unsigned_char)
        .m("padding", unsigned_char)
        .build();
    short x();
    short y();
    short cx();
    short cy();
    short cx1();
    short cy1();
    byte type();
    byte padding();
    STBTTVertex x(short x);
    STBTTVertex y(short y);
    STBTTVertex cx(short cx);
    STBTTVertex cy(short cy);
    STBTTVertex cx1(short cx1);
    STBTTVertex cy1(short cy1);
    STBTTVertex type(byte type);
    STBTTVertex padding(byte padding);
}
