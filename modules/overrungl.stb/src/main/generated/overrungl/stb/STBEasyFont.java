// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMCharset(FFMCharset.Type.UTF8)
@FFMJNI
@FFMPrefix("stb_easy_font_")
@NullMarked
public interface STBEasyFont {

    @FFMDefinition("void Java_org_lwjgl_stb_STBEasyFont_stb_1easy_1font_1spacing(float spacing)")
    @FFMName("Java_org_lwjgl_stb_STBEasyFont_stb_1easy_1font_1spacing")
    @FFMNoPrefix
    void spacing(float spacing);

    @FFMDefinition("int Java_org_lwjgl_stb_STBEasyFont_nstb_1easy_1font_1print(float x, float y, char* text, unsigned char color[4], void* vertex_buffer, int vbuf_size)")
    @FFMName("Java_org_lwjgl_stb_STBEasyFont_nstb_1easy_1font_1print")
    @FFMNoPrefix
    int print(float x, float y, @FFMNullable MemorySegment text, @FFMNullable MemorySegment color, @FFMNullable MemorySegment vertex_buffer, int vbuf_size);

    @FFMDefinition("int Java_org_lwjgl_stb_STBEasyFont_nstb_1easy_1font_1width(char* text)")
    @FFMName("Java_org_lwjgl_stb_STBEasyFont_nstb_1easy_1font_1width")
    @FFMNoPrefix
    int width(@FFMNullable MemorySegment text);

    @FFMDefinition("int Java_org_lwjgl_stb_STBEasyFont_nstb_1easy_1font_1height(char* text)")
    @FFMName("Java_org_lwjgl_stb_STBEasyFont_nstb_1easy_1font_1height")
    @FFMNoPrefix
    int height(@FFMNullable MemorySegment text);


    static STBEasyFont create(SymbolLookup lookup) {
        STBLibrary.init();
        var cfg = ffmConfigBuilder(MethodHandles.lookup()).withSymbolLookup(lookup).build();
        return ffmGenerate(STBEasyFont.class, cfg);
    }

    static STBEasyFont load() {
        return create(STBLibrary.lookup());
    }

}
