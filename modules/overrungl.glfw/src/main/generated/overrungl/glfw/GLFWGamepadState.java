// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct GLFWGamepadState {
        unsigned char buttons[15];
        float axes[6];
    }""")
public interface GLFWGamepadState {
    StructBinder<GLFWGamepadState> $ = ffmStruct(GLFWGamepadState.class)
        .m("buttons", unsigned_char.array(15))
        .m("axes", float32.array(6))
        .build();
    MemorySegment buttons();
    MemorySegment axes();
    GLFWGamepadState buttons(@FFMNullable MemorySegment buttons);
    GLFWGamepadState axes(@FFMNullable MemorySegment axes);
}
