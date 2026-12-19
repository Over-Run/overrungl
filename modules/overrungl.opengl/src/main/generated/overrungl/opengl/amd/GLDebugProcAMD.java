// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.amd;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*GLDebugProcAMD)(GLuint id, GLenum category, GLenum severity, GLsizei length, const GLchar* message, void* userParam)")
@FunctionalInterface
public interface GLDebugProcAMD {
    UpcallBinder<GLDebugProcAMD> $ = ffmUpcall(GLDebugProcAMD.class);
    void invoke(int id, int category, int severity, int length, @FFMNullable MemorySegment message, @FFMNullable MemorySegment userParam);
}
