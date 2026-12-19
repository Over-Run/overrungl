// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct GLDrawElementsIndirectCommand {
        unsigned int count;
        unsigned int instanceCount;
        unsigned int firstIndex;
        int baseVertex;
        unsigned int baseInstance;
    }""")
public interface GLDrawElementsIndirectCommand {
    StructBinder<GLDrawElementsIndirectCommand> $ = ffmStruct(GLDrawElementsIndirectCommand.class)
        .m("count", unsigned_int)
        .m("instanceCount", unsigned_int)
        .m("firstIndex", unsigned_int)
        .m("baseVertex", cint)
        .m("baseInstance", unsigned_int)
        .build();
    int count();
    int instanceCount();
    int firstIndex();
    int baseVertex();
    int baseInstance();
    GLDrawElementsIndirectCommand count(int count);
    GLDrawElementsIndirectCommand instanceCount(int instanceCount);
    GLDrawElementsIndirectCommand firstIndex(int firstIndex);
    GLDrawElementsIndirectCommand baseVertex(int baseVertex);
    GLDrawElementsIndirectCommand baseInstance(int baseInstance);
}
