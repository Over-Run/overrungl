// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct GLFWVidMode {
        int width;
        int height;
        int redBits;
        int greenBits;
        int blueBits;
        int refreshRate;
    }""")
public interface GLFWVidMode {
    StructBinder<GLFWVidMode> $ = ffmStruct(GLFWVidMode.class)
        .m("width", cint)
        .m("height", cint)
        .m("redBits", cint)
        .m("greenBits", cint)
        .m("blueBits", cint)
        .m("refreshRate", cint)
        .build();
    int width();
    int height();
    int redBits();
    int greenBits();
    int blueBits();
    int refreshRate();
    GLFWVidMode width(int width);
    GLFWVidMode height(int height);
    GLFWVidMode redBits(int redBits);
    GLFWVidMode greenBits(int greenBits);
    GLFWVidMode blueBits(int blueBits);
    GLFWVidMode refreshRate(int refreshRate);
}
