// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.amd;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_AMD_gpu_shader_int64`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLAMDGpuShaderInt64 {
    public static final int GL_INT64_NV = 0x140E;
    public static final int GL_UNSIGNED_INT64_NV = 0x140F;
    public static final int GL_INT8_NV = 0x8FE0;
    public static final int GL_INT8_VEC2_NV = 0x8FE1;
    public static final int GL_INT8_VEC3_NV = 0x8FE2;
    public static final int GL_INT8_VEC4_NV = 0x8FE3;
    public static final int GL_INT16_NV = 0x8FE4;
    public static final int GL_INT16_VEC2_NV = 0x8FE5;
    public static final int GL_INT16_VEC3_NV = 0x8FE6;
    public static final int GL_INT16_VEC4_NV = 0x8FE7;
    public static final int GL_INT64_VEC2_NV = 0x8FE9;
    public static final int GL_INT64_VEC3_NV = 0x8FEA;
    public static final int GL_INT64_VEC4_NV = 0x8FEB;
    public static final int GL_UNSIGNED_INT8_NV = 0x8FEC;
    public static final int GL_UNSIGNED_INT8_VEC2_NV = 0x8FED;
    public static final int GL_UNSIGNED_INT8_VEC3_NV = 0x8FEE;
    public static final int GL_UNSIGNED_INT8_VEC4_NV = 0x8FEF;
    public static final int GL_UNSIGNED_INT16_NV = 0x8FF0;
    public static final int GL_UNSIGNED_INT16_VEC2_NV = 0x8FF1;
    public static final int GL_UNSIGNED_INT16_VEC3_NV = 0x8FF2;
    public static final int GL_UNSIGNED_INT16_VEC4_NV = 0x8FF3;
    public static final int GL_UNSIGNED_INT64_VEC2_NV = 0x8FF5;
    public static final int GL_UNSIGNED_INT64_VEC3_NV = 0x8FF6;
    public static final int GL_UNSIGNED_INT64_VEC4_NV = 0x8FF7;
    public static final int GL_FLOAT16_NV = 0x8FF8;
    public static final int GL_FLOAT16_VEC2_NV = 0x8FF9;
    public static final int GL_FLOAT16_VEC3_NV = 0x8FFA;
    public static final int GL_FLOAT16_VEC4_NV = 0x8FFB;

    @FFMDefinition("void glUniform1i64NV(GLint location, GLint64EXT x)")
    void Uniform1i64NV(int location, long x);

    @FFMDefinition("void glUniform2i64NV(GLint location, GLint64EXT x, GLint64EXT y)")
    void Uniform2i64NV(int location, long x, long y);

    @FFMDefinition("void glUniform3i64NV(GLint location, GLint64EXT x, GLint64EXT y, GLint64EXT z)")
    void Uniform3i64NV(int location, long x, long y, long z);

    @FFMDefinition("void glUniform4i64NV(GLint location, GLint64EXT x, GLint64EXT y, GLint64EXT z, GLint64EXT w)")
    void Uniform4i64NV(int location, long x, long y, long z, long w);

    @FFMDefinition("void glUniform1i64vNV(GLint location, GLsizei count, const GLint64EXT* value)")
    void Uniform1i64vNV(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform2i64vNV(GLint location, GLsizei count, const GLint64EXT* value)")
    void Uniform2i64vNV(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform3i64vNV(GLint location, GLsizei count, const GLint64EXT* value)")
    void Uniform3i64vNV(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform4i64vNV(GLint location, GLsizei count, const GLint64EXT* value)")
    void Uniform4i64vNV(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform1ui64NV(GLint location, GLuint64EXT x)")
    void Uniform1ui64NV(int location, long x);

    @FFMDefinition("void glUniform2ui64NV(GLint location, GLuint64EXT x, GLuint64EXT y)")
    void Uniform2ui64NV(int location, long x, long y);

    @FFMDefinition("void glUniform3ui64NV(GLint location, GLuint64EXT x, GLuint64EXT y, GLuint64EXT z)")
    void Uniform3ui64NV(int location, long x, long y, long z);

    @FFMDefinition("void glUniform4ui64NV(GLint location, GLuint64EXT x, GLuint64EXT y, GLuint64EXT z, GLuint64EXT w)")
    void Uniform4ui64NV(int location, long x, long y, long z, long w);

    @FFMDefinition("void glUniform1ui64vNV(GLint location, GLsizei count, const GLuint64EXT* value)")
    void Uniform1ui64vNV(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform2ui64vNV(GLint location, GLsizei count, const GLuint64EXT* value)")
    void Uniform2ui64vNV(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform3ui64vNV(GLint location, GLsizei count, const GLuint64EXT* value)")
    void Uniform3ui64vNV(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform4ui64vNV(GLint location, GLsizei count, const GLuint64EXT* value)")
    void Uniform4ui64vNV(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glGetUniformi64vNV(GLuint program, GLint location, GLint64EXT* params)")
    void GetUniformi64vNV(int program, int location, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetUniformui64vNV(GLuint program, GLint location, GLuint64EXT* params)")
    void GetUniformui64vNV(int program, int location, @FFMNullable MemorySegment params);

    @FFMDefinition("void glProgramUniform1i64NV(GLuint program, GLint location, GLint64EXT x)")
    void ProgramUniform1i64NV(int program, int location, long x);

    @FFMDefinition("void glProgramUniform2i64NV(GLuint program, GLint location, GLint64EXT x, GLint64EXT y)")
    void ProgramUniform2i64NV(int program, int location, long x, long y);

    @FFMDefinition("void glProgramUniform3i64NV(GLuint program, GLint location, GLint64EXT x, GLint64EXT y, GLint64EXT z)")
    void ProgramUniform3i64NV(int program, int location, long x, long y, long z);

    @FFMDefinition("void glProgramUniform4i64NV(GLuint program, GLint location, GLint64EXT x, GLint64EXT y, GLint64EXT z, GLint64EXT w)")
    void ProgramUniform4i64NV(int program, int location, long x, long y, long z, long w);

    @FFMDefinition("void glProgramUniform1i64vNV(GLuint program, GLint location, GLsizei count, const GLint64EXT* value)")
    void ProgramUniform1i64vNV(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform2i64vNV(GLuint program, GLint location, GLsizei count, const GLint64EXT* value)")
    void ProgramUniform2i64vNV(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform3i64vNV(GLuint program, GLint location, GLsizei count, const GLint64EXT* value)")
    void ProgramUniform3i64vNV(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform4i64vNV(GLuint program, GLint location, GLsizei count, const GLint64EXT* value)")
    void ProgramUniform4i64vNV(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform1ui64NV(GLuint program, GLint location, GLuint64EXT x)")
    void ProgramUniform1ui64NV(int program, int location, long x);

    @FFMDefinition("void glProgramUniform2ui64NV(GLuint program, GLint location, GLuint64EXT x, GLuint64EXT y)")
    void ProgramUniform2ui64NV(int program, int location, long x, long y);

    @FFMDefinition("void glProgramUniform3ui64NV(GLuint program, GLint location, GLuint64EXT x, GLuint64EXT y, GLuint64EXT z)")
    void ProgramUniform3ui64NV(int program, int location, long x, long y, long z);

    @FFMDefinition("void glProgramUniform4ui64NV(GLuint program, GLint location, GLuint64EXT x, GLuint64EXT y, GLuint64EXT z, GLuint64EXT w)")
    void ProgramUniform4ui64NV(int program, int location, long x, long y, long z, long w);

    @FFMDefinition("void glProgramUniform1ui64vNV(GLuint program, GLint location, GLsizei count, const GLuint64EXT* value)")
    void ProgramUniform1ui64vNV(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform2ui64vNV(GLuint program, GLint location, GLsizei count, const GLuint64EXT* value)")
    void ProgramUniform2ui64vNV(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform3ui64vNV(GLuint program, GLint location, GLsizei count, const GLuint64EXT* value)")
    void ProgramUniform3ui64vNV(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform4ui64vNV(GLuint program, GLint location, GLsizei count, const GLuint64EXT* value)")
    void ProgramUniform4ui64vNV(int program, int location, int count, @FFMNullable MemorySegment value);

}
