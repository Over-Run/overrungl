// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMCharset(FFMCharset.Type.UTF8)
@FFMJNI
@FFMPrefix("stbtt_")
@NullMarked
public interface STBTrueType {
    int STBTT_MACSTYLE_DONTCARE = 0;
    int STBTT_MACSTYLE_BOLD = 1;
    int STBTT_MACSTYLE_ITALIC = 2;
    int STBTT_MACSTYLE_UNDERSCORE = 4;
    int STBTT_MACSTYLE_NONE = 8;
    int STBTT_vmove = 1;
    int STBTT_vline = 2;
    int STBTT_vcurve = 3;
    int STBTT_vcubic = 4;
    int STBTT_PLATFORM_ID_UNICODE = 0;
    int STBTT_PLATFORM_ID_MAC = 1;
    int STBTT_PLATFORM_ID_ISO = 2;
    int STBTT_PLATFORM_ID_MICROSOFT = 3;
    int STBTT_UNICODE_EID_UNICODE_1_0 = 0;
    int STBTT_UNICODE_EID_UNICODE_1_1 = 1;
    int STBTT_UNICODE_EID_ISO_10646 = 2;
    int STBTT_UNICODE_EID_UNICODE_2_0_BMP = 3;
    int STBTT_UNICODE_EID_UNICODE_2_0_FULL = 4;
    int STBTT_MS_EID_SYMBOL = 0;
    int STBTT_MS_EID_UNICODE_BMP = 1;
    int STBTT_MS_EID_SHIFTJIS = 2;
    int STBTT_MS_EID_UNICODE_FULL = 10;
    int STBTT_MAC_EID_ROMAN = 0;
    int STBTT_MAC_EID_ARABIC = 4;
    int STBTT_MAC_EID_JAPANESE = 1;
    int STBTT_MAC_EID_HEBREW = 5;
    int STBTT_MAC_EID_CHINESE_TRAD = 2;
    int STBTT_MAC_EID_GREEK = 6;
    int STBTT_MAC_EID_KOREAN = 3;
    int STBTT_MAC_EID_RUSSIAN = 7;
    int STBTT_MS_LANG_ENGLISH = 1033;
    int STBTT_MS_LANG_ITALIAN = 1040;
    int STBTT_MS_LANG_CHINESE = 2052;
    int STBTT_MS_LANG_JAPANESE = 1041;
    int STBTT_MS_LANG_DUTCH = 1043;
    int STBTT_MS_LANG_KOREAN = 1042;
    int STBTT_MS_LANG_FRENCH = 1036;
    int STBTT_MS_LANG_RUSSIAN = 1049;
    int STBTT_MS_LANG_GERMAN = 1031;
    int STBTT_MS_LANG_SPANISH = 1033;
    int STBTT_MS_LANG_HEBREW = 1037;
    int STBTT_MS_LANG_SWEDISH = 1053;
    int STBTT_MAC_LANG_ENGLISH = 0;
    int STBTT_MAC_LANG_JAPANESE = 11;
    int STBTT_MAC_LANG_ARABIC = 12;
    int STBTT_MAC_LANG_KOREAN = 23;
    int STBTT_MAC_LANG_DUTCH = 4;
    int STBTT_MAC_LANG_RUSSIAN = 32;
    int STBTT_MAC_LANG_FRENCH = 1;
    int STBTT_MAC_LANG_SPANISH = 6;
    int STBTT_MAC_LANG_GERMAN = 2;
    int STBTT_MAC_LANG_SWEDISH = 5;
    int STBTT_MAC_LANG_HEBREW = 10;
    int STBTT_MAC_LANG_CHINESE_SIMPLIFIED = 33;
    int STBTT_MAC_LANG_ITALIAN = 3;
    int STBTT_MAC_LANG_CHINESE_TRAD = 19;

    @FFMDefinition("int Java_org_lwjgl_stb_STBTruetype_nstbtt_1BakeFontBitmap(const unsigned char* data, int offset, float pixel_height, unsigned char* pixels, int pw, int ph, int first_char, int num_chars, stbtt_bakedchar* chardata)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1BakeFontBitmap")
    @FFMNoPrefix
    int BakeFontBitmap(@FFMNullable MemorySegment data, int offset, float pixel_height, @FFMNullable MemorySegment pixels, int pw, int ph, int first_char, int num_chars, @Nullable STBTTBakedChar chardata);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetBakedQuad__JIIIJJJI(const stbtt_bakedchar* chardata, int pw, int ph, int char_index, float* xpos, float* ypos, stbtt_aligned_quad* q, int opengl_fillrule)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetBakedQuad__JIIIJJJI")
    @FFMNoPrefix
    void GetBakedQuad(@Nullable STBTTBakedChar chardata, int pw, int ph, int char_index, @FFMNullable MemorySegment xpos, @FFMNullable MemorySegment ypos, @Nullable STBTTAlignedQuad q, int opengl_fillrule);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetScaledFontVMetrics__JIFJJJ(const unsigned char* fontdata, int index, float size, float* ascent, float* descent, float* lineGap)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetScaledFontVMetrics__JIFJJJ")
    @FFMNoPrefix
    void GetScaledFontVMetrics(@FFMNullable MemorySegment fontdata, int index, float size, @FFMNullable MemorySegment ascent, @FFMNullable MemorySegment descent, @FFMNullable MemorySegment lineGap);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBTruetype_nstbtt_1PackBegin(stbtt_pack_context* spc, unsigned char* pixels, int width, int height, int stride_in_bytes, int padding, void* alloc_context)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1PackBegin")
    @FFMNoPrefix
    @FFMBooleanInt boolean PackBegin(@FFMNullable MemorySegment spc, @FFMNullable MemorySegment pixels, int width, int height, int stride_in_bytes, int padding, @FFMNullable MemorySegment alloc_context);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1PackEnd(stbtt_pack_context* spc)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1PackEnd")
    @FFMNoPrefix
    void PackEnd(@FFMNullable MemorySegment spc);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBTruetype_nstbtt_1PackFontRange(stbtt_pack_context* spc, const unsigned char* fontdata, int font_index, float font_size, int first_unicode_char_in_range, int num_chars_in_range, stbtt_packedchar* chardata_for_range)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1PackFontRange")
    @FFMNoPrefix
    @FFMBooleanInt boolean PackFontRange(@FFMNullable MemorySegment spc, @FFMNullable MemorySegment fontdata, int font_index, float font_size, int first_unicode_char_in_range, int num_chars_in_range, @Nullable STBTTPackedChar chardata_for_range);

    @FFMDefinition("int Java_org_lwjgl_stb_STBTruetype_nstbtt_1PackFontRanges(stbtt_pack_context* spc, const unsigned char* fontdata, int font_index, stbtt_pack_range* ranges, int num_ranges)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1PackFontRanges")
    @FFMNoPrefix
    int PackFontRanges(@FFMNullable MemorySegment spc, @FFMNullable MemorySegment fontdata, int font_index, @Nullable STBTTPackRange ranges, int num_ranges);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1PackSetOversampling(stbtt_pack_context* spc, unsigned int h_oversample, unsigned int v_oversample)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1PackSetOversampling")
    @FFMNoPrefix
    void PackSetOversampling(@FFMNullable MemorySegment spc, int h_oversample, int v_oversample);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1PackSetSkipMissingCodepoints(stbtt_pack_context* spc, int skip)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1PackSetSkipMissingCodepoints")
    @FFMNoPrefix
    void PackSetSkipMissingCodepoints(@FFMNullable MemorySegment spc, int skip);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetPackedQuad__JIIIJJJI(const stbtt_packedchar* chardata, int pw, int ph, int char_index, float* xpos, float* ypos, stbtt_aligned_quad* q, int align_to_integer)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetPackedQuad__JIIIJJJI")
    @FFMNoPrefix
    void GetPackedQuad(@Nullable STBTTPackedChar chardata, int pw, int ph, int char_index, @FFMNullable MemorySegment xpos, @FFMNullable MemorySegment ypos, @Nullable STBTTAlignedQuad q, int align_to_integer);

    @FFMDefinition("int Java_org_lwjgl_stb_STBTruetype_nstbtt_1PackFontRangesGatherRects(stbtt_pack_context* spc, const stbtt_fontinfo* info, stbtt_pack_range* ranges, int num_ranges, stbrp_rect* rects)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1PackFontRangesGatherRects")
    @FFMNoPrefix
    int PackFontRangesGatherRects(@FFMNullable MemorySegment spc, @FFMNullable MemorySegment info, @Nullable STBTTPackRange ranges, int num_ranges, @FFMNullable MemorySegment rects);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1PackFontRangesPackRects(stbtt_pack_context* spc, stbrp_rect* rects, int num_rects)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1PackFontRangesPackRects")
    @FFMNoPrefix
    void PackFontRangesPackRects(@FFMNullable MemorySegment spc, @FFMNullable MemorySegment rects, int num_rects);

    @FFMDefinition("int Java_org_lwjgl_stb_STBTruetype_nstbtt_1PackFontRangesRenderIntoRects(stbtt_pack_context* spc, const stbtt_fontinfo* info, stbtt_pack_range* ranges, int num_ranges, stbrp_rect* rects)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1PackFontRangesRenderIntoRects")
    @FFMNoPrefix
    int PackFontRangesRenderIntoRects(@FFMNullable MemorySegment spc, @FFMNullable MemorySegment info, @Nullable STBTTPackRange ranges, int num_ranges, @FFMNullable MemorySegment rects);

    @FFMDefinition("int Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetNumberOfFonts(const unsigned char* data)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetNumberOfFonts")
    @FFMNoPrefix
    int GetNumberOfFonts(@FFMNullable MemorySegment data);

    @FFMDefinition("int Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetFontOffsetForIndex(const unsigned char* data, int index)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetFontOffsetForIndex")
    @FFMNoPrefix
    int GetFontOffsetForIndex(@FFMNullable MemorySegment data, int index);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBTruetype_nstbtt_1InitFont(stbtt_fontinfo* info, const unsigned char* data, int offset)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1InitFont")
    @FFMNoPrefix
    @FFMBooleanInt boolean InitFont(@Nullable STBTTFontInfo info, @FFMNullable MemorySegment data, int offset);

    @FFMDefinition("int Java_org_lwjgl_stb_STBTruetype_nstbtt_1FindGlyphIndex(const stbtt_fontinfo* info, int unicode_codepoint)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1FindGlyphIndex")
    @FFMNoPrefix
    int FindGlyphIndex(@Nullable STBTTFontInfo info, int unicode_codepoint);

    @FFMDefinition("float Java_org_lwjgl_stb_STBTruetype_nstbtt_1ScaleForPixelHeight(const stbtt_fontinfo* info, float pixels)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1ScaleForPixelHeight")
    @FFMNoPrefix
    float ScaleForPixelHeight(@Nullable STBTTFontInfo info, float pixels);

    @FFMDefinition("float Java_org_lwjgl_stb_STBTruetype_nstbtt_1ScaleForMappingEmToPixels(const stbtt_fontinfo* info, float pixels)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1ScaleForMappingEmToPixels")
    @FFMNoPrefix
    float ScaleForMappingEmToPixels(@Nullable STBTTFontInfo info, float pixels);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetFontVMetrics__JJJJ(const stbtt_fontinfo* info, int* ascent, int* descent, int* lineGap)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetFontVMetrics__JJJJ")
    @FFMNoPrefix
    void GetFontVMetrics(@Nullable STBTTFontInfo info, @FFMNullable MemorySegment ascent, @FFMNullable MemorySegment descent, @FFMNullable MemorySegment lineGap);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetFontVMetricsOS2__JJJJ(const stbtt_fontinfo* info, int* typoAscent, int* typoDescent, int* typoLineGap)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetFontVMetricsOS2__JJJJ")
    @FFMNoPrefix
    @FFMBooleanInt boolean GetFontVMetricsOS2(@Nullable STBTTFontInfo info, @FFMNullable MemorySegment typoAscent, @FFMNullable MemorySegment typoDescent, @FFMNullable MemorySegment typoLineGap);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetFontBoundingBox__JJJJJ(const stbtt_fontinfo* info, int* x0, int* y0, int* x1, int* y1)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetFontBoundingBox__JJJJJ")
    @FFMNoPrefix
    void GetFontBoundingBox(@Nullable STBTTFontInfo info, @FFMNullable MemorySegment x0, @FFMNullable MemorySegment y0, @FFMNullable MemorySegment x1, @FFMNullable MemorySegment y1);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetCodepointHMetrics__JIJJ(const stbtt_fontinfo* info, int codepoint, int* advanceWidth, int* leftSideBearing)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetCodepointHMetrics__JIJJ")
    @FFMNoPrefix
    void GetCodepointHMetrics(@Nullable STBTTFontInfo info, int codepoint, @FFMNullable MemorySegment advanceWidth, @FFMNullable MemorySegment leftSideBearing);

    @FFMDefinition("int Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetCodepointKernAdvance(const stbtt_fontinfo* info, int ch1, int ch2)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetCodepointKernAdvance")
    @FFMNoPrefix
    int GetCodepointKernAdvance(@Nullable STBTTFontInfo info, int ch1, int ch2);

    @FFMDefinition("int Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetCodepointBox__JIJJJJ(const stbtt_fontinfo* info, int codepoint, int* x0, int* y0, int* x1, int* y1)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetCodepointBox__JIJJJJ")
    @FFMNoPrefix
    int GetCodepointBox(@Nullable STBTTFontInfo info, int codepoint, @FFMNullable MemorySegment x0, @FFMNullable MemorySegment y0, @FFMNullable MemorySegment x1, @FFMNullable MemorySegment y1);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetGlyphHMetrics__JIJJ(const stbtt_fontinfo* info, int glyph_index, int* advanceWidth, int* leftSideBearing)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetGlyphHMetrics__JIJJ")
    @FFMNoPrefix
    void GetGlyphHMetrics(@Nullable STBTTFontInfo info, int glyph_index, @FFMNullable MemorySegment advanceWidth, @FFMNullable MemorySegment leftSideBearing);

    @FFMDefinition("int Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetGlyphKernAdvance(const stbtt_fontinfo* info, int glyph1, int glyph2)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetGlyphKernAdvance")
    @FFMNoPrefix
    int GetGlyphKernAdvance(@Nullable STBTTFontInfo info, int glyph1, int glyph2);

    @FFMDefinition("int Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetGlyphBox__JIJJJJ(const stbtt_fontinfo* info, int glyph_index, int* x0, int* y0, int* x1, int* y1)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetGlyphBox__JIJJJJ")
    @FFMNoPrefix
    int GetGlyphBox(@Nullable STBTTFontInfo info, int glyph_index, @FFMNullable MemorySegment x0, @FFMNullable MemorySegment y0, @FFMNullable MemorySegment x1, @FFMNullable MemorySegment y1);

    @FFMDefinition("int Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetKerningTableLength(const stbtt_fontinfo* info)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetKerningTableLength")
    @FFMNoPrefix
    int GetKerningTableLength(@Nullable STBTTFontInfo info);

    @FFMDefinition("int Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetKerningTable(const stbtt_fontinfo* info, stbtt_kerningentry* table, int table_length)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetKerningTable")
    @FFMNoPrefix
    int GetKerningTable(@Nullable STBTTFontInfo info, @Nullable STBTTKerningEntry table, int table_length);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBTruetype_nstbtt_1IsGlyphEmpty(const stbtt_fontinfo* info, int glyph_index)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1IsGlyphEmpty")
    @FFMNoPrefix
    @FFMBooleanInt boolean IsGlyphEmpty(@Nullable STBTTFontInfo info, int glyph_index);

    @FFMDefinition("int Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetCodepointShape(const stbtt_fontinfo* info, int unicode_codepoint, stbtt_vertex** vertices)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetCodepointShape")
    @FFMNoPrefix
    int GetCodepointShape(@Nullable STBTTFontInfo info, int unicode_codepoint, @FFMNullable MemorySegment vertices);

    @FFMDefinition("int Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetGlyphShape(const stbtt_fontinfo* info, int glyph_index, stbtt_vertex** vertices)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetGlyphShape")
    @FFMNoPrefix
    int GetGlyphShape(@Nullable STBTTFontInfo info, int glyph_index, @FFMNullable MemorySegment vertices);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1FreeShape(const stbtt_fontinfo* info, stbtt_vertex* vertices)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1FreeShape")
    @FFMNoPrefix
    void FreeShape(@Nullable STBTTFontInfo info, @Nullable STBTTVertex vertices);

    @FFMDefinition("unsigned char* Java_org_lwjgl_stb_STBTruetype_nstbtt_1FindSVGDoc(const stbtt_fontinfo* info, int gl)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1FindSVGDoc")
    @FFMNoPrefix
    MemorySegment FindSVGDoc(@Nullable STBTTFontInfo info, int gl);

    @FFMDefinition("int Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetCodepointSVG(const stbtt_fontinfo* info, int unicode_codepoint, const char** svg)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetCodepointSVG")
    @FFMNoPrefix
    int GetCodepointSVG(@Nullable STBTTFontInfo info, int unicode_codepoint, @FFMNullable MemorySegment svg);

    @FFMDefinition("int Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetGlyphSVG(const stbtt_fontinfo* info, int gl, const char** svg)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetGlyphSVG")
    @FFMNoPrefix
    int GetGlyphSVG(@Nullable STBTTFontInfo info, int gl, @FFMNullable MemorySegment svg);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1FreeBitmap(unsigned char* bitmap, void* userdata)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1FreeBitmap")
    @FFMNoPrefix
    void FreeBitmap(@FFMNullable MemorySegment bitmap, @FFMNullable MemorySegment userdata);

    @FFMDefinition("unsigned char* Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetCodepointBitmap__JFFIJJJJ(const stbtt_fontinfo* info, float scale_x, float scale_y, int codepoint, int* width, int* height, int* xoff, int* yoff)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetCodepointBitmap__JFFIJJJJ")
    @FFMNoPrefix
    MemorySegment GetCodepointBitmap(@Nullable STBTTFontInfo info, float scale_x, float scale_y, int codepoint, @FFMNullable MemorySegment width, @FFMNullable MemorySegment height, @FFMNullable MemorySegment xoff, @FFMNullable MemorySegment yoff);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetCodepointBitmapSubpixel__JFFFFIJJJJ(const stbtt_fontinfo* font, int codepoint, float scale_x, float scale_y, float shift_x, float shift_y, int* ix0, int* iy0, int* ix1, int* iy1)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetCodepointBitmapSubpixel__JFFFFIJJJJ")
    @FFMNoPrefix
    void GetCodepointBitmapBoxSubpixel(@Nullable STBTTFontInfo font, int codepoint, float scale_x, float scale_y, float shift_x, float shift_y, @FFMNullable MemorySegment ix0, @FFMNullable MemorySegment iy0, @FFMNullable MemorySegment ix1, @FFMNullable MemorySegment iy1);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1MakeCodepointBitmap(const stbtt_fontinfo* info, unsigned char* output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, int codepoint)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1MakeCodepointBitmap")
    @FFMNoPrefix
    void MakeCodepointBitmap(@Nullable STBTTFontInfo info, @FFMNullable MemorySegment output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, int codepoint);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1MakeCodepointBitmapSubpixel(const stbtt_fontinfo* info, unsigned char* output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, float shift_x, float shift_y, int codepoint)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1MakeCodepointBitmapSubpixel")
    @FFMNoPrefix
    void MakeCodepointBitmapSubpixel(@Nullable STBTTFontInfo info, @FFMNullable MemorySegment output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, float shift_x, float shift_y, int codepoint);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1MakeCodepointBitmapSubpixelPrefilter__JJIIIFFFFIIJJI(const stbtt_fontinfo* info, unsigned char* output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, float shift_x, float shift_y, int oversample_x, int oversample_y, float* sub_x, float* sub_y, int codepoint)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1MakeCodepointBitmapSubpixelPrefilter__JJIIIFFFFIIJJI")
    @FFMNoPrefix
    void MakeCodepointBitmapSubpixelPrefilter(@Nullable STBTTFontInfo info, @FFMNullable MemorySegment output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, float shift_x, float shift_y, int oversample_x, int oversample_y, @FFMNullable MemorySegment sub_x, @FFMNullable MemorySegment sub_y, int codepoint);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetCodepointBitmapBox__JIFFJJJJ(const stbtt_fontinfo* font, int codepoint, float scale_x, float scale_y, int* ix0, int* iy0, int* ix1, int* iy1)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetCodepointBitmapBox__JIFFJJJJ")
    @FFMNoPrefix
    void GetCodepointBitmapBox(@Nullable STBTTFontInfo font, int codepoint, float scale_x, float scale_y, @FFMNullable MemorySegment ix0, @FFMNullable MemorySegment iy0, @FFMNullable MemorySegment ix1, @FFMNullable MemorySegment iy1);

    @FFMDefinition("unsigned char* Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetGlyphBitmap__JFFIJJJJ(const stbtt_fontinfo* info, float scale_x, float scale_y, int glyph, int* width, int* height, int* xoff, int* yoff)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetGlyphBitmap__JFFIJJJJ")
    @FFMNoPrefix
    MemorySegment GetGlyphBitmap(@Nullable STBTTFontInfo info, float scale_x, float scale_y, int glyph, @FFMNullable MemorySegment width, @FFMNullable MemorySegment height, @FFMNullable MemorySegment xoff, @FFMNullable MemorySegment yoff);

    @FFMDefinition("unsigned char* Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetGlyphBitmapSubpixel__JFFFFIJJJJ(const stbtt_fontinfo* info, float scale_x, float scale_y, float shift_x, float shift_y, int glyph, int* width, int* height, int* xoff, int* yoff)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetGlyphBitmapSubpixel__JFFFFIJJJJ")
    @FFMNoPrefix
    MemorySegment GetGlyphBitmapSubpixel(@Nullable STBTTFontInfo info, float scale_x, float scale_y, float shift_x, float shift_y, int glyph, @FFMNullable MemorySegment width, @FFMNullable MemorySegment height, @FFMNullable MemorySegment xoff, @FFMNullable MemorySegment yoff);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1MakeGlyphBitmap(const stbtt_fontinfo* info, unsigned char* output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, int glyph)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1MakeGlyphBitmap")
    @FFMNoPrefix
    void MakeGlyphBitmap(@Nullable STBTTFontInfo info, @FFMNullable MemorySegment output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, int glyph);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1MakeGlyphBitmapSubpixel(const stbtt_fontinfo* info, unsigned char* output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, float shift_x, float shift_y, int glyph)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1MakeGlyphBitmapSubpixel")
    @FFMNoPrefix
    void MakeGlyphBitmapSubpixel(@Nullable STBTTFontInfo info, @FFMNullable MemorySegment output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, float shift_x, float shift_y, int glyph);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1MakeGlyphBitmapSubpixelPrefilter__JJIIIFFFFIIJJI(const stbtt_fontinfo* info, unsigned char* output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, float shift_x, float shift_y, int oversample_x, int oversample_y, float* sub_x, float* sub_y, int glyph)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1MakeGlyphBitmapSubpixelPrefilter__JJIIIFFFFIIJJI")
    @FFMNoPrefix
    void MakeGlyphBitmapSubpixelPrefilter(@Nullable STBTTFontInfo info, @FFMNullable MemorySegment output, int out_w, int out_h, int out_stride, float scale_x, float scale_y, float shift_x, float shift_y, int oversample_x, int oversample_y, @FFMNullable MemorySegment sub_x, @FFMNullable MemorySegment sub_y, int glyph);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetGlyphBitmapBox__JIFFJJJJ(const stbtt_fontinfo* font, int glyph, float scale_x, float scale_y, int* ix0, int* iy0, int* ix1, int* iy1)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetGlyphBitmapBox__JIFFJJJJ")
    @FFMNoPrefix
    void GetGlyphBitmapBox(@Nullable STBTTFontInfo font, int glyph, float scale_x, float scale_y, @FFMNullable MemorySegment ix0, @FFMNullable MemorySegment iy0, @FFMNullable MemorySegment ix1, @FFMNullable MemorySegment iy1);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetGlyphBitmapBoxSubpixel__JIFFFFJJJJ(const stbtt_fontinfo* font, int glyph, float scale_x, float scale_y, float shift_x, float shift_y, int* ix0, int* iy0, int* ix1, int* iy1)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetGlyphBitmapBoxSubpixel__JIFFFFJJJJ")
    @FFMNoPrefix
    void GetGlyphBitmapBoxSubpixel(@Nullable STBTTFontInfo font, int glyph, float scale_x, float scale_y, float shift_x, float shift_y, @FFMNullable MemorySegment ix0, @FFMNullable MemorySegment iy0, @FFMNullable MemorySegment ix1, @FFMNullable MemorySegment iy1);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1Rasterize(stbtt__bitmap* result, float flatness_in_pixels, stbtt_vertex* vertices, int num_verts, float scale_x, float scale_y, float shift_x, float shift_y, int x_off, int y_off, int invert, void* userdata)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1Rasterize")
    @FFMNoPrefix
    void Rasterize(@Nullable STBTT__bitmap result, float flatness_in_pixels, @Nullable STBTTVertex vertices, int num_verts, float scale_x, float scale_y, float shift_x, float shift_y, int x_off, int y_off, int invert, @FFMNullable MemorySegment userdata);

    @FFMDefinition("void Java_org_lwjgl_stb_STBTruetype_nstbtt_1FreeSDF(unsigned char* bitmap, void* userdata)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1FreeSDF")
    @FFMNoPrefix
    void FreeSDF(@FFMNullable MemorySegment bitmap, @FFMNullable MemorySegment userdata);

    @FFMDefinition("unsigned char* Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetGlyphSDF__JFIIBFJJJJ(const stbtt_fontinfo* info, float scale, int glyph, int padding, unsigned char onedge_value, float pixel_dist_scale, int* width, int* height, int* xoff, int* yoff)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetGlyphSDF__JFIIBFJJJJ")
    @FFMNoPrefix
    MemorySegment GetGlyphSDF(@Nullable STBTTFontInfo info, float scale, int glyph, int padding, byte onedge_value, float pixel_dist_scale, @FFMNullable MemorySegment width, @FFMNullable MemorySegment height, @FFMNullable MemorySegment xoff, @FFMNullable MemorySegment yoff);

    @FFMDefinition("unsigned char* Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetCodepointSDF__JFIIBFJJJJ(const stbtt_fontinfo* info, float scale, int codepoint, int padding, unsigned char onedge_value, float pixel_dist_scale, int* width, int* height, int* xoff, int* yoff)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetCodepointSDF__JFIIBFJJJJ")
    @FFMNoPrefix
    MemorySegment GetCodepointSDF(@Nullable STBTTFontInfo info, float scale, int codepoint, int padding, byte onedge_value, float pixel_dist_scale, @FFMNullable MemorySegment width, @FFMNullable MemorySegment height, @FFMNullable MemorySegment xoff, @FFMNullable MemorySegment yoff);

    @FFMDefinition("int Java_org_lwjgl_stb_STBTruetype_nstbtt_1FindMatchingFont(const unsigned char* fontdata, const char* name, int flags)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1FindMatchingFont")
    @FFMNoPrefix
    int FindMatchingFont(@FFMNullable MemorySegment fontdata, @FFMNullable MemorySegment name, int flags);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBTruetype_nstbtt_1CompareUTF8toUTF16_1bigendian(const char* s1, int len1, const char* s2, int len2)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1CompareUTF8toUTF16_1bigendian")
    @FFMNoPrefix
    @FFMBooleanInt boolean CompareUTF8toUTF16_bigendian(@FFMNullable MemorySegment s1, int len1, @FFMNullable MemorySegment s2, int len2);

    @FFMDefinition("const char* Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetFontNameString(const stbtt_fontinfo* font, int* length, int platformID, int encodingID, int languageID, int nameID)")
    @FFMName("Java_org_lwjgl_stb_STBTruetype_nstbtt_1GetFontNameString")
    @FFMNoPrefix
    MemorySegment GetFontNameString(@Nullable STBTTFontInfo font, @FFMNullable MemorySegment length, int platformID, int encodingID, int languageID, int nameID);


    static STBTrueType create(SymbolLookup lookup) {
        STBLibrary.init();
        var cfg = ffmConfigBuilder(MethodHandles.lookup()).withSymbolLookup(lookup).build();
        return ffmGenerate(STBTrueType.class, cfg);
    }

    static STBTrueType load() {
        return create(STBLibrary.lookup());
    }

    public static float STBTT_POINT_SIZE(float x) {
        return -x;
    }
}
