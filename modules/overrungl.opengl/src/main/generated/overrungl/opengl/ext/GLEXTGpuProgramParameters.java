// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_gpu_program_parameters`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTGpuProgramParameters {

    @FFMDefinition("void glProgramEnvParameters4fvEXT(GLenum target, GLuint index, GLsizei count, const GLfloat* params)")
    void ProgramEnvParameters4fvEXT(int target, int index, int count, @FFMNullable MemorySegment params);

    @FFMDefinition("void glProgramLocalParameters4fvEXT(GLenum target, GLuint index, GLsizei count, const GLfloat* params)")
    void ProgramLocalParameters4fvEXT(int target, int index, int count, @FFMNullable MemorySegment params);

}
