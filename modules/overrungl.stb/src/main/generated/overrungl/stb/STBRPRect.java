// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct STBRPRect {
        int id;
        stbrp_coord w;
        stbrp_coord h;
        stbrp_coord x;
        stbrp_coord y;
        int was_packed;
    }""")
public interface STBRPRect {
    StructBinder<STBRPRect> $ = ffmStruct(STBRPRect.class)
        .m("id", cint)
        .m("w", cint)
        .m("h", cint)
        .m("x", cint)
        .m("y", cint)
        .m("was_packed", cint)
        .build();
    int id();
    int w();
    int h();
    int x();
    int y();
    int was_packed();
    STBRPRect id(int id);
    STBRPRect w(int w);
    STBRPRect h(int h);
    STBRPRect x(int x);
    STBRPRect y(int y);
    STBRPRect was_packed(int was_packed);
}
