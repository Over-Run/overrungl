// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_shader_subroutine`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBShaderSubroutine {
    public static final int GL_ACTIVE_SUBROUTINES = 0x8DE5;
    public static final int GL_ACTIVE_SUBROUTINE_UNIFORMS = 0x8DE6;
    public static final int GL_ACTIVE_SUBROUTINE_UNIFORM_LOCATIONS = 0x8E47;
    public static final int GL_ACTIVE_SUBROUTINE_MAX_LENGTH = 0x8E48;
    public static final int GL_ACTIVE_SUBROUTINE_UNIFORM_MAX_LENGTH = 0x8E49;
    public static final int GL_MAX_SUBROUTINES = 0x8DE7;
    public static final int GL_MAX_SUBROUTINE_UNIFORM_LOCATIONS = 0x8DE8;
    public static final int GL_NUM_COMPATIBLE_SUBROUTINES = 0x8E4A;
    public static final int GL_COMPATIBLE_SUBROUTINES = 0x8E4B;
    public static final int GL_UNIFORM_SIZE = 0x8A38;
    public static final int GL_UNIFORM_NAME_LENGTH = 0x8A39;

    @FFMDefinition("GLint glGetSubroutineUniformLocation(GLuint program, GLenum shadertype, const GLchar* name)")
    int GetSubroutineUniformLocation(int program, int shadertype, @FFMNullable MemorySegment name);

    @FFMDefinition("GLuint glGetSubroutineIndex(GLuint program, GLenum shadertype, const GLchar* name)")
    int GetSubroutineIndex(int program, int shadertype, @FFMNullable MemorySegment name);

    @FFMDefinition("void glGetActiveSubroutineUniformiv(GLuint program, GLenum shadertype, GLuint index, GLenum pname, GLint* values)")
    void GetActiveSubroutineUniformiv(int program, int shadertype, int index, int pname, @FFMNullable MemorySegment values);

    @FFMDefinition("void glGetActiveSubroutineUniformName(GLuint program, GLenum shadertype, GLuint index, GLsizei bufSize, GLsizei* length, GLchar* name)")
    void GetActiveSubroutineUniformName(int program, int shadertype, int index, int bufSize, @FFMNullable MemorySegment length, @FFMNullable MemorySegment name);

    @FFMDefinition("void glGetActiveSubroutineName(GLuint program, GLenum shadertype, GLuint index, GLsizei bufSize, GLsizei* length, GLchar* name)")
    void GetActiveSubroutineName(int program, int shadertype, int index, int bufSize, @FFMNullable MemorySegment length, @FFMNullable MemorySegment name);

    @FFMDefinition("void glUniformSubroutinesuiv(GLenum shadertype, GLsizei count, const GLuint* indices)")
    void UniformSubroutinesuiv(int shadertype, int count, @FFMNullable MemorySegment indices);

    @FFMDefinition("void glGetUniformSubroutineuiv(GLenum shadertype, GLint location, GLuint* params)")
    void GetUniformSubroutineuiv(int shadertype, int location, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetProgramStageiv(GLuint program, GLenum shadertype, GLenum pname, GLint* values)")
    void GetProgramStageiv(int program, int shadertype, int pname, @FFMNullable MemorySegment values);

}
