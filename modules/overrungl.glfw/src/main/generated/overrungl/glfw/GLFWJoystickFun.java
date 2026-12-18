// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*GLFWJoystickFun)(int jid, int event)")
@FunctionalInterface
public interface GLFWJoystickFun {
    UpcallBinder<GLFWJoystickFun> $ = ffmUpcall(GLFWJoystickFun.class);
    void invoke(int jid, int event);
}
