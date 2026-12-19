// This file is auto-generated. DO NOT EDIT!
package overrungl.nfd;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct NFDPathSetEnum {
        void* ptr;
    }""")
public interface NFDPathSetEnum {
    StructBinder<NFDPathSetEnum> $ = ffmStruct(NFDPathSetEnum.class)
        .m("ptr", opaque.p())
        .build();
    MemorySegment ptr();
    NFDPathSetEnum ptr(@FFMNullable MemorySegment ptr);
}
