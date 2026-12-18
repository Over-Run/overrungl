// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct GLFWGammaRamp {
        unsigned short* red;
        unsigned short* green;
        unsigned short* blue;
        unsigned int size;
    }""")
public interface GLFWGammaRamp {
    StructBinder<GLFWGammaRamp> $ = ffmStruct(GLFWGammaRamp.class)
        .m("red", unsigned_short.p())
        .m("green", unsigned_short.p())
        .m("blue", unsigned_short.p())
        .m("size", unsigned_int)
        .build();
    MemorySegment red();
    MemorySegment green();
    MemorySegment blue();
    int size();
    GLFWGammaRamp red(@FFMNullable MemorySegment red);
    GLFWGammaRamp green(@FFMNullable MemorySegment green);
    GLFWGammaRamp blue(@FFMNullable MemorySegment blue);
    GLFWGammaRamp size(int size);
}
