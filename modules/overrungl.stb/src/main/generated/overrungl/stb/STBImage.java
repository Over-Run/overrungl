// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMCharset(FFMCharset.Type.UTF8)
@FFMJNI
@FFMPrefix("stbi_")
@NullMarked
public interface STBImage {
    int STBI_default = 0;
    int STBI_grey = 1;
    int STBI_grey_alpha = 2;
    int STBI_rgb = 3;
    int STBI_rgb_alpha = 4;

    @FFMDefinition("stbi_uc* Java_org_lwjgl_stb_STBImage_nstbi_1load_1from_1memory__JIJJJI(stbi_uc const * buffer, int len, int* x, int* y, int* channels_in_file, int desired_channels)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1load_1from_1memory__JIJJJI")
    @FFMNoPrefix
    MemorySegment load_from_memory(@FFMNullable MemorySegment buffer, int len, @FFMNullable MemorySegment x, @FFMNullable MemorySegment y, @FFMNullable MemorySegment channels_in_file, int desired_channels);

    @FFMDefinition("stbi_uc* Java_org_lwjgl_stb_STBImage_nstbi_1load_1from_1callbacks__JJJJJI(stbi_io_callbacks const * clbk, void* user, int* x, int* y, int* channels_in_file, int desired_channels)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1load_1from_1callbacks__JJJJJI")
    @FFMNoPrefix
    MemorySegment load_from_callbacks(@Nullable STBIIOCallbacks clbk, @FFMNullable MemorySegment user, @FFMNullable MemorySegment x, @FFMNullable MemorySegment y, @FFMNullable MemorySegment channels_in_file, int desired_channels);

    @FFMDefinition("stbi_uc* Java_org_lwjgl_stb_STBImage_nstbi_1load__JJJJI(char const * filename, int* x, int* y, int* channels_in_file, int desired_channels)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1load__JJJJI")
    @FFMNoPrefix
    MemorySegment load(@FFMNullable MemorySegment filename, @FFMNullable MemorySegment x, @FFMNullable MemorySegment y, @FFMNullable MemorySegment channels_in_file, int desired_channels);

    @FFMDefinition("stbi_uc* Java_org_lwjgl_stb_STBImage_nstbi_1load_1gif_1from_1memory__JIJJJJJI(stbi_uc const * buffer, int len, int** delays, int* x, int* y, int* z, int* comp, int req_comp)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1load_1gif_1from_1memory__JIJJJJJI")
    @FFMNoPrefix
    MemorySegment load_gif_from_memory(@FFMNullable MemorySegment buffer, int len, @FFMNullable MemorySegment delays, @FFMNullable MemorySegment x, @FFMNullable MemorySegment y, @FFMNullable MemorySegment z, @FFMNullable MemorySegment comp, int req_comp);

    @FFMDefinition("stbi_us* Java_org_lwjgl_stb_STBImage_nstbi_1load_116_1from_1memory__JIJJJI(stbi_uc const * buffer, int len, int* x, int* y, int* channels_in_file, int desired_channels)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1load_116_1from_1memory__JIJJJI")
    @FFMNoPrefix
    MemorySegment load_16_from_memory(@FFMNullable MemorySegment buffer, int len, @FFMNullable MemorySegment x, @FFMNullable MemorySegment y, @FFMNullable MemorySegment channels_in_file, int desired_channels);

    @FFMDefinition("stbi_us* Java_org_lwjgl_stb_STBImage_nstbi_1load_116_1from_1callbacks__JJJJJI(stbi_io_callbacks const * clbk, void* user, int* x, int* y, int* channels_in_file, int desired_channels)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1load_116_1from_1callbacks__JJJJJI")
    @FFMNoPrefix
    MemorySegment load_16_from_callbacks(@Nullable STBIIOCallbacks clbk, @FFMNullable MemorySegment user, @FFMNullable MemorySegment x, @FFMNullable MemorySegment y, @FFMNullable MemorySegment channels_in_file, int desired_channels);

    @FFMDefinition("stbi_us* Java_org_lwjgl_stb_STBImage_nstbi_1load_116__JJJJI(char const * filename, int* x, int* y, int* channels_in_file, int desired_channels)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1load_116__JJJJI")
    @FFMNoPrefix
    MemorySegment load_16(@FFMNullable MemorySegment filename, @FFMNullable MemorySegment x, @FFMNullable MemorySegment y, @FFMNullable MemorySegment channels_in_file, int desired_channels);

    @FFMDefinition("float* Java_org_lwjgl_stb_STBImage_nstbi_1loadf_1from_1memory__JIJJJI(stbi_uc const * buffer, int len, int* x, int* y, int* channels_in_file, int desired_channels)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1loadf_1from_1memory__JIJJJI")
    @FFMNoPrefix
    MemorySegment loadf_from_memory(@FFMNullable MemorySegment buffer, int len, @FFMNullable MemorySegment x, @FFMNullable MemorySegment y, @FFMNullable MemorySegment channels_in_file, int desired_channels);

    @FFMDefinition("float* Java_org_lwjgl_stb_STBImage_nstbi_1loadf_1from_1callbacks__JJJJJI(stbi_io_callbacks const * clbk, void* user, int* x, int* y, int* channels_in_file, int desired_channels)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1loadf_1from_1callbacks__JJJJJI")
    @FFMNoPrefix
    MemorySegment loadf_from_callbacks(@Nullable STBIIOCallbacks clbk, @FFMNullable MemorySegment user, @FFMNullable MemorySegment x, @FFMNullable MemorySegment y, @FFMNullable MemorySegment channels_in_file, int desired_channels);

    @FFMDefinition("float* Java_org_lwjgl_stb_STBImage_nstbi_1loadf__JJJJI(char const * filename, int* x, int* y, int* channels_in_file, int desired_channels)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1loadf__JJJJI")
    @FFMNoPrefix
    MemorySegment loadf(@FFMNullable MemorySegment filename, @FFMNullable MemorySegment x, @FFMNullable MemorySegment y, @FFMNullable MemorySegment channels_in_file, int desired_channels);

    @FFMDefinition("void Java_org_lwjgl_stb_STBImage_stbi_1hdr_1to_1ldr_1gamma(float gamma)")
    @FFMName("Java_org_lwjgl_stb_STBImage_stbi_1hdr_1to_1ldr_1gamma")
    @FFMNoPrefix
    void hdr_to_ldr_gamma(float gamma);

    @FFMDefinition("void Java_org_lwjgl_stb_STBImage_stbi_1hdr_1to_1ldr_1scale(float scale)")
    @FFMName("Java_org_lwjgl_stb_STBImage_stbi_1hdr_1to_1ldr_1scale")
    @FFMNoPrefix
    void hdr_to_ldr_scale(float scale);

    @FFMDefinition("void Java_org_lwjgl_stb_STBImage_stbi_1ldr_1to_1hdr_1gamma(float gamma)")
    @FFMName("Java_org_lwjgl_stb_STBImage_stbi_1ldr_1to_1hdr_1gamma")
    @FFMNoPrefix
    void ldr_to_hdr_gamma(float gamma);

    @FFMDefinition("void Java_org_lwjgl_stb_STBImage_stbi_1ldr_1to_1hdr_1scale(float scale)")
    @FFMName("Java_org_lwjgl_stb_STBImage_stbi_1ldr_1to_1hdr_1scale")
    @FFMNoPrefix
    void ldr_to_hdr_scale(float scale);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBImage_nstbi_1is_1hdr_1from_1callbacks(stbi_io_callbacks const * clbk, void* user)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1is_1hdr_1from_1callbacks")
    @FFMNoPrefix
    @FFMBooleanInt boolean is_hdr_from_callbacks(@Nullable STBIIOCallbacks clbk, @FFMNullable MemorySegment user);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBImage_nstbi_1is_1hdr_1from_1memory(stbi_uc const * buffer, int len)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1is_1hdr_1from_1memory")
    @FFMNoPrefix
    @FFMBooleanInt boolean is_hdr_from_memory(@FFMNullable MemorySegment buffer, int len);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBImage_nstbi_1is_1hdr(char const * filename)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1is_1hdr")
    @FFMNoPrefix
    @FFMBooleanInt boolean is_hdr(@FFMNullable MemorySegment filename);

    @FFMDefinition("const char* Java_org_lwjgl_stb_STBImage_nstbi_1failure_1reason()")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1failure_1reason")
    @FFMNoPrefix
    MemorySegment failure_reason();

    @FFMDefinition("void Java_org_lwjgl_stb_STBImage_nstbi_1image_1free(void* retval_from_stbi_load)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1image_1free")
    @FFMNoPrefix
    void image_free(@FFMNullable MemorySegment retval_from_stbi_load);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBImage_nstbi_1info_1from_1memory__JIJJJ(stbi_uc const * buffer, int len, int* x, int* y, int* comp)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1info_1from_1memory__JIJJJ")
    @FFMNoPrefix
    @FFMBooleanInt boolean info_from_memory(@FFMNullable MemorySegment buffer, int len, @FFMNullable MemorySegment x, @FFMNullable MemorySegment y, @FFMNullable MemorySegment comp);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBImage_nstbi_1info_1from_1callbacks__JJJJJ(stbi_io_callbacks const * clbk, void* user, int* x, int* y, int* comp)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1info_1from_1callbacks__JJJJJ")
    @FFMNoPrefix
    @FFMBooleanInt boolean info_from_callbacks(@Nullable STBIIOCallbacks clbk, @FFMNullable MemorySegment user, @FFMNullable MemorySegment x, @FFMNullable MemorySegment y, @FFMNullable MemorySegment comp);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBImage_nstbi_1is_116_1bit_1from_1memory(stbi_uc const * buffer, int len)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1is_116_1bit_1from_1memory")
    @FFMNoPrefix
    @FFMBooleanInt boolean is_16_bit_from_memory(@FFMNullable MemorySegment buffer, int len);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBImage_nstbi_1is_116_1bit_1from_1callbacks(stbi_io_callbacks const * clbk, void* user)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1is_116_1bit_1from_1callbacks")
    @FFMNoPrefix
    @FFMBooleanInt boolean is_16_bit_from_callbacks(@Nullable STBIIOCallbacks clbk, @FFMNullable MemorySegment user);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBImage_nstbi_1info__JJJJ(char const * filename, int* x, int* y, int* comp)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1info__JJJJ")
    @FFMNoPrefix
    @FFMBooleanInt boolean info(@FFMNullable MemorySegment filename, @FFMNullable MemorySegment x, @FFMNullable MemorySegment y, @FFMNullable MemorySegment comp);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBImage_nstbi_1is_116_1bit(char const * filename)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1is_116_1bit")
    @FFMNoPrefix
    @FFMBooleanInt boolean is_16_bit(@FFMNullable MemorySegment filename);

    @FFMDefinition("void Java_org_lwjgl_stb_STBImage_nstbi_1set_1unpremultiply_1on_1load(STBbool flag_true_if_should_unpremultiply)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1set_1unpremultiply_1on_1load")
    @FFMNoPrefix
    void set_unpremultiply_on_load(@FFMBooleanInt boolean flag_true_if_should_unpremultiply);

    @FFMDefinition("void Java_org_lwjgl_stb_STBImage_nstbi_1convert_1iphone_1png_1to_1rgb(STBbool flag_true_if_should_convert)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1convert_1iphone_1png_1to_1rgb")
    @FFMNoPrefix
    void convert_iphone_png_to_rgb(@FFMBooleanInt boolean flag_true_if_should_convert);

    @FFMDefinition("void Java_org_lwjgl_stb_STBImage_stbi_1set_1flip_1vertically_1on_1load_1thread(STBbool flag_true_if_should_flip)")
    @FFMName("Java_org_lwjgl_stb_STBImage_stbi_1set_1flip_1vertically_1on_1load_1thread")
    @FFMNoPrefix
    void set_flip_vertically_on_load_thread(@FFMBooleanInt boolean flag_true_if_should_flip);

    @FFMDefinition("void Java_org_lwjgl_stb_STBImage_nstbi_1set_1unpremultiply_1on_1load_1thread(STBbool flag_true_if_should_unpremultiply)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1set_1unpremultiply_1on_1load_1thread")
    @FFMNoPrefix
    void set_unpremultiply_on_load_thread(@FFMBooleanInt boolean flag_true_if_should_unpremultiply);

    @FFMDefinition("void Java_org_lwjgl_stb_STBImage_nstbi_1convert_1iphone_1png_1to_1rgb_1thread(STBbool flag_true_if_should_convert)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1convert_1iphone_1png_1to_1rgb_1thread")
    @FFMNoPrefix
    void convert_iphone_png_to_rgb_thread(@FFMBooleanInt boolean flag_true_if_should_convert);

    @FFMDefinition("char* Java_org_lwjgl_stb_STBImage_nstbi_1zlib_1decode_1malloc_1guesssize(const char* buffer, int len, int initial_size, int* outlen)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1zlib_1decode_1malloc_1guesssize")
    @FFMNoPrefix
    MemorySegment zlib_decode_malloc_guesssize(@FFMNullable MemorySegment buffer, int len, int initial_size, @FFMNullable MemorySegment outlen);

    @FFMDefinition("char* Java_org_lwjgl_stb_STBImage_nstbi_1zlib_1decode_1malloc_1guesssize_1headerflag(const char* buffer, int len, int initial_size, int* outlen, int parse_header)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1zlib_1decode_1malloc_1guesssize_1headerflag")
    @FFMNoPrefix
    MemorySegment zlib_decode_malloc_guesssize_headerflag(@FFMNullable MemorySegment buffer, int len, int initial_size, @FFMNullable MemorySegment outlen, int parse_header);

    @FFMDefinition("char* Java_org_lwjgl_stb_STBImage_nstbi_1zlib_1decode_1malloc(const char* buffer, int len, int* outlen)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1zlib_1decode_1malloc")
    @FFMNoPrefix
    MemorySegment zlib_decode_malloc(@FFMNullable MemorySegment buffer, int len, @FFMNullable MemorySegment outlen);

    @FFMDefinition("int Java_org_lwjgl_stb_STBImage_nstbi_1zlib_1decode_1buffer(char* obuffer, int olen, const char* ibuffer, int ilen)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1zlib_1decode_1buffer")
    @FFMNoPrefix
    int zlib_decode_buffer(@FFMNullable MemorySegment obuffer, int olen, @FFMNullable MemorySegment ibuffer, int ilen);

    @FFMDefinition("char* Java_org_lwjgl_stb_STBImage_nstbi_1zlib_1decode_1noheader_1malloc(const char* buffer, int len, int* outlen)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1zlib_1decode_1noheader_1malloc")
    @FFMNoPrefix
    MemorySegment zlib_decode_noheader_malloc(@FFMNullable MemorySegment buffer, int len, @FFMNullable MemorySegment outlen);

    @FFMDefinition("int Java_org_lwjgl_stb_STBImage_nstbi_1zlib_1decode_1noheader_1buffer(char* obuffer, int olen, const char* ibuffer, int ilen)")
    @FFMName("Java_org_lwjgl_stb_STBImage_nstbi_1zlib_1decode_1noheader_1buffer")
    @FFMNoPrefix
    int zlib_decode_noheader_buffer(@FFMNullable MemorySegment obuffer, int olen, @FFMNullable MemorySegment ibuffer, int ilen);


    static STBImage create(SymbolLookup lookup) {
        STBLibrary.init();
        var cfg = ffmConfigBuilder(MethodHandles.lookup()).withSymbolLookup(lookup).build();
        return ffmGenerate(STBImage.class, cfg);
    }

    static STBImage load() {
        return create(STBLibrary.lookup());
    }

}
