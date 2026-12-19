// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import static overrungl.internal.RuntimeHelper.*;
/// Constants and functions of OpenGL 4.0.
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GL40 extends GL33 {
    public static final int GL_SAMPLE_SHADING = 0x8C36;
    public static final int GL_MIN_SAMPLE_SHADING_VALUE = 0x8C37;
    public static final int GL_MIN_PROGRAM_TEXTURE_GATHER_OFFSET = 0x8E5E;
    public static final int GL_MAX_PROGRAM_TEXTURE_GATHER_OFFSET = 0x8E5F;
    public static final int GL_TEXTURE_CUBE_MAP_ARRAY = 0x9009;
    public static final int GL_TEXTURE_BINDING_CUBE_MAP_ARRAY = 0x900A;
    public static final int GL_PROXY_TEXTURE_CUBE_MAP_ARRAY = 0x900B;
    public static final int GL_SAMPLER_CUBE_MAP_ARRAY = 0x900C;
    public static final int GL_SAMPLER_CUBE_MAP_ARRAY_SHADOW = 0x900D;
    public static final int GL_INT_SAMPLER_CUBE_MAP_ARRAY = 0x900E;
    public static final int GL_UNSIGNED_INT_SAMPLER_CUBE_MAP_ARRAY = 0x900F;
    public static final int GL_DRAW_INDIRECT_BUFFER = 0x8F3F;
    public static final int GL_DRAW_INDIRECT_BUFFER_BINDING = 0x8F43;
    public static final int GL_GEOMETRY_SHADER_INVOCATIONS = 0x887F;
    public static final int GL_MAX_GEOMETRY_SHADER_INVOCATIONS = 0x8E5A;
    public static final int GL_MIN_FRAGMENT_INTERPOLATION_OFFSET = 0x8E5B;
    public static final int GL_MAX_FRAGMENT_INTERPOLATION_OFFSET = 0x8E5C;
    public static final int GL_FRAGMENT_INTERPOLATION_OFFSET_BITS = 0x8E5D;
    public static final int GL_MAX_VERTEX_STREAMS = 0x8E71;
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
    public static final int GL_ACTIVE_SUBROUTINES = 0x8DE5;
    public static final int GL_ACTIVE_SUBROUTINE_UNIFORMS = 0x8DE6;
    public static final int GL_ACTIVE_SUBROUTINE_UNIFORM_LOCATIONS = 0x8E47;
    public static final int GL_ACTIVE_SUBROUTINE_MAX_LENGTH = 0x8E48;
    public static final int GL_ACTIVE_SUBROUTINE_UNIFORM_MAX_LENGTH = 0x8E49;
    public static final int GL_MAX_SUBROUTINES = 0x8DE7;
    public static final int GL_MAX_SUBROUTINE_UNIFORM_LOCATIONS = 0x8DE8;
    public static final int GL_NUM_COMPATIBLE_SUBROUTINES = 0x8E4A;
    public static final int GL_COMPATIBLE_SUBROUTINES = 0x8E4B;
    public static final int GL_PATCHES = 0x000E;
    public static final int GL_PATCH_VERTICES = 0x8E72;
    public static final int GL_PATCH_DEFAULT_INNER_LEVEL = 0x8E73;
    public static final int GL_PATCH_DEFAULT_OUTER_LEVEL = 0x8E74;
    public static final int GL_TESS_CONTROL_OUTPUT_VERTICES = 0x8E75;
    public static final int GL_TESS_GEN_MODE = 0x8E76;
    public static final int GL_TESS_GEN_SPACING = 0x8E77;
    public static final int GL_TESS_GEN_VERTEX_ORDER = 0x8E78;
    public static final int GL_TESS_GEN_POINT_MODE = 0x8E79;
    public static final int GL_ISOLINES = 0x8E7A;
    public static final int GL_QUADS = 0x0007;
    public static final int GL_FRACTIONAL_ODD = 0x8E7B;
    public static final int GL_FRACTIONAL_EVEN = 0x8E7C;
    public static final int GL_MAX_PATCH_VERTICES = 0x8E7D;
    public static final int GL_MAX_TESS_GEN_LEVEL = 0x8E7E;
    public static final int GL_MAX_TESS_CONTROL_UNIFORM_COMPONENTS = 0x8E7F;
    public static final int GL_MAX_TESS_EVALUATION_UNIFORM_COMPONENTS = 0x8E80;
    public static final int GL_MAX_TESS_CONTROL_TEXTURE_IMAGE_UNITS = 0x8E81;
    public static final int GL_MAX_TESS_EVALUATION_TEXTURE_IMAGE_UNITS = 0x8E82;
    public static final int GL_MAX_TESS_CONTROL_OUTPUT_COMPONENTS = 0x8E83;
    public static final int GL_MAX_TESS_PATCH_COMPONENTS = 0x8E84;
    public static final int GL_MAX_TESS_CONTROL_TOTAL_OUTPUT_COMPONENTS = 0x8E85;
    public static final int GL_MAX_TESS_EVALUATION_OUTPUT_COMPONENTS = 0x8E86;
    public static final int GL_MAX_TESS_CONTROL_UNIFORM_BLOCKS = 0x8E89;
    public static final int GL_MAX_TESS_EVALUATION_UNIFORM_BLOCKS = 0x8E8A;
    public static final int GL_MAX_TESS_CONTROL_INPUT_COMPONENTS = 0x886C;
    public static final int GL_MAX_TESS_EVALUATION_INPUT_COMPONENTS = 0x886D;
    public static final int GL_MAX_COMBINED_TESS_CONTROL_UNIFORM_COMPONENTS = 0x8E1E;
    public static final int GL_MAX_COMBINED_TESS_EVALUATION_UNIFORM_COMPONENTS = 0x8E1F;
    public static final int GL_UNIFORM_BLOCK_REFERENCED_BY_TESS_CONTROL_SHADER = 0x84F0;
    public static final int GL_UNIFORM_BLOCK_REFERENCED_BY_TESS_EVALUATION_SHADER = 0x84F1;
    public static final int GL_TESS_EVALUATION_SHADER = 0x8E87;
    public static final int GL_TESS_CONTROL_SHADER = 0x8E88;
    public static final int GL_TRANSFORM_FEEDBACK = 0x8E22;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_PAUSED = 0x8E23;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_ACTIVE = 0x8E24;
    public static final int GL_TRANSFORM_FEEDBACK_BINDING = 0x8E25;
    public static final int GL_MAX_TRANSFORM_FEEDBACK_BUFFERS = 0x8E70;

    @FFMDefinition("void glMinSampleShading(GLfloat value)")
    void MinSampleShading(float value);

    @FFMDefinition("void glBlendEquationi(GLuint buf, GLenum mode)")
    void BlendEquationi(int buf, int mode);

    @FFMDefinition("void glBlendEquationSeparatei(GLuint buf, GLenum modeRGB, GLenum modeAlpha)")
    void BlendEquationSeparatei(int buf, int modeRGB, int modeAlpha);

    @FFMDefinition("void glBlendFunci(GLuint buf, GLenum src, GLenum dst)")
    void BlendFunci(int buf, int src, int dst);

    @FFMDefinition("void glBlendFuncSeparatei(GLuint buf, GLenum srcRGB, GLenum dstRGB, GLenum srcAlpha, GLenum dstAlpha)")
    void BlendFuncSeparatei(int buf, int srcRGB, int dstRGB, int srcAlpha, int dstAlpha);

    @FFMDefinition("void glDrawArraysIndirect(GLenum mode, const void* indirect)")
    void DrawArraysIndirect(int mode, @FFMNullable MemorySegment indirect);

    @FFMDefinition("void glDrawElementsIndirect(GLenum mode, GLenum type, const void* indirect)")
    void DrawElementsIndirect(int mode, int type, @FFMNullable MemorySegment indirect);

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

    @FFMDefinition("void glPatchParameteri(GLenum pname, GLint value)")
    void PatchParameteri(int pname, int value);

    @FFMDefinition("void glPatchParameterfv(GLenum pname, const GLfloat* values)")
    void PatchParameterfv(int pname, @FFMNullable MemorySegment values);

    @FFMDefinition("void glBindTransformFeedback(GLenum target, GLuint id)")
    void BindTransformFeedback(int target, int id);

    @FFMDefinition("void glDeleteTransformFeedbacks(GLsizei n, const GLuint* ids)")
    void DeleteTransformFeedbacks(int n, @FFMNullable MemorySegment ids);

    @FFMDefinition("void glGenTransformFeedbacks(GLsizei n, GLuint* ids)")
    void GenTransformFeedbacks(int n, @FFMNullable MemorySegment ids);

    @FFMDefinition("GLboolean glIsTransformFeedback(GLuint id)")
    boolean IsTransformFeedback(int id);

    @FFMDefinition("void glPauseTransformFeedback()")
    void PauseTransformFeedback();

    @FFMDefinition("void glResumeTransformFeedback()")
    void ResumeTransformFeedback();

    @FFMDefinition("void glDrawTransformFeedback(GLenum mode, GLuint id)")
    void DrawTransformFeedback(int mode, int id);

    @FFMDefinition("void glDrawTransformFeedbackStream(GLenum mode, GLuint id, GLuint stream)")
    void DrawTransformFeedbackStream(int mode, int id, int stream);

    @FFMDefinition("void glBeginQueryIndexed(GLenum target, GLuint index, GLuint id)")
    void BeginQueryIndexed(int target, int index, int id);

    @FFMDefinition("void glEndQueryIndexed(GLenum target, GLuint index)")
    void EndQueryIndexed(int target, int index);

    @FFMDefinition("void glGetQueryIndexediv(GLenum target, GLuint index, GLenum pname, GLint* params)")
    void GetQueryIndexediv(int target, int index, int pname, @FFMNullable MemorySegment params);

}
