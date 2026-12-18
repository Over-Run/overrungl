// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct STBVorbisComment {
        char* vendor;
        int comment_list_length;
        char** comment_list;
    }""")
public interface STBVorbisComment {
    StructBinder<STBVorbisComment> $ = ffmStruct(STBVorbisComment.class)
        .m("vendor", cchar.p())
        .m("comment_list_length", cint)
        .m("comment_list", cchar.p().p())
        .build();
    MemorySegment vendor();
    int comment_list_length();
    MemorySegment comment_list();
    STBVorbisComment vendor(@FFMNullable MemorySegment vendor);
    STBVorbisComment comment_list_length(int comment_list_length);
    STBVorbisComment comment_list(@FFMNullable MemorySegment comment_list);
}
