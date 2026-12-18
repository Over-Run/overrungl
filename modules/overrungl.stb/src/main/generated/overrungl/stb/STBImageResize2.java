// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMCharset(FFMCharset.Type.UTF8)
@FFMJNI
@FFMPrefix("stbir_")
@NullMarked
public interface STBImageResize2 {
    int STBIR_1CHANNEL = 1;
    int STBIR_2CHANNEL = 2;
    int STBIR_RGB = 3;
    int STBIR_BGR = 0;
    int STBIR_4CHANNEL = 5;
    int STBIR_RGBA = 4;
    int STBIR_BGRA = 6;
    int STBIR_ARGB = 7;
    int STBIR_ABGR = 8;
    int STBIR_RA = 9;
    int STBIR_AR = 10;
    int STBIR_RGBA_PM = 11;
    int STBIR_BGRA_PM = 12;
    int STBIR_ARGB_PM = 13;
    int STBIR_ABGR_PM = 14;
    int STBIR_RA_PM = 15;
    int STBIR_AR_PM = 16;
    int STBIR_RGBA_NO_AW = 11;
    int STBIR_BGRA_NO_AW = 12;
    int STBIR_ARGB_NO_AW = 13;
    int STBIR_ABGR_NO_AW = 14;
    int STBIR_RA_NO_AW = 15;
    int STBIR_AR_NO_AW = 16;
    int STBIR_EDGE_CLAMP = 0;
    int STBIR_EDGE_REFLECT = 1;
    int STBIR_EDGE_WRAP = 2;
    int STBIR_EDGE_ZERO = 3;
    int STBIR_FILTER_DEFAULT = 0;
    int STBIR_FILTER_BOX = 1;
    int STBIR_FILTER_TRIANGLE = 2;
    int STBIR_FILTER_CUBICBSPLINE = 3;
    int STBIR_FILTER_CATMULLROM = 4;
    int STBIR_FILTER_MITCHELL = 5;
    int STBIR_FILTER_POINT_SAMPLE = 6;
    int STBIR_FILTER_OTHER = 7;
    int STBIR_TYPE_UINT8 = 0;
    int STBIR_TYPE_UINT8_SRGB = 1;
    int STBIR_TYPE_UINT8_SRGB_ALPHA = 2;
    int STBIR_TYPE_UINT16 = 3;
    int STBIR_TYPE_FLOAT = 4;
    int STBIR_TYPE_HALF_FLOAT = 5;

    @FFMDefinition("unsigned char* Java_org_lwjgl_stb_STBImageResize_nstbir_1resize_1uint8_1srgb(const unsigned char* input_pixels, int input_w, int input_h, int input_stride_in_bytes, unsigned char* output_pixels, int output_w, int output_h, int output_stride_in_bytes, stbir_pixel_layout pixel_type)")
    @FFMName("Java_org_lwjgl_stb_STBImageResize_nstbir_1resize_1uint8_1srgb")
    @FFMNoPrefix
    MemorySegment resize_uint8_srgb(@FFMNullable MemorySegment input_pixels, int input_w, int input_h, int input_stride_in_bytes, @FFMNullable MemorySegment output_pixels, int output_w, int output_h, int output_stride_in_bytes, int pixel_type);

    @FFMDefinition("unsigned char* Java_org_lwjgl_stb_STBImageResize_nstbir_1resize_1uint8_1linear(const unsigned char* input_pixels, int input_w, int input_h, int input_stride_in_bytes, unsigned char* output_pixels, int output_w, int output_h, int output_stride_in_bytes, stbir_pixel_layout pixel_type)")
    @FFMName("Java_org_lwjgl_stb_STBImageResize_nstbir_1resize_1uint8_1linear")
    @FFMNoPrefix
    MemorySegment resize_uint8_linear(@FFMNullable MemorySegment input_pixels, int input_w, int input_h, int input_stride_in_bytes, @FFMNullable MemorySegment output_pixels, int output_w, int output_h, int output_stride_in_bytes, int pixel_type);

    @FFMDefinition("float* Java_org_lwjgl_stb_STBImageResize_nstbir_1resize_1float_1linear(const float* input_pixels, int input_w, int input_h, int input_stride_in_bytes, float* output_pixels, int output_w, int output_h, int output_stride_in_bytes, stbir_pixel_layout pixel_type)")
    @FFMName("Java_org_lwjgl_stb_STBImageResize_nstbir_1resize_1float_1linear")
    @FFMNoPrefix
    MemorySegment resize_float_linear(@FFMNullable MemorySegment input_pixels, int input_w, int input_h, int input_stride_in_bytes, @FFMNullable MemorySegment output_pixels, int output_w, int output_h, int output_stride_in_bytes, int pixel_type);

    @FFMDefinition("void* Java_org_lwjgl_stb_STBImageResize_nstbir_1resize(const void* input_pixels, int input_w, int input_h, int input_stride_in_bytes, void* output_pixels, int output_w, int output_h, int output_stride_in_bytes, stbir_pixel_layout pixel_layout, stbir_datatype data_type, stbir_edge edge, stbir_filter filter)")
    @FFMName("Java_org_lwjgl_stb_STBImageResize_nstbir_1resize")
    @FFMNoPrefix
    MemorySegment resize(@FFMNullable MemorySegment input_pixels, int input_w, int input_h, int input_stride_in_bytes, @FFMNullable MemorySegment output_pixels, int output_w, int output_h, int output_stride_in_bytes, int pixel_layout, int data_type, int edge, int filter);

    @FFMDefinition("void Java_org_lwjgl_stb_STBImageResize_nstbir_1resize_1init(STBIR_RESIZE* resize, const void* input_pixels, int input_w, int input_h, int input_stride_in_bytes, void* output_pixels, int output_w, int output_h, int output_stride_in_bytes, stbir_pixel_layout pixel_layout, stbir_datatype data_type)")
    @FFMName("Java_org_lwjgl_stb_STBImageResize_nstbir_1resize_1init")
    @FFMNoPrefix
    void resize_init(@Nullable STBIR_RESIZE resize, @FFMNullable MemorySegment input_pixels, int input_w, int input_h, int input_stride_in_bytes, @FFMNullable MemorySegment output_pixels, int output_w, int output_h, int output_stride_in_bytes, int pixel_layout, int data_type);

    @FFMDefinition("void Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1datatypes(STBIR_RESIZE* resize, stbir_datatype input_type, stbir_datatype output_type)")
    @FFMName("Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1datatypes")
    @FFMNoPrefix
    void set_datatypes(@Nullable STBIR_RESIZE resize, int input_type, int output_type);

    @FFMDefinition("void Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1pixel_1callbacks(STBIR_RESIZE* resize, stbir_input_callback* input_cb, stbir_output_callback* output_cb)")
    @FFMName("Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1pixel_1callbacks")
    @FFMNoPrefix
    void set_pixel_callbacks(@Nullable STBIR_RESIZE resize, @FFMNullable MemorySegment input_cb, @FFMNullable MemorySegment output_cb);

    @FFMDefinition("void Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1user_1data(STBIR_RESIZE* resize, void* user_data)")
    @FFMName("Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1user_1data")
    @FFMNoPrefix
    void set_user_data(@Nullable STBIR_RESIZE resize, @FFMNullable MemorySegment user_data);

    @FFMDefinition("void Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1buffer_1ptrs(STBIR_RESIZE* resize, const void* input_pixels, int input_stride_in_bytes, void* output_pixels, int output_stride_in_bytes)")
    @FFMName("Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1buffer_1ptrs")
    @FFMNoPrefix
    void set_buffer_ptrs(@Nullable STBIR_RESIZE resize, @FFMNullable MemorySegment input_pixels, int input_stride_in_bytes, @FFMNullable MemorySegment output_pixels, int output_stride_in_bytes);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1pixel_1layouts(STBIR_RESIZE* resize, stbir_pixel_layout input_pixel_layout, stbir_pixel_layout output_pixel_layout)")
    @FFMName("Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1pixel_1layouts")
    @FFMNoPrefix
    @FFMBooleanInt boolean set_pixel_layouts(@Nullable STBIR_RESIZE resize, int input_pixel_layout, int output_pixel_layout);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1edgemodes(STBIR_RESIZE* resize, stbir_edge horizontal_edge, stbir_edge vertical_edge)")
    @FFMName("Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1edgemodes")
    @FFMNoPrefix
    @FFMBooleanInt boolean set_edgemodes(@Nullable STBIR_RESIZE resize, int horizontal_edge, int vertical_edge);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1filters(STBIR_RESIZE* resize, stbir_filter horizontal_filter, stbir_filter vertical_filter)")
    @FFMName("Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1filters")
    @FFMNoPrefix
    @FFMBooleanInt boolean set_filters(@Nullable STBIR_RESIZE resize, int horizontal_filter, int vertical_filter);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1filter_1callbacks(STBIR_RESIZE* resize, stbir__kernel_callback* horizontal_filter, stbir__support_callback* horizontal_support, stbir__kernel_callback* vertical_filter, stbir__support_callback* vertical_support)")
    @FFMName("Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1filter_1callbacks")
    @FFMNoPrefix
    @FFMBooleanInt boolean set_filter_callbacks(@Nullable STBIR_RESIZE resize, @FFMNullable MemorySegment horizontal_filter, @FFMNullable MemorySegment horizontal_support, @FFMNullable MemorySegment vertical_filter, @FFMNullable MemorySegment vertical_support);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1pixel_1subrect(STBIR_RESIZE* resize, int subx, int suby, int subw, int subh)")
    @FFMName("Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1pixel_1subrect")
    @FFMNoPrefix
    @FFMBooleanInt boolean set_pixel_subrect(@Nullable STBIR_RESIZE resize, int subx, int suby, int subw, int subh);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1input_1subrect(STBIR_RESIZE* resize, double s0, double t0, double s1, double t1)")
    @FFMName("Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1input_1subrect")
    @FFMNoPrefix
    @FFMBooleanInt boolean set_input_subrect(@Nullable STBIR_RESIZE resize, double s0, double t0, double s1, double t1);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1output_1pixel_1subrect(STBIR_RESIZE* resize, int subx, int suby, int subw, int subh)")
    @FFMName("Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1output_1pixel_1subrect")
    @FFMNoPrefix
    @FFMBooleanInt boolean set_output_pixel_subrect(@Nullable STBIR_RESIZE resize, int subx, int suby, int subw, int subh);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1non_1pm_1alpha_1speed_1over_1quality(STBIR_RESIZE* resize, int non_pma_alpha_speed_over_quality)")
    @FFMName("Java_org_lwjgl_stb_STBImageResize_nstbir_1set_1non_1pm_1alpha_1speed_1over_1quality")
    @FFMNoPrefix
    @FFMBooleanInt boolean set_non_pm_alpha_speed_over_quality(@Nullable STBIR_RESIZE resize, int non_pma_alpha_speed_over_quality);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBImageResize_nstbir_1build_1samplers(STBIR_RESIZE* resize)")
    @FFMName("Java_org_lwjgl_stb_STBImageResize_nstbir_1build_1samplers")
    @FFMNoPrefix
    @FFMBooleanInt boolean build_samplers(@Nullable STBIR_RESIZE resize);

    @FFMDefinition("void Java_org_lwjgl_stb_STBImageResize_nstbir_1free_1samplers(STBIR_RESIZE* resize)")
    @FFMName("Java_org_lwjgl_stb_STBImageResize_nstbir_1free_1samplers")
    @FFMNoPrefix
    void free_samplers(@Nullable STBIR_RESIZE resize);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBImageResize_nstbir_1resize_1extended(STBIR_RESIZE* resize)")
    @FFMName("Java_org_lwjgl_stb_STBImageResize_nstbir_1resize_1extended")
    @FFMNoPrefix
    @FFMBooleanInt boolean resize_extended(@Nullable STBIR_RESIZE resize);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBImageResize_nstbir_1build_1samplers_1with_1splits(STBIR_RESIZE* resize, int try_splits)")
    @FFMName("Java_org_lwjgl_stb_STBImageResize_nstbir_1build_1samplers_1with_1splits")
    @FFMNoPrefix
    @FFMBooleanInt boolean build_samplers_with_splits(@Nullable STBIR_RESIZE resize, int try_splits);

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBImageResize_nstbir_1resize_1extended_1split(STBIR_RESIZE* resize, int split_start, int split_count)")
    @FFMName("Java_org_lwjgl_stb_STBImageResize_nstbir_1resize_1extended_1split")
    @FFMNoPrefix
    @FFMBooleanInt boolean resize_extended_split(@Nullable STBIR_RESIZE resize, int split_start, int split_count);


    static STBImageResize2 create(SymbolLookup lookup) {
        STBLibrary.init();
        var cfg = ffmConfigBuilder(MethodHandles.lookup()).withSymbolLookup(lookup).build();
        return ffmGenerate(STBImageResize2.class, cfg);
    }

    static STBImageResize2 load() {
        return create(STBLibrary.lookup());
    }

}
