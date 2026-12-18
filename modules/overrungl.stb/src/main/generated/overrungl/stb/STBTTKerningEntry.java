// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct STBTTKerningEntry {
        int glyph1;
        int glyph2;
        int advance;
    }""")
public interface STBTTKerningEntry {
    StructBinder<STBTTKerningEntry> $ = ffmStruct(STBTTKerningEntry.class)
        .m("glyph1", cint)
        .m("glyph2", cint)
        .m("advance", cint)
        .build();
    int glyph1();
    int glyph2();
    int advance();
    STBTTKerningEntry glyph1(int glyph1);
    STBTTKerningEntry glyph2(int glyph2);
    STBTTKerningEntry advance(int advance);
}
