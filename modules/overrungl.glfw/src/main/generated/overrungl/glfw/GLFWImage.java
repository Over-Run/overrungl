// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct GLFWImage {
        int width;
        int height;
        unsigned char* pixels;
    }""")
public interface GLFWImage {
    StructBinder<GLFWImage> $ = ffmStruct(GLFWImage.class)
        .m("width", cint)
        .m("height", cint)
        .m("pixels", unsigned_char.p())
        .build();
    int width();
    int height();
    MemorySegment pixels();
    GLFWImage width(int width);
    GLFWImage height(int height);
    GLFWImage pixels(@FFMNullable MemorySegment pixels);
}
