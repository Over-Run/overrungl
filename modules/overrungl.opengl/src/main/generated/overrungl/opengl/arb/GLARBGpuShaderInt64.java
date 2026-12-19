// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_gpu_shader_int64`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBGpuShaderInt64 {
    public static final int GL_INT64_ARB = 0x140E;
    public static final int GL_UNSIGNED_INT64_ARB = 0x140F;
    public static final int GL_INT64_VEC2_ARB = 0x8FE9;
    public static final int GL_INT64_VEC3_ARB = 0x8FEA;
    public static final int GL_INT64_VEC4_ARB = 0x8FEB;
    public static final int GL_UNSIGNED_INT64_VEC2_ARB = 0x8FF5;
    public static final int GL_UNSIGNED_INT64_VEC3_ARB = 0x8FF6;
    public static final int GL_UNSIGNED_INT64_VEC4_ARB = 0x8FF7;

    @FFMDefinition("void glUniform1i64ARB(GLint location, GLint64 x)")
    void Uniform1i64ARB(int location, long x);

    @FFMDefinition("void glUniform2i64ARB(GLint location, GLint64 x, GLint64 y)")
    void Uniform2i64ARB(int location, long x, long y);

    @FFMDefinition("void glUniform3i64ARB(GLint location, GLint64 x, GLint64 y, GLint64 z)")
    void Uniform3i64ARB(int location, long x, long y, long z);

    @FFMDefinition("void glUniform4i64ARB(GLint location, GLint64 x, GLint64 y, GLint64 z, GLint64 w)")
    void Uniform4i64ARB(int location, long x, long y, long z, long w);

    @FFMDefinition("void glUniform1i64vARB(GLint location, GLsizei count, const GLint64* value)")
    void Uniform1i64vARB(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform2i64vARB(GLint location, GLsizei count, const GLint64* value)")
    void Uniform2i64vARB(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform3i64vARB(GLint location, GLsizei count, const GLint64* value)")
    void Uniform3i64vARB(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform4i64vARB(GLint location, GLsizei count, const GLint64* value)")
    void Uniform4i64vARB(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform1ui64ARB(GLint location, GLuint64 x)")
    void Uniform1ui64ARB(int location, long x);

    @FFMDefinition("void glUniform2ui64ARB(GLint location, GLuint64 x, GLuint64 y)")
    void Uniform2ui64ARB(int location, long x, long y);

    @FFMDefinition("void glUniform3ui64ARB(GLint location, GLuint64 x, GLuint64 y, GLuint64 z)")
    void Uniform3ui64ARB(int location, long x, long y, long z);

    @FFMDefinition("void glUniform4ui64ARB(GLint location, GLuint64 x, GLuint64 y, GLuint64 z, GLuint64 w)")
    void Uniform4ui64ARB(int location, long x, long y, long z, long w);

    @FFMDefinition("void glUniform1ui64vARB(GLint location, GLsizei count, const GLuint64* value)")
    void Uniform1ui64vARB(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform2ui64vARB(GLint location, GLsizei count, const GLuint64* value)")
    void Uniform2ui64vARB(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform3ui64vARB(GLint location, GLsizei count, const GLuint64* value)")
    void Uniform3ui64vARB(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform4ui64vARB(GLint location, GLsizei count, const GLuint64* value)")
    void Uniform4ui64vARB(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glGetUniformi64vARB(GLuint program, GLint location, GLint64* params)")
    void GetUniformi64vARB(int program, int location, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetUniformui64vARB(GLuint program, GLint location, GLuint64* params)")
    void GetUniformui64vARB(int program, int location, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetnUniformi64vARB(GLuint program, GLint location, GLsizei bufSize, GLint64* params)")
    void GetnUniformi64vARB(int program, int location, int bufSize, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetnUniformui64vARB(GLuint program, GLint location, GLsizei bufSize, GLuint64* params)")
    void GetnUniformui64vARB(int program, int location, int bufSize, @FFMNullable MemorySegment params);

    @FFMDefinition("void glProgramUniform1i64ARB(GLuint program, GLint location, GLint64 x)")
    void ProgramUniform1i64ARB(int program, int location, long x);

    @FFMDefinition("void glProgramUniform2i64ARB(GLuint program, GLint location, GLint64 x, GLint64 y)")
    void ProgramUniform2i64ARB(int program, int location, long x, long y);

    @FFMDefinition("void glProgramUniform3i64ARB(GLuint program, GLint location, GLint64 x, GLint64 y, GLint64 z)")
    void ProgramUniform3i64ARB(int program, int location, long x, long y, long z);

    @FFMDefinition("void glProgramUniform4i64ARB(GLuint program, GLint location, GLint64 x, GLint64 y, GLint64 z, GLint64 w)")
    void ProgramUniform4i64ARB(int program, int location, long x, long y, long z, long w);

    @FFMDefinition("void glProgramUniform1i64vARB(GLuint program, GLint location, GLsizei count, const GLint64* value)")
    void ProgramUniform1i64vARB(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform2i64vARB(GLuint program, GLint location, GLsizei count, const GLint64* value)")
    void ProgramUniform2i64vARB(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform3i64vARB(GLuint program, GLint location, GLsizei count, const GLint64* value)")
    void ProgramUniform3i64vARB(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform4i64vARB(GLuint program, GLint location, GLsizei count, const GLint64* value)")
    void ProgramUniform4i64vARB(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform1ui64ARB(GLuint program, GLint location, GLuint64 x)")
    void ProgramUniform1ui64ARB(int program, int location, long x);

    @FFMDefinition("void glProgramUniform2ui64ARB(GLuint program, GLint location, GLuint64 x, GLuint64 y)")
    void ProgramUniform2ui64ARB(int program, int location, long x, long y);

    @FFMDefinition("void glProgramUniform3ui64ARB(GLuint program, GLint location, GLuint64 x, GLuint64 y, GLuint64 z)")
    void ProgramUniform3ui64ARB(int program, int location, long x, long y, long z);

    @FFMDefinition("void glProgramUniform4ui64ARB(GLuint program, GLint location, GLuint64 x, GLuint64 y, GLuint64 z, GLuint64 w)")
    void ProgramUniform4ui64ARB(int program, int location, long x, long y, long z, long w);

    @FFMDefinition("void glProgramUniform1ui64vARB(GLuint program, GLint location, GLsizei count, const GLuint64* value)")
    void ProgramUniform1ui64vARB(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform2ui64vARB(GLuint program, GLint location, GLsizei count, const GLuint64* value)")
    void ProgramUniform2ui64vARB(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform3ui64vARB(GLuint program, GLint location, GLsizei count, const GLuint64* value)")
    void ProgramUniform3ui64vARB(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform4ui64vARB(GLuint program, GLint location, GLsizei count, const GLuint64* value)")
    void ProgramUniform4ui64vARB(int program, int location, int count, @FFMNullable MemorySegment value);

}
