// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct STBTTAlignedQuad {
        float x0;
        float y0;
        float s0;
        float t0;
        float x1;
        float y1;
        float s1;
        float t1;
    }""")
public interface STBTTAlignedQuad {
    StructBinder<STBTTAlignedQuad> $ = ffmStruct(STBTTAlignedQuad.class)
        .m("x0", float32)
        .m("y0", float32)
        .m("s0", float32)
        .m("t0", float32)
        .m("x1", float32)
        .m("y1", float32)
        .m("s1", float32)
        .m("t1", float32)
        .build();
    float x0();
    float y0();
    float s0();
    float t0();
    float x1();
    float y1();
    float s1();
    float t1();
    STBTTAlignedQuad x0(float x0);
    STBTTAlignedQuad y0(float y0);
    STBTTAlignedQuad s0(float s0);
    STBTTAlignedQuad t0(float t0);
    STBTTAlignedQuad x1(float x1);
    STBTTAlignedQuad y1(float y1);
    STBTTAlignedQuad s1(float s1);
    STBTTAlignedQuad t1(float t1);
}
