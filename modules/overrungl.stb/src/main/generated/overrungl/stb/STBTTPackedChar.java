// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct STBTTPackedChar {
        unsigned short x0;
        unsigned short y0;
        unsigned short x1;
        unsigned short y1;
        float xoff;
        float yoff;
        float xadvance;
        float xoff2;
        float yoff2;
    }""")
public interface STBTTPackedChar {
    StructBinder<STBTTPackedChar> $ = ffmStruct(STBTTPackedChar.class)
        .m("x0", unsigned_short)
        .m("y0", unsigned_short)
        .m("x1", unsigned_short)
        .m("y1", unsigned_short)
        .m("xoff", float32)
        .m("yoff", float32)
        .m("xadvance", float32)
        .m("xoff2", float32)
        .m("yoff2", float32)
        .build();
    short x0();
    short y0();
    short x1();
    short y1();
    float xoff();
    float yoff();
    float xadvance();
    float xoff2();
    float yoff2();
    STBTTPackedChar x0(short x0);
    STBTTPackedChar y0(short y0);
    STBTTPackedChar x1(short x1);
    STBTTPackedChar y1(short y1);
    STBTTPackedChar xoff(float xoff);
    STBTTPackedChar yoff(float yoff);
    STBTTPackedChar xadvance(float xadvance);
    STBTTPackedChar xoff2(float xoff2);
    STBTTPackedChar yoff2(float yoff2);
}
