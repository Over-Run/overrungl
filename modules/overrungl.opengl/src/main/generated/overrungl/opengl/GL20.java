// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import static overrungl.internal.RuntimeHelper.*;
/// Constants and functions of OpenGL 2.0.
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GL20 extends GL15 {
    public static final int GL_BLEND_EQUATION_RGB = 0x8009;
    public static final int GL_VERTEX_ATTRIB_ARRAY_ENABLED = 0x8622;
    public static final int GL_VERTEX_ATTRIB_ARRAY_SIZE = 0x8623;
    public static final int GL_VERTEX_ATTRIB_ARRAY_STRIDE = 0x8624;
    public static final int GL_VERTEX_ATTRIB_ARRAY_TYPE = 0x8625;
    public static final int GL_CURRENT_VERTEX_ATTRIB = 0x8626;
    public static final int GL_VERTEX_PROGRAM_POINT_SIZE = 0x8642;
    public static final int GL_VERTEX_ATTRIB_ARRAY_POINTER = 0x8645;
    public static final int GL_STENCIL_BACK_FUNC = 0x8800;
    public static final int GL_STENCIL_BACK_FAIL = 0x8801;
    public static final int GL_STENCIL_BACK_PASS_DEPTH_FAIL = 0x8802;
    public static final int GL_STENCIL_BACK_PASS_DEPTH_PASS = 0x8803;
    public static final int GL_MAX_DRAW_BUFFERS = 0x8824;
    public static final int GL_DRAW_BUFFER0 = 0x8825;
    public static final int GL_DRAW_BUFFER1 = 0x8826;
    public static final int GL_DRAW_BUFFER2 = 0x8827;
    public static final int GL_DRAW_BUFFER3 = 0x8828;
    public static final int GL_DRAW_BUFFER4 = 0x8829;
    public static final int GL_DRAW_BUFFER5 = 0x882A;
    public static final int GL_DRAW_BUFFER6 = 0x882B;
    public static final int GL_DRAW_BUFFER7 = 0x882C;
    public static final int GL_DRAW_BUFFER8 = 0x882D;
    public static final int GL_DRAW_BUFFER9 = 0x882E;
    public static final int GL_DRAW_BUFFER10 = 0x882F;
    public static final int GL_DRAW_BUFFER11 = 0x8830;
    public static final int GL_DRAW_BUFFER12 = 0x8831;
    public static final int GL_DRAW_BUFFER13 = 0x8832;
    public static final int GL_DRAW_BUFFER14 = 0x8833;
    public static final int GL_DRAW_BUFFER15 = 0x8834;
    public static final int GL_BLEND_EQUATION_ALPHA = 0x883D;
    public static final int GL_MAX_VERTEX_ATTRIBS = 0x8869;
    public static final int GL_VERTEX_ATTRIB_ARRAY_NORMALIZED = 0x886A;
    public static final int GL_MAX_TEXTURE_IMAGE_UNITS = 0x8872;
    public static final int GL_FRAGMENT_SHADER = 0x8B30;
    public static final int GL_VERTEX_SHADER = 0x8B31;
    public static final int GL_MAX_FRAGMENT_UNIFORM_COMPONENTS = 0x8B49;
    public static final int GL_MAX_VERTEX_UNIFORM_COMPONENTS = 0x8B4A;
    public static final int GL_MAX_VARYING_FLOATS = 0x8B4B;
    public static final int GL_MAX_VERTEX_TEXTURE_IMAGE_UNITS = 0x8B4C;
    public static final int GL_MAX_COMBINED_TEXTURE_IMAGE_UNITS = 0x8B4D;
    public static final int GL_SHADER_TYPE = 0x8B4F;
    public static final int GL_FLOAT_VEC2 = 0x8B50;
    public static final int GL_FLOAT_VEC3 = 0x8B51;
    public static final int GL_FLOAT_VEC4 = 0x8B52;
    public static final int GL_INT_VEC2 = 0x8B53;
    public static final int GL_INT_VEC3 = 0x8B54;
    public static final int GL_INT_VEC4 = 0x8B55;
    public static final int GL_BOOL = 0x8B56;
    public static final int GL_BOOL_VEC2 = 0x8B57;
    public static final int GL_BOOL_VEC3 = 0x8B58;
    public static final int GL_BOOL_VEC4 = 0x8B59;
    public static final int GL_FLOAT_MAT2 = 0x8B5A;
    public static final int GL_FLOAT_MAT3 = 0x8B5B;
    public static final int GL_FLOAT_MAT4 = 0x8B5C;
    public static final int GL_SAMPLER_1D = 0x8B5D;
    public static final int GL_SAMPLER_2D = 0x8B5E;
    public static final int GL_SAMPLER_3D = 0x8B5F;
    public static final int GL_SAMPLER_CUBE = 0x8B60;
    public static final int GL_SAMPLER_1D_SHADOW = 0x8B61;
    public static final int GL_SAMPLER_2D_SHADOW = 0x8B62;
    public static final int GL_DELETE_STATUS = 0x8B80;
    public static final int GL_COMPILE_STATUS = 0x8B81;
    public static final int GL_LINK_STATUS = 0x8B82;
    public static final int GL_VALIDATE_STATUS = 0x8B83;
    public static final int GL_INFO_LOG_LENGTH = 0x8B84;
    public static final int GL_ATTACHED_SHADERS = 0x8B85;
    public static final int GL_ACTIVE_UNIFORMS = 0x8B86;
    public static final int GL_ACTIVE_UNIFORM_MAX_LENGTH = 0x8B87;
    public static final int GL_SHADER_SOURCE_LENGTH = 0x8B88;
    public static final int GL_ACTIVE_ATTRIBUTES = 0x8B89;
    public static final int GL_ACTIVE_ATTRIBUTE_MAX_LENGTH = 0x8B8A;
    public static final int GL_FRAGMENT_SHADER_DERIVATIVE_HINT = 0x8B8B;
    public static final int GL_SHADING_LANGUAGE_VERSION = 0x8B8C;
    public static final int GL_CURRENT_PROGRAM = 0x8B8D;
    public static final int GL_POINT_SPRITE_COORD_ORIGIN = 0x8CA0;
    public static final int GL_LOWER_LEFT = 0x8CA1;
    public static final int GL_UPPER_LEFT = 0x8CA2;
    public static final int GL_STENCIL_BACK_REF = 0x8CA3;
    public static final int GL_STENCIL_BACK_VALUE_MASK = 0x8CA4;
    public static final int GL_STENCIL_BACK_WRITEMASK = 0x8CA5;

    @FFMDefinition("void glBlendEquationSeparate(GLenum modeRGB, GLenum modeAlpha)")
    void BlendEquationSeparate(int modeRGB, int modeAlpha);

    @FFMDefinition("void glDrawBuffers(GLsizei n, const GLenum* bufs)")
    void DrawBuffers(int n, @FFMNullable MemorySegment bufs);

    @FFMDefinition("void glStencilOpSeparate(GLenum face, GLenum sfail, GLenum dpfail, GLenum dppass)")
    void StencilOpSeparate(int face, int sfail, int dpfail, int dppass);

    @FFMDefinition("void glStencilFuncSeparate(GLenum face, GLenum func, GLint ref, GLuint mask)")
    void StencilFuncSeparate(int face, int func, int ref, int mask);

    @FFMDefinition("void glStencilMaskSeparate(GLenum face, GLuint mask)")
    void StencilMaskSeparate(int face, int mask);

    @FFMDefinition("void glAttachShader(GLuint program, GLuint shader)")
    void AttachShader(int program, int shader);

    @FFMDefinition("void glBindAttribLocation(GLuint program, GLuint index, const GLchar* name)")
    void BindAttribLocation(int program, int index, @FFMNullable MemorySegment name);

    @FFMDefinition("void glCompileShader(GLuint shader)")
    void CompileShader(int shader);

    @FFMDefinition("GLuint glCreateProgram()")
    int CreateProgram();

    @FFMDefinition("GLuint glCreateShader(GLenum type)")
    int CreateShader(int type);

    @FFMDefinition("void glDeleteProgram(GLuint program)")
    void DeleteProgram(int program);

    @FFMDefinition("void glDeleteShader(GLuint shader)")
    void DeleteShader(int shader);

    @FFMDefinition("void glDetachShader(GLuint program, GLuint shader)")
    void DetachShader(int program, int shader);

    @FFMDefinition("void glDisableVertexAttribArray(GLuint index)")
    void DisableVertexAttribArray(int index);

    @FFMDefinition("void glEnableVertexAttribArray(GLuint index)")
    void EnableVertexAttribArray(int index);

    @FFMDefinition("void glGetActiveAttrib(GLuint program, GLuint index, GLsizei bufSize, GLsizei* length, GLint* size, GLenum* type, GLchar* name)")
    void GetActiveAttrib(int program, int index, int bufSize, @FFMNullable MemorySegment length, @FFMNullable MemorySegment size, @FFMNullable MemorySegment type, @FFMNullable MemorySegment name);

    @FFMDefinition("void glGetActiveUniform(GLuint program, GLuint index, GLsizei bufSize, GLsizei* length, GLint* size, GLenum* type, GLchar* name)")
    void GetActiveUniform(int program, int index, int bufSize, @FFMNullable MemorySegment length, @FFMNullable MemorySegment size, @FFMNullable MemorySegment type, @FFMNullable MemorySegment name);

    @FFMDefinition("void glGetAttachedShaders(GLuint program, GLsizei maxCount, GLsizei* count, GLuint* shaders)")
    void GetAttachedShaders(int program, int maxCount, @FFMNullable MemorySegment count, @FFMNullable MemorySegment shaders);

    @FFMDefinition("GLint glGetAttribLocation(GLuint program, const GLchar* name)")
    int GetAttribLocation(int program, @FFMNullable MemorySegment name);

    @FFMDefinition("void glGetProgramiv(GLuint program, GLenum pname, GLint* params)")
    void GetProgramiv(int program, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetProgramInfoLog(GLuint program, GLsizei bufSize, GLsizei* length, GLchar* infoLog)")
    void GetProgramInfoLog(int program, int bufSize, @FFMNullable MemorySegment length, @FFMNullable MemorySegment infoLog);

    @FFMDefinition("void glGetShaderiv(GLuint shader, GLenum pname, GLint* params)")
    void GetShaderiv(int shader, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetShaderInfoLog(GLuint shader, GLsizei bufSize, GLsizei* length, GLchar* infoLog)")
    void GetShaderInfoLog(int shader, int bufSize, @FFMNullable MemorySegment length, @FFMNullable MemorySegment infoLog);

    @FFMDefinition("void glGetShaderSource(GLuint shader, GLsizei bufSize, GLsizei* length, GLchar* source)")
    void GetShaderSource(int shader, int bufSize, @FFMNullable MemorySegment length, @FFMNullable MemorySegment source);

    @FFMDefinition("GLint glGetUniformLocation(GLuint program, const GLchar* name)")
    int GetUniformLocation(int program, @FFMNullable MemorySegment name);

    @FFMDefinition("void glGetUniformfv(GLuint program, GLint location, GLfloat* params)")
    void GetUniformfv(int program, int location, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetUniformiv(GLuint program, GLint location, GLint* params)")
    void GetUniformiv(int program, int location, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetVertexAttribdv(GLuint index, GLenum pname, GLdouble* params)")
    void GetVertexAttribdv(int index, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetVertexAttribfv(GLuint index, GLenum pname, GLfloat* params)")
    void GetVertexAttribfv(int index, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetVertexAttribiv(GLuint index, GLenum pname, GLint* params)")
    void GetVertexAttribiv(int index, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetVertexAttribPointerv(GLuint index, GLenum pname, void** pointer)")
    void GetVertexAttribPointerv(int index, int pname, @FFMNullable MemorySegment pointer);

    @FFMDefinition("GLboolean glIsProgram(GLuint program)")
    boolean IsProgram(int program);

    @FFMDefinition("GLboolean glIsShader(GLuint shader)")
    boolean IsShader(int shader);

    @FFMDefinition("void glLinkProgram(GLuint program)")
    void LinkProgram(int program);

    @FFMDefinition("void glShaderSource(GLuint shader, GLsizei count, const GLchar* const * string, const GLint* length)")
    void ShaderSource(int shader, int count, @FFMNullable MemorySegment string, @FFMNullable MemorySegment length);

    @FFMDefinition("void glUseProgram(GLuint program)")
    void UseProgram(int program);

    @FFMDefinition("void glUniform1f(GLint location, GLfloat v0)")
    void Uniform1f(int location, float v0);

    @FFMDefinition("void glUniform2f(GLint location, GLfloat v0, GLfloat v1)")
    void Uniform2f(int location, float v0, float v1);

    @FFMDefinition("void glUniform3f(GLint location, GLfloat v0, GLfloat v1, GLfloat v2)")
    void Uniform3f(int location, float v0, float v1, float v2);

    @FFMDefinition("void glUniform4f(GLint location, GLfloat v0, GLfloat v1, GLfloat v2, GLfloat v3)")
    void Uniform4f(int location, float v0, float v1, float v2, float v3);

    @FFMDefinition("void glUniform1i(GLint location, GLint v0)")
    void Uniform1i(int location, int v0);

    @FFMDefinition("void glUniform2i(GLint location, GLint v0, GLint v1)")
    void Uniform2i(int location, int v0, int v1);

    @FFMDefinition("void glUniform3i(GLint location, GLint v0, GLint v1, GLint v2)")
    void Uniform3i(int location, int v0, int v1, int v2);

    @FFMDefinition("void glUniform4i(GLint location, GLint v0, GLint v1, GLint v2, GLint v3)")
    void Uniform4i(int location, int v0, int v1, int v2, int v3);

    @FFMDefinition("void glUniform1fv(GLint location, GLsizei count, const GLfloat* value)")
    void Uniform1fv(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform2fv(GLint location, GLsizei count, const GLfloat* value)")
    void Uniform2fv(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform3fv(GLint location, GLsizei count, const GLfloat* value)")
    void Uniform3fv(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform4fv(GLint location, GLsizei count, const GLfloat* value)")
    void Uniform4fv(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform1iv(GLint location, GLsizei count, const GLint* value)")
    void Uniform1iv(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform2iv(GLint location, GLsizei count, const GLint* value)")
    void Uniform2iv(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform3iv(GLint location, GLsizei count, const GLint* value)")
    void Uniform3iv(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform4iv(GLint location, GLsizei count, const GLint* value)")
    void Uniform4iv(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniformMatrix2fv(GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void UniformMatrix2fv(int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniformMatrix3fv(GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void UniformMatrix3fv(int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniformMatrix4fv(GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void UniformMatrix4fv(int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glValidateProgram(GLuint program)")
    void ValidateProgram(int program);

    @FFMDefinition("void glVertexAttrib1d(GLuint index, GLdouble x)")
    void VertexAttrib1d(int index, double x);

    @FFMDefinition("void glVertexAttrib1dv(GLuint index, const GLdouble* v)")
    void VertexAttrib1dv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib1f(GLuint index, GLfloat x)")
    void VertexAttrib1f(int index, float x);

    @FFMDefinition("void glVertexAttrib1fv(GLuint index, const GLfloat* v)")
    void VertexAttrib1fv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib1s(GLuint index, GLshort x)")
    void VertexAttrib1s(int index, short x);

    @FFMDefinition("void glVertexAttrib1sv(GLuint index, const GLshort* v)")
    void VertexAttrib1sv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib2d(GLuint index, GLdouble x, GLdouble y)")
    void VertexAttrib2d(int index, double x, double y);

    @FFMDefinition("void glVertexAttrib2dv(GLuint index, const GLdouble* v)")
    void VertexAttrib2dv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib2f(GLuint index, GLfloat x, GLfloat y)")
    void VertexAttrib2f(int index, float x, float y);

    @FFMDefinition("void glVertexAttrib2fv(GLuint index, const GLfloat* v)")
    void VertexAttrib2fv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib2s(GLuint index, GLshort x, GLshort y)")
    void VertexAttrib2s(int index, short x, short y);

    @FFMDefinition("void glVertexAttrib2sv(GLuint index, const GLshort* v)")
    void VertexAttrib2sv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib3d(GLuint index, GLdouble x, GLdouble y, GLdouble z)")
    void VertexAttrib3d(int index, double x, double y, double z);

    @FFMDefinition("void glVertexAttrib3dv(GLuint index, const GLdouble* v)")
    void VertexAttrib3dv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib3f(GLuint index, GLfloat x, GLfloat y, GLfloat z)")
    void VertexAttrib3f(int index, float x, float y, float z);

    @FFMDefinition("void glVertexAttrib3fv(GLuint index, const GLfloat* v)")
    void VertexAttrib3fv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib3s(GLuint index, GLshort x, GLshort y, GLshort z)")
    void VertexAttrib3s(int index, short x, short y, short z);

    @FFMDefinition("void glVertexAttrib3sv(GLuint index, const GLshort* v)")
    void VertexAttrib3sv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4Nbv(GLuint index, const GLbyte* v)")
    void VertexAttrib4Nbv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4Niv(GLuint index, const GLint* v)")
    void VertexAttrib4Niv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4Nsv(GLuint index, const GLshort* v)")
    void VertexAttrib4Nsv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4Nub(GLuint index, GLubyte x, GLubyte y, GLubyte z, GLubyte w)")
    void VertexAttrib4Nub(int index, byte x, byte y, byte z, byte w);

    @FFMDefinition("void glVertexAttrib4Nubv(GLuint index, const GLubyte* v)")
    void VertexAttrib4Nubv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4Nuiv(GLuint index, const GLuint* v)")
    void VertexAttrib4Nuiv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4Nusv(GLuint index, const GLushort* v)")
    void VertexAttrib4Nusv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4bv(GLuint index, const GLbyte* v)")
    void VertexAttrib4bv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4d(GLuint index, GLdouble x, GLdouble y, GLdouble z, GLdouble w)")
    void VertexAttrib4d(int index, double x, double y, double z, double w);

    @FFMDefinition("void glVertexAttrib4dv(GLuint index, const GLdouble* v)")
    void VertexAttrib4dv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4f(GLuint index, GLfloat x, GLfloat y, GLfloat z, GLfloat w)")
    void VertexAttrib4f(int index, float x, float y, float z, float w);

    @FFMDefinition("void glVertexAttrib4fv(GLuint index, const GLfloat* v)")
    void VertexAttrib4fv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4iv(GLuint index, const GLint* v)")
    void VertexAttrib4iv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4s(GLuint index, GLshort x, GLshort y, GLshort z, GLshort w)")
    void VertexAttrib4s(int index, short x, short y, short z, short w);

    @FFMDefinition("void glVertexAttrib4sv(GLuint index, const GLshort* v)")
    void VertexAttrib4sv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4ubv(GLuint index, const GLubyte* v)")
    void VertexAttrib4ubv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4uiv(GLuint index, const GLuint* v)")
    void VertexAttrib4uiv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4usv(GLuint index, const GLushort* v)")
    void VertexAttrib4usv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribPointer(GLuint index, GLint size, GLenum type, GLboolean normalized, GLsizei stride, const void* pointer)")
    void VertexAttribPointer(int index, int size, int type, boolean normalized, int stride, @FFMNullable MemorySegment pointer);

}
