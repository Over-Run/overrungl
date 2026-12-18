// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct STBVorbisInfo {
        unsigned int sample_rate;
        int channels;
        unsigned int setup_memory_required;
        unsigned int setup_temp_memory_required;
        unsigned int temp_memory_required;
        int max_frame_size;
    }""")
public interface STBVorbisInfo {
    StructBinder<STBVorbisInfo> $ = ffmStruct(STBVorbisInfo.class)
        .m("sample_rate", unsigned_int)
        .m("channels", cint)
        .m("setup_memory_required", unsigned_int)
        .m("setup_temp_memory_required", unsigned_int)
        .m("temp_memory_required", unsigned_int)
        .m("max_frame_size", cint)
        .build();
    int sample_rate();
    int channels();
    int setup_memory_required();
    int setup_temp_memory_required();
    int temp_memory_required();
    int max_frame_size();
    STBVorbisInfo sample_rate(int sample_rate);
    STBVorbisInfo channels(int channels);
    STBVorbisInfo setup_memory_required(int setup_memory_required);
    STBVorbisInfo setup_temp_memory_required(int setup_temp_memory_required);
    STBVorbisInfo temp_memory_required(int temp_memory_required);
    STBVorbisInfo max_frame_size(int max_frame_size);
}
