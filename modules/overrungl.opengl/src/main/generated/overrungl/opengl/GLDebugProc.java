// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*GLDebugProc)(GLenum source, GLenum type, GLuint id, GLenum severity, GLsizei length, const GLchar* message, const void* userParam)")
@FunctionalInterface
public interface GLDebugProc {
    UpcallBinder<GLDebugProc> $ = ffmUpcall(GLDebugProc.class);
    void invoke(int source, int type, int id, int severity, int length, @FFMNullable MemorySegment message, @FFMNullable MemorySegment userParam);
}
