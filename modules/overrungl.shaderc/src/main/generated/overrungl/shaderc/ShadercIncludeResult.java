// This file is auto-generated. DO NOT EDIT!
package overrungl.shaderc;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct ShadercIncludeResult {
        const char* source_name;
        size_t source_name_length;
        const char* content;
        size_t content_length;
        void* user_data;
    }""")
public interface ShadercIncludeResult {
    StructBinder<ShadercIncludeResult> $ = ffmStruct(ShadercIncludeResult.class)
        .m("source_name", cchar.p())
        .m("source_name_length", size_t)
        .m("content", cchar.p())
        .m("content_length", size_t)
        .m("user_data", opaque.p())
        .build();
    MemorySegment source_name();
    @FFMCLong long source_name_length();
    MemorySegment content();
    @FFMCLong long content_length();
    MemorySegment user_data();
    ShadercIncludeResult source_name(@FFMNullable MemorySegment source_name);
    ShadercIncludeResult source_name_length(@FFMCLong long source_name_length);
    ShadercIncludeResult content(@FFMNullable MemorySegment content);
    ShadercIncludeResult content_length(@FFMCLong long content_length);
    ShadercIncludeResult user_data(@FFMNullable MemorySegment user_data);
}
