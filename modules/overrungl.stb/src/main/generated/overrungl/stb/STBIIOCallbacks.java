// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct STBIIOCallbacks {
        stbi_io_callbacks$read read;
        stbi_io_callbacks$skip skip;
        stbi_io_callbacks$eof eof;
    }""")
public interface STBIIOCallbacks {
    StructBinder<STBIIOCallbacks> $ = ffmStruct(STBIIOCallbacks.class)
        .m("read", opaque.p().typedef("STBIIORead"))
        .m("skip", opaque.p().typedef("STBIIOSkip"))
        .m("eof", opaque.p().typedef("STBIIOEof"))
        .build();
    MemorySegment read();
    MemorySegment skip();
    MemorySegment eof();
    STBIIOCallbacks read(@FFMNullable MemorySegment read);
    STBIIOCallbacks skip(@FFMNullable MemorySegment skip);
    STBIIOCallbacks eof(@FFMNullable MemorySegment eof);
}
