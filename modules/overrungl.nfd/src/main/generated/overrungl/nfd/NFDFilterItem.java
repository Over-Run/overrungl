// This file is auto-generated. DO NOT EDIT!
package overrungl.nfd;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct NFDFilterItem {
        const nfdnchar_t* name;
        const nfdnchar_t* spec;
    }""")
public interface NFDFilterItem {
    StructBinder<NFDFilterItem> $ = ffmStruct(NFDFilterItem.class)
        .m("name", cchar.p())
        .m("spec", cchar.p())
        .build();
    MemorySegment name();
    MemorySegment spec();
    NFDFilterItem name(@FFMNullable MemorySegment name);
    NFDFilterItem spec(@FFMNullable MemorySegment spec);
}
