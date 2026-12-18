// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct STBTTPackRange {
        float font_size;
        int first_unicode_codepoint_in_range;
        int* array_of_unicode_codepoints;
        int num_chars;
        stbtt_packedchar* chardata_for_range;
        unsigned char h_oversample;
        unsigned char v_oversample;
    }""")
public interface STBTTPackRange {
    StructBinder<STBTTPackRange> $ = ffmStruct(STBTTPackRange.class)
        .m("font_size", float32)
        .m("first_unicode_codepoint_in_range", cint)
        .m("array_of_unicode_codepoints", cint.p())
        .m("num_chars", cint)
        .m("chardata_for_range", STBTTPackedChar.$.p())
        .m("h_oversample", unsigned_char)
        .m("v_oversample", unsigned_char)
        .build();
    float font_size();
    int first_unicode_codepoint_in_range();
    MemorySegment array_of_unicode_codepoints();
    int num_chars();
    @Nullable STBTTPackedChar chardata_for_range();
    byte h_oversample();
    byte v_oversample();
    STBTTPackRange font_size(float font_size);
    STBTTPackRange first_unicode_codepoint_in_range(int first_unicode_codepoint_in_range);
    STBTTPackRange array_of_unicode_codepoints(@FFMNullable MemorySegment array_of_unicode_codepoints);
    STBTTPackRange num_chars(int num_chars);
    STBTTPackRange chardata_for_range(@Nullable STBTTPackedChar chardata_for_range);
    STBTTPackRange h_oversample(byte h_oversample);
    STBTTPackRange v_oversample(byte v_oversample);
}
