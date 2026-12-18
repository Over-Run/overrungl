// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct STBRPNode {
        stbrp_coord x;
        stbrp_coord y;
        stbrp_node* next;
    }""")
public interface STBRPNode {
    StructBinder<STBRPNode> $ = ffmStruct(STBRPNode.class)
        .m("x", cint)
        .m("y", cint)
        .m("next", opaque.p())
        .build();
    int x();
    int y();
    MemorySegment next();
    STBRPNode x(int x);
    STBRPNode y(int y);
    STBRPNode next(@FFMNullable MemorySegment next);
}
