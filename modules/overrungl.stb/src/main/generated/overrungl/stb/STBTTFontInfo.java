// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct STBTTFontInfo {
        void* userdata;
        unsigned char* data;
        int fontstart;
        int numGlyphs;
        int loca;
        int head;
        int glyf;
        int hhea;
        int hmtx;
        int kern;
        int gpos;
        int svg;
        int index_map;
        int indexToLocFormat;
        stbtt__buf cff;
        stbtt__buf charstrings;
        stbtt__buf gsubrs;
        stbtt__buf subrs;
        stbtt__buf fontdicts;
        stbtt__buf fdselect;
    }""")
public interface STBTTFontInfo {
    StructBinder<STBTTFontInfo> $ = ffmStruct(STBTTFontInfo.class)
        .m("userdata", opaque.p())
        .m("data", unsigned_char.p())
        .m("fontstart", cint)
        .m("numGlyphs", cint)
        .m("loca", cint)
        .m("head", cint)
        .m("glyf", cint)
        .m("hhea", cint)
        .m("hmtx", cint)
        .m("kern", cint)
        .m("gpos", cint)
        .m("svg", cint)
        .m("index_map", cint)
        .m("indexToLocFormat", cint)
        .m("cff", STBTT__buf.$)
        .m("charstrings", STBTT__buf.$)
        .m("gsubrs", STBTT__buf.$)
        .m("subrs", STBTT__buf.$)
        .m("fontdicts", STBTT__buf.$)
        .m("fdselect", STBTT__buf.$)
        .build();
    MemorySegment userdata();
    MemorySegment data();
    int fontstart();
    int numGlyphs();
    int loca();
    int head();
    int glyf();
    int hhea();
    int hmtx();
    int kern();
    int gpos();
    int svg();
    int index_map();
    int indexToLocFormat();
    MemorySegment cff();
    MemorySegment charstrings();
    MemorySegment gsubrs();
    MemorySegment subrs();
    MemorySegment fontdicts();
    MemorySegment fdselect();
    STBTTFontInfo userdata(@FFMNullable MemorySegment userdata);
    STBTTFontInfo data(@FFMNullable MemorySegment data);
    STBTTFontInfo fontstart(int fontstart);
    STBTTFontInfo numGlyphs(int numGlyphs);
    STBTTFontInfo loca(int loca);
    STBTTFontInfo head(int head);
    STBTTFontInfo glyf(int glyf);
    STBTTFontInfo hhea(int hhea);
    STBTTFontInfo hmtx(int hmtx);
    STBTTFontInfo kern(int kern);
    STBTTFontInfo gpos(int gpos);
    STBTTFontInfo svg(int svg);
    STBTTFontInfo index_map(int index_map);
    STBTTFontInfo indexToLocFormat(int indexToLocFormat);
    STBTTFontInfo cff(@FFMNullable MemorySegment cff);
    STBTTFontInfo charstrings(@FFMNullable MemorySegment charstrings);
    STBTTFontInfo gsubrs(@FFMNullable MemorySegment gsubrs);
    STBTTFontInfo subrs(@FFMNullable MemorySegment subrs);
    STBTTFontInfo fontdicts(@FFMNullable MemorySegment fontdicts);
    STBTTFontInfo fdselect(@FFMNullable MemorySegment fdselect);
}
