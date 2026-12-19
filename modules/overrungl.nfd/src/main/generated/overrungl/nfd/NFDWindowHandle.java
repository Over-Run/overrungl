// This file is auto-generated. DO NOT EDIT!
package overrungl.nfd;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct NFDWindowHandle {
        size_t type;
        void* handle;
    }""")
public interface NFDWindowHandle {
    StructBinder<NFDWindowHandle> $ = ffmStruct(NFDWindowHandle.class)
        .m("type", size_t)
        .m("handle", opaque.p())
        .build();
    @FFMCLong long type();
    MemorySegment handle();
    NFDWindowHandle type(@FFMCLong long type);
    NFDWindowHandle handle(@FFMNullable MemorySegment handle);
}
