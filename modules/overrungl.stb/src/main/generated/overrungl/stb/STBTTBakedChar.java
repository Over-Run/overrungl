// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct STBTTBakedChar {
        unsigned short x0;
        unsigned short y0;
        unsigned short x1;
        unsigned short y1;
        float xoff;
        float yoff;
        float xadvance;
    }""")
public interface STBTTBakedChar {
    StructBinder<STBTTBakedChar> $ = ffmStruct(STBTTBakedChar.class)
        .m("x0", unsigned_short)
        .m("y0", unsigned_short)
        .m("x1", unsigned_short)
        .m("y1", unsigned_short)
        .m("xoff", float32)
        .m("yoff", float32)
        .m("xadvance", float32)
        .build();
    short x0();
    short y0();
    short x1();
    short y1();
    float xoff();
    float yoff();
    float xadvance();
    STBTTBakedChar x0(short x0);
    STBTTBakedChar y0(short y0);
    STBTTBakedChar x1(short x1);
    STBTTBakedChar y1(short y1);
    STBTTBakedChar xoff(float xoff);
    STBTTBakedChar yoff(float yoff);
    STBTTBakedChar xadvance(float xadvance);
}
