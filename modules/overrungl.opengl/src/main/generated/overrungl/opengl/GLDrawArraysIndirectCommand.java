// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct GLDrawArraysIndirectCommand {
        unsigned int count;
        unsigned int instanceCount;
        unsigned int first;
        unsigned int baseInstance;
    }""")
public interface GLDrawArraysIndirectCommand {
    StructBinder<GLDrawArraysIndirectCommand> $ = ffmStruct(GLDrawArraysIndirectCommand.class)
        .m("count", unsigned_int)
        .m("instanceCount", unsigned_int)
        .m("first", unsigned_int)
        .m("baseInstance", unsigned_int)
        .build();
    int count();
    int instanceCount();
    int first();
    int baseInstance();
    GLDrawArraysIndirectCommand count(int count);
    GLDrawArraysIndirectCommand instanceCount(int instanceCount);
    GLDrawArraysIndirectCommand first(int first);
    GLDrawArraysIndirectCommand baseInstance(int baseInstance);
}
