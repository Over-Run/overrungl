// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_gpu_shader_fp64`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBGpuShaderFp64 {
    public static final int GL_DOUBLE = 0x140A;
    public static final int GL_DOUBLE_VEC2 = 0x8FFC;
    public static final int GL_DOUBLE_VEC3 = 0x8FFD;
    public static final int GL_DOUBLE_VEC4 = 0x8FFE;
    public static final int GL_DOUBLE_MAT2 = 0x8F46;
    public static final int GL_DOUBLE_MAT3 = 0x8F47;
    public static final int GL_DOUBLE_MAT4 = 0x8F48;
    public static final int GL_DOUBLE_MAT2x3 = 0x8F49;
    public static final int GL_DOUBLE_MAT2x4 = 0x8F4A;
    public static final int GL_DOUBLE_MAT3x2 = 0x8F4B;
    public static final int GL_DOUBLE_MAT3x4 = 0x8F4C;
    public static final int GL_DOUBLE_MAT4x2 = 0x8F4D;
    public static final int GL_DOUBLE_MAT4x3 = 0x8F4E;

    @FFMDefinition("void glUniform1d(GLint location, GLdouble x)")
    void Uniform1d(int location, double x);

    @FFMDefinition("void glUniform2d(GLint location, GLdouble x, GLdouble y)")
    void Uniform2d(int location, double x, double y);

    @FFMDefinition("void glUniform3d(GLint location, GLdouble x, GLdouble y, GLdouble z)")
    void Uniform3d(int location, double x, double y, double z);

    @FFMDefinition("void glUniform4d(GLint location, GLdouble x, GLdouble y, GLdouble z, GLdouble w)")
    void Uniform4d(int location, double x, double y, double z, double w);

    @FFMDefinition("void glUniform1dv(GLint location, GLsizei count, const GLdouble* value)")
    void Uniform1dv(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform2dv(GLint location, GLsizei count, const GLdouble* value)")
    void Uniform2dv(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform3dv(GLint location, GLsizei count, const GLdouble* value)")
    void Uniform3dv(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform4dv(GLint location, GLsizei count, const GLdouble* value)")
    void Uniform4dv(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniformMatrix2dv(GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void UniformMatrix2dv(int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniformMatrix3dv(GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void UniformMatrix3dv(int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniformMatrix4dv(GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void UniformMatrix4dv(int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniformMatrix2x3dv(GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void UniformMatrix2x3dv(int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniformMatrix2x4dv(GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void UniformMatrix2x4dv(int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniformMatrix3x2dv(GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void UniformMatrix3x2dv(int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniformMatrix3x4dv(GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void UniformMatrix3x4dv(int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniformMatrix4x2dv(GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void UniformMatrix4x2dv(int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniformMatrix4x3dv(GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void UniformMatrix4x3dv(int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glGetUniformdv(GLuint program, GLint location, GLdouble* params)")
    void GetUniformdv(int program, int location, @FFMNullable MemorySegment params);

}
