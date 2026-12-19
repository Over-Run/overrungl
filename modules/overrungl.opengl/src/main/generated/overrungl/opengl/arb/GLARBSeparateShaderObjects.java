// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_separate_shader_objects`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBSeparateShaderObjects {
    public static final int GL_VERTEX_SHADER_BIT = 0x00000001;
    public static final int GL_FRAGMENT_SHADER_BIT = 0x00000002;
    public static final int GL_GEOMETRY_SHADER_BIT = 0x00000004;
    public static final int GL_TESS_CONTROL_SHADER_BIT = 0x00000008;
    public static final int GL_TESS_EVALUATION_SHADER_BIT = 0x00000010;
    public static final int GL_ALL_SHADER_BITS = 0xFFFFFFFF;
    public static final int GL_PROGRAM_SEPARABLE = 0x8258;
    public static final int GL_ACTIVE_PROGRAM = 0x8259;
    public static final int GL_PROGRAM_PIPELINE_BINDING = 0x825A;

    @FFMDefinition("void glUseProgramStages(GLuint pipeline, GLbitfield stages, GLuint program)")
    void UseProgramStages(int pipeline, int stages, int program);

    @FFMDefinition("void glActiveShaderProgram(GLuint pipeline, GLuint program)")
    void ActiveShaderProgram(int pipeline, int program);

    @FFMDefinition("GLuint glCreateShaderProgramv(GLenum type, GLsizei count, const GLchar* const * strings)")
    int CreateShaderProgramv(int type, int count, @FFMNullable MemorySegment strings);

    @FFMDefinition("void glBindProgramPipeline(GLuint pipeline)")
    void BindProgramPipeline(int pipeline);

    @FFMDefinition("void glDeleteProgramPipelines(GLsizei n, const GLuint* pipelines)")
    void DeleteProgramPipelines(int n, @FFMNullable MemorySegment pipelines);

    @FFMDefinition("void glGenProgramPipelines(GLsizei n, GLuint* pipelines)")
    void GenProgramPipelines(int n, @FFMNullable MemorySegment pipelines);

    @FFMDefinition("GLboolean glIsProgramPipeline(GLuint pipeline)")
    boolean IsProgramPipeline(int pipeline);

    @FFMDefinition("void glGetProgramPipelineiv(GLuint pipeline, GLenum pname, GLint* params)")
    void GetProgramPipelineiv(int pipeline, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glProgramParameteri(GLuint program, GLenum pname, GLint value)")
    void ProgramParameteri(int program, int pname, int value);

    @FFMDefinition("void glProgramUniform1i(GLuint program, GLint location, GLint v0)")
    void ProgramUniform1i(int program, int location, int v0);

    @FFMDefinition("void glProgramUniform1iv(GLuint program, GLint location, GLsizei count, const GLint* value)")
    void ProgramUniform1iv(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform1f(GLuint program, GLint location, GLfloat v0)")
    void ProgramUniform1f(int program, int location, float v0);

    @FFMDefinition("void glProgramUniform1fv(GLuint program, GLint location, GLsizei count, const GLfloat* value)")
    void ProgramUniform1fv(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform1d(GLuint program, GLint location, GLdouble v0)")
    void ProgramUniform1d(int program, int location, double v0);

    @FFMDefinition("void glProgramUniform1dv(GLuint program, GLint location, GLsizei count, const GLdouble* value)")
    void ProgramUniform1dv(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform1ui(GLuint program, GLint location, GLuint v0)")
    void ProgramUniform1ui(int program, int location, int v0);

    @FFMDefinition("void glProgramUniform1uiv(GLuint program, GLint location, GLsizei count, const GLuint* value)")
    void ProgramUniform1uiv(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform2i(GLuint program, GLint location, GLint v0, GLint v1)")
    void ProgramUniform2i(int program, int location, int v0, int v1);

    @FFMDefinition("void glProgramUniform2iv(GLuint program, GLint location, GLsizei count, const GLint* value)")
    void ProgramUniform2iv(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform2f(GLuint program, GLint location, GLfloat v0, GLfloat v1)")
    void ProgramUniform2f(int program, int location, float v0, float v1);

    @FFMDefinition("void glProgramUniform2fv(GLuint program, GLint location, GLsizei count, const GLfloat* value)")
    void ProgramUniform2fv(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform2d(GLuint program, GLint location, GLdouble v0, GLdouble v1)")
    void ProgramUniform2d(int program, int location, double v0, double v1);

    @FFMDefinition("void glProgramUniform2dv(GLuint program, GLint location, GLsizei count, const GLdouble* value)")
    void ProgramUniform2dv(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform2ui(GLuint program, GLint location, GLuint v0, GLuint v1)")
    void ProgramUniform2ui(int program, int location, int v0, int v1);

    @FFMDefinition("void glProgramUniform2uiv(GLuint program, GLint location, GLsizei count, const GLuint* value)")
    void ProgramUniform2uiv(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform3i(GLuint program, GLint location, GLint v0, GLint v1, GLint v2)")
    void ProgramUniform3i(int program, int location, int v0, int v1, int v2);

    @FFMDefinition("void glProgramUniform3iv(GLuint program, GLint location, GLsizei count, const GLint* value)")
    void ProgramUniform3iv(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform3f(GLuint program, GLint location, GLfloat v0, GLfloat v1, GLfloat v2)")
    void ProgramUniform3f(int program, int location, float v0, float v1, float v2);

    @FFMDefinition("void glProgramUniform3fv(GLuint program, GLint location, GLsizei count, const GLfloat* value)")
    void ProgramUniform3fv(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform3d(GLuint program, GLint location, GLdouble v0, GLdouble v1, GLdouble v2)")
    void ProgramUniform3d(int program, int location, double v0, double v1, double v2);

    @FFMDefinition("void glProgramUniform3dv(GLuint program, GLint location, GLsizei count, const GLdouble* value)")
    void ProgramUniform3dv(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform3ui(GLuint program, GLint location, GLuint v0, GLuint v1, GLuint v2)")
    void ProgramUniform3ui(int program, int location, int v0, int v1, int v2);

    @FFMDefinition("void glProgramUniform3uiv(GLuint program, GLint location, GLsizei count, const GLuint* value)")
    void ProgramUniform3uiv(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform4i(GLuint program, GLint location, GLint v0, GLint v1, GLint v2, GLint v3)")
    void ProgramUniform4i(int program, int location, int v0, int v1, int v2, int v3);

    @FFMDefinition("void glProgramUniform4iv(GLuint program, GLint location, GLsizei count, const GLint* value)")
    void ProgramUniform4iv(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform4f(GLuint program, GLint location, GLfloat v0, GLfloat v1, GLfloat v2, GLfloat v3)")
    void ProgramUniform4f(int program, int location, float v0, float v1, float v2, float v3);

    @FFMDefinition("void glProgramUniform4fv(GLuint program, GLint location, GLsizei count, const GLfloat* value)")
    void ProgramUniform4fv(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform4d(GLuint program, GLint location, GLdouble v0, GLdouble v1, GLdouble v2, GLdouble v3)")
    void ProgramUniform4d(int program, int location, double v0, double v1, double v2, double v3);

    @FFMDefinition("void glProgramUniform4dv(GLuint program, GLint location, GLsizei count, const GLdouble* value)")
    void ProgramUniform4dv(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform4ui(GLuint program, GLint location, GLuint v0, GLuint v1, GLuint v2, GLuint v3)")
    void ProgramUniform4ui(int program, int location, int v0, int v1, int v2, int v3);

    @FFMDefinition("void glProgramUniform4uiv(GLuint program, GLint location, GLsizei count, const GLuint* value)")
    void ProgramUniform4uiv(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix2fv(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void ProgramUniformMatrix2fv(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix3fv(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void ProgramUniformMatrix3fv(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix4fv(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void ProgramUniformMatrix4fv(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix2dv(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void ProgramUniformMatrix2dv(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix3dv(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void ProgramUniformMatrix3dv(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix4dv(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void ProgramUniformMatrix4dv(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix2x3fv(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void ProgramUniformMatrix2x3fv(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix3x2fv(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void ProgramUniformMatrix3x2fv(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix2x4fv(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void ProgramUniformMatrix2x4fv(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix4x2fv(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void ProgramUniformMatrix4x2fv(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix3x4fv(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void ProgramUniformMatrix3x4fv(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix4x3fv(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void ProgramUniformMatrix4x3fv(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix2x3dv(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void ProgramUniformMatrix2x3dv(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix3x2dv(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void ProgramUniformMatrix3x2dv(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix2x4dv(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void ProgramUniformMatrix2x4dv(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix4x2dv(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void ProgramUniformMatrix4x2dv(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix3x4dv(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void ProgramUniformMatrix3x4dv(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix4x3dv(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void ProgramUniformMatrix4x3dv(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glValidateProgramPipeline(GLuint pipeline)")
    void ValidateProgramPipeline(int pipeline);

    @FFMDefinition("void glGetProgramPipelineInfoLog(GLuint pipeline, GLsizei bufSize, GLsizei* length, GLchar* infoLog)")
    void GetProgramPipelineInfoLog(int pipeline, int bufSize, @FFMNullable MemorySegment length, @FFMNullable MemorySegment infoLog);

}
