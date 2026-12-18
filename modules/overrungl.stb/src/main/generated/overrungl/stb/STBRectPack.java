// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMCharset(FFMCharset.Type.UTF8)
@FFMJNI
@FFMPrefix("stbrp_")
@NullMarked
public interface STBRectPack {
    int STBRP__MAXVAL = 0x7fffffff;
    int STBRP_HEURISTIC_Skyline_default = 0;
    int STBRP_HEURISTIC_Skyline_BL_sortHeight = 0;
    int STBRP_HEURISTIC_Skyline_BF_sortHeight = 1;

    @FFMDefinition("STBbool Java_org_lwjgl_stb_STBRectPack_nstbrp_1pack_1rects(stbrp_context* context, stbrp_rect* rects, int num_rects)")
    @FFMName("Java_org_lwjgl_stb_STBRectPack_nstbrp_1pack_1rects")
    @FFMNoPrefix
    @FFMBooleanInt boolean pack_rects(@FFMNullable MemorySegment context, @FFMNullable MemorySegment rects, int num_rects);

    @FFMDefinition("void Java_org_lwjgl_stb_STBRectPack_nstbrp_1init_1target(stbrp_context* context, int width, int height, stbrp_node* nodes, int num_nodes)")
    @FFMName("Java_org_lwjgl_stb_STBRectPack_nstbrp_1init_1target")
    @FFMNoPrefix
    void init_target(@FFMNullable MemorySegment context, int width, int height, @FFMNullable MemorySegment nodes, int num_nodes);

    @FFMDefinition("void Java_org_lwjgl_stb_STBRectPack_nstbrp_1setup_1allow_1out_1of_1mem(stbrp_context* context, int allow_out_of_mem)")
    @FFMName("Java_org_lwjgl_stb_STBRectPack_nstbrp_1setup_1allow_1out_1of_1mem")
    @FFMNoPrefix
    void setup_allow_out_of_mem(@FFMNullable MemorySegment context, int allow_out_of_mem);

    @FFMDefinition("void Java_org_lwjgl_stb_STBRectPack_nstbrp_1setup_1heuristic(stbrp_context* context, int heuristic)")
    @FFMName("Java_org_lwjgl_stb_STBRectPack_nstbrp_1setup_1heuristic")
    @FFMNoPrefix
    void setup_heuristic(@FFMNullable MemorySegment context, int heuristic);


    static STBRectPack create(SymbolLookup lookup) {
        STBLibrary.init();
        var cfg = ffmConfigBuilder(MethodHandles.lookup()).withSymbolLookup(lookup).build();
        return ffmGenerate(STBRectPack.class, cfg);
    }

    static STBRectPack load() {
        return create(STBLibrary.lookup());
    }

}
