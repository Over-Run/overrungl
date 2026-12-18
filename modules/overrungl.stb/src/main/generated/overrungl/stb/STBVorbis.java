// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMCharset(FFMCharset.Type.UTF8)
@FFMJNI
@FFMPrefix("stb_vorbis_")
@NullMarked
public interface STBVorbis {
    int VORBIS__no_error = 0;
    int VORBIS_need_more_data = 1;
    int VORBIS_invalid_api_mixing = 2;
    int VORBIS_outofmem = 3;
    int VORBIS_feature_not_supported = 4;
    int VORBIS_too_many_channels = 5;
    int VORBIS_file_open_failure = 6;
    int VORBIS_seek_without_length = 7;
    int VORBIS_unexpected_eof = 10;
    int VORBIS_seek_invalid = 11;
    int VORBIS_invalid_setup = 20;
    int VORBIS_invalid_stream = 21;
    int VORBIS_missing_capture_pattern = 30;
    int VORBIS_invalid_stream_structure_version = 31;
    int VORBIS_continued_packet_flag_invalid = 32;
    int VORBIS_incorrect_stream_serial_number = 33;
    int VORBIS_invalid_first_page = 34;
    int VORBIS_bad_packet_type = 35;
    int VORBIS_cant_find_last_page = 36;
    int VORBIS_seek_failed = 37;
    int VORBIS_ogg_skeleton_not_supported = 38;

    @FFMDefinition("stb_vorbis_info Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1info(stb_vorbis* f)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1info")
    @FFMNoPrefix
    @FFMByValue STBVorbisInfo get_info(@Nullable SegmentAllocator allocator, @FFMNullable MemorySegment f);

    @FFMDefinition("stb_vorbis_comment Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1comment(stb_vorbis* f)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1comment")
    @FFMNoPrefix
    @FFMByValue STBVorbisComment get_comment(@Nullable SegmentAllocator allocator, @FFMNullable MemorySegment f);

    @FFMDefinition("int Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1error(stb_vorbis* f)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1error")
    @FFMNoPrefix
    int get_error(@FFMNullable MemorySegment f);

    @FFMDefinition("void Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1close(stb_vorbis* f)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1close")
    @FFMNoPrefix
    void close(@FFMNullable MemorySegment f);

    @FFMDefinition("int Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1sample_1offset(stb_vorbis* f)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1sample_1offset")
    @FFMNoPrefix
    int get_sample_offset(@FFMNullable MemorySegment f);

    @FFMDefinition("unsigned int Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1file_1offset(stb_vorbis* f)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1file_1offset")
    @FFMNoPrefix
    int get_file_offset(@FFMNullable MemorySegment f);

    @FFMDefinition("stb_vorbis* Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1open_1pushdata__JIJJJ(const unsigned char* datablock, int datablock_length_in_bytes, int* datablock_memory_consumed_in_bytes, int* error, const stb_vorbis_alloc* alloc_buffer)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1open_1pushdata__JIJJJ")
    @FFMNoPrefix
    MemorySegment open_pushdata(@FFMNullable MemorySegment datablock, int datablock_length_in_bytes, @FFMNullable MemorySegment datablock_memory_consumed_in_bytes, @FFMNullable MemorySegment error, @Nullable STBVorbisAlloc alloc_buffer);

    @FFMDefinition("int Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1decode_1frame_1pushdata__JJIJJJ(stb_vorbis* f, const unsigned char* datablock, int datablock_length_in_bytes, int* channels, float*** output, int* samples)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1decode_1frame_1pushdata__JJIJJJ")
    @FFMNoPrefix
    int decode_frame_pushdata(@FFMNullable MemorySegment f, @FFMNullable MemorySegment datablock, int datablock_length_in_bytes, @FFMNullable MemorySegment channels, @FFMNullable MemorySegment output, @FFMNullable MemorySegment samples);

    @FFMDefinition("void Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1flush_1pushdata(stb_vorbis* f)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1flush_1pushdata")
    @FFMNoPrefix
    void flush_pushdata(@FFMNullable MemorySegment f);

    @FFMDefinition("int Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1decode_1filename__JJJJ(const char* filename, int* channels, int* sample_rate, short** output)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1decode_1filename__JJJJ")
    @FFMNoPrefix
    int decode_filename(@FFMNullable MemorySegment filename, @FFMNullable MemorySegment channels, @FFMNullable MemorySegment sample_rate, @FFMNullable MemorySegment output);

    @FFMDefinition("int Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1decode_1memory__JIJJJ(const unsigned char* mem, int len, int* channels, int* sample_rate, short** output)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1decode_1memory__JIJJJ")
    @FFMNoPrefix
    int decode_memory(@FFMNullable MemorySegment mem, int len, @FFMNullable MemorySegment channels, @FFMNullable MemorySegment sample_rate, @FFMNullable MemorySegment output);

    @FFMDefinition("stb_vorbis* Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1open_1memory__JIJJ(const unsigned char* data, int len, int* error, const stb_vorbis_alloc* alloc_buffer)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1open_1memory__JIJJ")
    @FFMNoPrefix
    MemorySegment open_memory(@FFMNullable MemorySegment data, int len, @FFMNullable MemorySegment error, @Nullable STBVorbisAlloc alloc_buffer);

    @FFMDefinition("stb_vorbis* Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1open_1filename__JJJ(const char* filename, int* error, const stb_vorbis_alloc* alloc_buffer)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1open_1filename__JJJ")
    @FFMNoPrefix
    MemorySegment open_filename(@FFMNullable MemorySegment filename, @FFMNullable MemorySegment error, @Nullable STBVorbisAlloc alloc_buffer);

    @FFMDefinition("int Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1seek_1frame(stb_vorbis* f, unsigned int sample_number)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1seek_1frame")
    @FFMNoPrefix
    int seek_frame(@FFMNullable MemorySegment f, int sample_number);

    @FFMDefinition("int Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1seek(stb_vorbis* f, unsigned int sample_number)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1seek")
    @FFMNoPrefix
    int seek(@FFMNullable MemorySegment f, int sample_number);

    @FFMDefinition("int Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1seek_1start(stb_vorbis* f)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1seek_1start")
    @FFMNoPrefix
    int seek_start(@FFMNullable MemorySegment f);

    @FFMDefinition("unsigned int Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1stream_1length_1in_1samples(stb_vorbis* f)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1stream_1length_1in_1samples")
    @FFMNoPrefix
    int stream_length_in_samples(@FFMNullable MemorySegment f);

    @FFMDefinition("float Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1stream_1length_1in_1seconds(stb_vorbis* f)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1stream_1length_1in_1seconds")
    @FFMNoPrefix
    float stream_length_in_seconds(@FFMNullable MemorySegment f);

    @FFMDefinition("int Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1frame_1float__JJJ(stb_vorbis* f, int* channels, float*** output)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1frame_1float__JJJ")
    @FFMNoPrefix
    int get_frame_float(@FFMNullable MemorySegment f, @FFMNullable MemorySegment channels, @FFMNullable MemorySegment output);

    @FFMDefinition("int Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1frame_1short_1interleaved__JIJI(stb_vorbis* f, int num_c, short* buffer, int num_shorts)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1frame_1short_1interleaved__JIJI")
    @FFMNoPrefix
    int get_frame_short_interleaved(@FFMNullable MemorySegment f, int num_c, @FFMNullable MemorySegment buffer, int num_shorts);

    @FFMDefinition("int Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1frame_1short(stb_vorbis* f, int num_c, short** buffer, int num_samples)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1frame_1short")
    @FFMNoPrefix
    int get_frame_short(@FFMNullable MemorySegment f, int num_c, @FFMNullable MemorySegment buffer, int num_samples);

    @FFMDefinition("int Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1samples_1float_1interleaved__JIJI(stb_vorbis* f, int channels, float* buffer, int num_floats)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1samples_1float_1interleaved__JIJI")
    @FFMNoPrefix
    int get_samples_float_interleaved(@FFMNullable MemorySegment f, int channels, @FFMNullable MemorySegment buffer, int num_floats);

    @FFMDefinition("int Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1samples_1float(stb_vorbis* f, int channels, float** buffer, int num_samples)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1samples_1float")
    @FFMNoPrefix
    int get_samples_float(@FFMNullable MemorySegment f, int channels, @FFMNullable MemorySegment buffer, int num_samples);

    @FFMDefinition("int Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1samples_1short_1interleaved__JIJI(stb_vorbis* f, int channels, short* buffer, int num_shorts)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1samples_1short_1interleaved__JIJI")
    @FFMNoPrefix
    int get_samples_short_interleaved(@FFMNullable MemorySegment f, int channels, @FFMNullable MemorySegment buffer, int num_shorts);

    @FFMDefinition("int Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1samples_1short(stb_vorbis* f, int channels, short** buffer, int num_samples)")
    @FFMName("Java_org_lwjgl_stb_STBVorbis_nstb_1vorbis_1get_1samples_1short")
    @FFMNoPrefix
    int get_samples_short(@FFMNullable MemorySegment f, int channels, @FFMNullable MemorySegment buffer, int num_samples);


    static STBVorbis create(SymbolLookup lookup) {
        STBLibrary.init();
        var cfg = ffmConfigBuilder(MethodHandles.lookup()).withSymbolLookup(lookup).build();
        return ffmGenerate(STBVorbis.class, cfg);
    }

    static STBVorbis load() {
        return create(STBLibrary.lookup());
    }

}
