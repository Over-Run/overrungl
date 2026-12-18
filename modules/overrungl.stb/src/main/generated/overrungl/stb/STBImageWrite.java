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
public interface STBImageWrite {

    @FFMDefinition("int Java_org_lwjgl_stb_STBImageWrite_nstbi_1write_1png(char const * filename, int w, int h, int comp, const void* data, int stride_in_bytes)")
    @FFMName("Java_org_lwjgl_stb_STBImageWrite_nstbi_1write_1png")
    @FFMNoPrefix
    int write_png(@FFMNullable MemorySegment filename, int w, int h, int comp, @FFMNullable MemorySegment data, int stride_in_bytes);

    @FFMDefinition("int Java_org_lwjgl_stb_STBImageWrite_nstbi_1write_1bmp(char const * filename, int w, int h, int comp, const void* data)")
    @FFMName("Java_org_lwjgl_stb_STBImageWrite_nstbi_1write_1bmp")
    @FFMNoPrefix
    int write_bmp(@FFMNullable MemorySegment filename, int w, int h, int comp, @FFMNullable MemorySegment data);

    @FFMDefinition("int Java_org_lwjgl_stb_STBImageWrite_nstbi_1write_1tga(char const * filename, int w, int h, int comp, const void* data)")
    @FFMName("Java_org_lwjgl_stb_STBImageWrite_nstbi_1write_1tga")
    @FFMNoPrefix
    int write_tga(@FFMNullable MemorySegment filename, int w, int h, int comp, @FFMNullable MemorySegment data);

    @FFMDefinition("int Java_org_lwjgl_stb_STBImageWrite_nstbi_1write_1hdr__JIIIJ(char const * filename, int w, int h, int comp, const float* data)")
    @FFMName("Java_org_lwjgl_stb_STBImageWrite_nstbi_1write_1hdr__JIIIJ")
    @FFMNoPrefix
    int write_hdr(@FFMNullable MemorySegment filename, int w, int h, int comp, @FFMNullable MemorySegment data);

    @FFMDefinition("int Java_org_lwjgl_stb_STBImageWrite_nstbi_1write_1jpg(char const * filename, int x, int y, int comp, const void* data, int quality)")
    @FFMName("Java_org_lwjgl_stb_STBImageWrite_nstbi_1write_1jpg")
    @FFMNoPrefix
    int write_jpg(@FFMNullable MemorySegment filename, int x, int y, int comp, @FFMNullable MemorySegment data, int quality);

    @FFMDefinition("int Java_org_lwjgl_stb_STBImageWrite_nstbi_1write_1png_1to_1func(stbi_write_func* func, void* context, int w, int h, int comp, const void* data, int stride_in_bytes)")
    @FFMName("Java_org_lwjgl_stb_STBImageWrite_nstbi_1write_1png_1to_1func")
    @FFMNoPrefix
    int write_png_to_func(@FFMNullable MemorySegment func, @FFMNullable MemorySegment context, int w, int h, int comp, @FFMNullable MemorySegment data, int stride_in_bytes);

    @FFMDefinition("int Java_org_lwjgl_stb_STBImageWrite_nstbi_1write_1bmp_1to_1func(stbi_write_func* func, void* context, int w, int h, int comp, const void* data)")
    @FFMName("Java_org_lwjgl_stb_STBImageWrite_nstbi_1write_1bmp_1to_1func")
    @FFMNoPrefix
    int write_bmp_to_func(@FFMNullable MemorySegment func, @FFMNullable MemorySegment context, int w, int h, int comp, @FFMNullable MemorySegment data);

    @FFMDefinition("int Java_org_lwjgl_stb_STBImageWrite_nstbi_1write_1tga_1to_1func(stbi_write_func* func, void* context, int w, int h, int comp, const void* data)")
    @FFMName("Java_org_lwjgl_stb_STBImageWrite_nstbi_1write_1tga_1to_1func")
    @FFMNoPrefix
    int write_tga_to_func(@FFMNullable MemorySegment func, @FFMNullable MemorySegment context, int w, int h, int comp, @FFMNullable MemorySegment data);

    @FFMDefinition("int Java_org_lwjgl_stb_STBImageWrite_nstbi_1write_1hdr_1to_1func__JJIIIJ(stbi_write_func* func, void* context, int w, int h, int comp, const float* data)")
    @FFMName("Java_org_lwjgl_stb_STBImageWrite_nstbi_1write_1hdr_1to_1func__JJIIIJ")
    @FFMNoPrefix
    int write_hdr_to_func(@FFMNullable MemorySegment func, @FFMNullable MemorySegment context, int w, int h, int comp, @FFMNullable MemorySegment data);

    @FFMDefinition("int Java_org_lwjgl_stb_STBImageWrite_nstbi_1write_1jpg_1to_1func(stbi_write_func* func, void* context, int x, int y, int comp, const void* data, int quality)")
    @FFMName("Java_org_lwjgl_stb_STBImageWrite_nstbi_1write_1jpg_1to_1func")
    @FFMNoPrefix
    int write_jpg_to_func(@FFMNullable MemorySegment func, @FFMNullable MemorySegment context, int x, int y, int comp, @FFMNullable MemorySegment data, int quality);

    @FFMDefinition("void Java_org_lwjgl_stb_STBImageWrite_nstbi_1flip_1vertically_1on_1write(int flip_boolean)")
    @FFMName("Java_org_lwjgl_stb_STBImageWrite_nstbi_1flip_1vertically_1on_1write")
    @FFMNoPrefix
    void flip_vertically_on_write(int flip_boolean);


    static STBImageWrite create(SymbolLookup lookup) {
        STBLibrary.init();
        var cfg = ffmConfigBuilder(MethodHandles.lookup()).withSymbolLookup(lookup).build();
        return ffmGenerate(STBImageWrite.class, cfg);
    }

    static STBImageWrite load() {
        return create(STBLibrary.lookup());
    }

    public static MemorySegment stbi_write_tga_with_rle() {
        return MemorySegment.ofBuffer(org.lwjgl.stb.STBImageWrite.stbi_write_tga_with_rle);
    }
    
    public static MemorySegment stbi_write_png_compression_level() {
        return MemorySegment.ofBuffer(org.lwjgl.stb.STBImageWrite.stbi_write_png_compression_level);
    }
    
    public static MemorySegment stbi_write_force_png_filter() {
        return MemorySegment.ofBuffer(org.lwjgl.stb.STBImageWrite.stbi_write_force_png_filter);
    }
}
