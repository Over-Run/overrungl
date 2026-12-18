// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct STBRPContext {
        int width;
        int height;
        int align;
        int init_mode;
        int heuristic;
        int num_nodes;
        stbrp_node* active_head;
        stbrp_node* free_head;
        stbrp_node extra[2];
    }""")
public interface STBRPContext {
    StructBinder<STBRPContext> $ = ffmStruct(STBRPContext.class)
        .m("width", cint)
        .m("height", cint)
        .m("align", cint)
        .m("init_mode", cint)
        .m("heuristic", cint)
        .m("num_nodes", cint)
        .m("active_head", STBRPNode.$.p())
        .m("free_head", STBRPNode.$.p())
        .m("extra", STBRPNode.$.array(2))
        .build();
    int width();
    int height();
    int align();
    int init_mode();
    int heuristic();
    int num_nodes();
    @Nullable STBRPNode active_head();
    @Nullable STBRPNode free_head();
    MemorySegment extra();
    STBRPContext width(int width);
    STBRPContext height(int height);
    STBRPContext align(int align);
    STBRPContext init_mode(int init_mode);
    STBRPContext heuristic(int heuristic);
    STBRPContext num_nodes(int num_nodes);
    STBRPContext active_head(@Nullable STBRPNode active_head);
    STBRPContext free_head(@Nullable STBRPNode free_head);
    STBRPContext extra(@FFMNullable MemorySegment extra);
}
