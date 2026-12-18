// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct STBIR_RESIZE {
        void* user_data;
        void const * input_pixels;
        int input_w;
        int input_h;
        double input_s0;
        double input_t0;
        double input_s1;
        double input_t1;
        stbir_input_callback* input_cb;
        void* output_pixels;
        int output_w;
        int output_h;
        int output_subx;
        int output_suby;
        int output_subw;
        int output_subh;
        stbir_output_callback* output_cb;
        int input_stride_in_bytes;
        int output_stride_in_bytes;
        int splits;
        int fast_alpha;
        int needs_rebuild;
        int called_alloc;
        stbir_pixel_layout input_pixel_layout_public;
        stbir_pixel_layout output_pixel_layout_public;
        stbir_datatype input_data_type;
        stbir_datatype output_data_type;
        stbir_filter horizontal_filter;
        stbir_filter vertical_filter;
        stbir_edge horizontal_edge;
        stbir_edge vertical_edge;
        stbir__kernel_callback* horizontal_filter_kernel;
        stbir__support_callback* horizontal_filter_support;
        stbir__kernel_callback* vertical_filter_kernel;
        stbir__support_callback* vertical_filter_support;
        stbir__info* samplers;
    }""")
public interface STBIR_RESIZE {
    StructBinder<STBIR_RESIZE> $ = ffmStruct(STBIR_RESIZE.class)
        .m("user_data", opaque.p())
        .m("input_pixels", opaque.p())
        .m("input_w", cint)
        .m("input_h", cint)
        .m("input_s0", float64)
        .m("input_t0", float64)
        .m("input_s1", float64)
        .m("input_t1", float64)
        .m("input_cb", opaque.p().typedef("STBIRInputCallback").p())
        .m("output_pixels", opaque.p())
        .m("output_w", cint)
        .m("output_h", cint)
        .m("output_subx", cint)
        .m("output_suby", cint)
        .m("output_subw", cint)
        .m("output_subh", cint)
        .m("output_cb", opaque.p().typedef("STBIROutputCallback").p())
        .m("input_stride_in_bytes", cint)
        .m("output_stride_in_bytes", cint)
        .m("splits", cint)
        .m("fast_alpha", cint)
        .m("needs_rebuild", cint)
        .m("called_alloc", cint)
        .m("input_pixel_layout_public", cint.typedef("stbir_pixel_layout"))
        .m("output_pixel_layout_public", cint.typedef("stbir_pixel_layout"))
        .m("input_data_type", cint.typedef("stbir_datatype"))
        .m("output_data_type", cint.typedef("stbir_datatype"))
        .m("horizontal_filter", cint.typedef("stbir_filter"))
        .m("vertical_filter", cint.typedef("stbir_filter"))
        .m("horizontal_edge", cint.typedef("stbir_edge"))
        .m("vertical_edge", cint.typedef("stbir_edge"))
        .m("horizontal_filter_kernel", opaque.p().typedef("STBIRKernelCallback").p())
        .m("horizontal_filter_support", opaque.p().typedef("STBIRSupportCallback").p())
        .m("vertical_filter_kernel", opaque.p().typedef("STBIRKernelCallback").p())
        .m("vertical_filter_support", opaque.p().typedef("STBIRSupportCallback").p())
        .m("samplers", opaque.p())
        .build();
    MemorySegment user_data();
    MemorySegment input_pixels();
    int input_w();
    int input_h();
    double input_s0();
    double input_t0();
    double input_s1();
    double input_t1();
    MemorySegment input_cb();
    MemorySegment output_pixels();
    int output_w();
    int output_h();
    int output_subx();
    int output_suby();
    int output_subw();
    int output_subh();
    MemorySegment output_cb();
    int input_stride_in_bytes();
    int output_stride_in_bytes();
    int splits();
    int fast_alpha();
    int needs_rebuild();
    int called_alloc();
    int input_pixel_layout_public();
    int output_pixel_layout_public();
    int input_data_type();
    int output_data_type();
    int horizontal_filter();
    int vertical_filter();
    int horizontal_edge();
    int vertical_edge();
    MemorySegment horizontal_filter_kernel();
    MemorySegment horizontal_filter_support();
    MemorySegment vertical_filter_kernel();
    MemorySegment vertical_filter_support();
    MemorySegment samplers();
    STBIR_RESIZE user_data(@FFMNullable MemorySegment user_data);
    STBIR_RESIZE input_pixels(@FFMNullable MemorySegment input_pixels);
    STBIR_RESIZE input_w(int input_w);
    STBIR_RESIZE input_h(int input_h);
    STBIR_RESIZE input_s0(double input_s0);
    STBIR_RESIZE input_t0(double input_t0);
    STBIR_RESIZE input_s1(double input_s1);
    STBIR_RESIZE input_t1(double input_t1);
    STBIR_RESIZE input_cb(@FFMNullable MemorySegment input_cb);
    STBIR_RESIZE output_pixels(@FFMNullable MemorySegment output_pixels);
    STBIR_RESIZE output_w(int output_w);
    STBIR_RESIZE output_h(int output_h);
    STBIR_RESIZE output_subx(int output_subx);
    STBIR_RESIZE output_suby(int output_suby);
    STBIR_RESIZE output_subw(int output_subw);
    STBIR_RESIZE output_subh(int output_subh);
    STBIR_RESIZE output_cb(@FFMNullable MemorySegment output_cb);
    STBIR_RESIZE input_stride_in_bytes(int input_stride_in_bytes);
    STBIR_RESIZE output_stride_in_bytes(int output_stride_in_bytes);
    STBIR_RESIZE splits(int splits);
    STBIR_RESIZE fast_alpha(int fast_alpha);
    STBIR_RESIZE needs_rebuild(int needs_rebuild);
    STBIR_RESIZE called_alloc(int called_alloc);
    STBIR_RESIZE input_pixel_layout_public(int input_pixel_layout_public);
    STBIR_RESIZE output_pixel_layout_public(int output_pixel_layout_public);
    STBIR_RESIZE input_data_type(int input_data_type);
    STBIR_RESIZE output_data_type(int output_data_type);
    STBIR_RESIZE horizontal_filter(int horizontal_filter);
    STBIR_RESIZE vertical_filter(int vertical_filter);
    STBIR_RESIZE horizontal_edge(int horizontal_edge);
    STBIR_RESIZE vertical_edge(int vertical_edge);
    STBIR_RESIZE horizontal_filter_kernel(@FFMNullable MemorySegment horizontal_filter_kernel);
    STBIR_RESIZE horizontal_filter_support(@FFMNullable MemorySegment horizontal_filter_support);
    STBIR_RESIZE vertical_filter_kernel(@FFMNullable MemorySegment vertical_filter_kernel);
    STBIR_RESIZE vertical_filter_support(@FFMNullable MemorySegment vertical_filter_support);
    STBIR_RESIZE samplers(@FFMNullable MemorySegment samplers);
}
