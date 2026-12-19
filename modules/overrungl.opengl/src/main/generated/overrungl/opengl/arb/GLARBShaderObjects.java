// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_shader_objects`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBShaderObjects {
    public static final int GL_PROGRAM_OBJECT_ARB = 0x8B40;
    public static final int GL_SHADER_OBJECT_ARB = 0x8B48;
    public static final int GL_OBJECT_TYPE_ARB = 0x8B4E;
    public static final int GL_OBJECT_SUBTYPE_ARB = 0x8B4F;
    public static final int GL_FLOAT_VEC2_ARB = 0x8B50;
    public static final int GL_FLOAT_VEC3_ARB = 0x8B51;
    public static final int GL_FLOAT_VEC4_ARB = 0x8B52;
    public static final int GL_INT_VEC2_ARB = 0x8B53;
    public static final int GL_INT_VEC3_ARB = 0x8B54;
    public static final int GL_INT_VEC4_ARB = 0x8B55;
    public static final int GL_BOOL_ARB = 0x8B56;
    public static final int GL_BOOL_VEC2_ARB = 0x8B57;
    public static final int GL_BOOL_VEC3_ARB = 0x8B58;
    public static final int GL_BOOL_VEC4_ARB = 0x8B59;
    public static final int GL_FLOAT_MAT2_ARB = 0x8B5A;
    public static final int GL_FLOAT_MAT3_ARB = 0x8B5B;
    public static final int GL_FLOAT_MAT4_ARB = 0x8B5C;
    public static final int GL_SAMPLER_1D_ARB = 0x8B5D;
    public static final int GL_SAMPLER_2D_ARB = 0x8B5E;
    public static final int GL_SAMPLER_3D_ARB = 0x8B5F;
    public static final int GL_SAMPLER_CUBE_ARB = 0x8B60;
    public static final int GL_SAMPLER_1D_SHADOW_ARB = 0x8B61;
    public static final int GL_SAMPLER_2D_SHADOW_ARB = 0x8B62;
    public static final int GL_SAMPLER_2D_RECT_ARB = 0x8B63;
    public static final int GL_SAMPLER_2D_RECT_SHADOW_ARB = 0x8B64;
    public static final int GL_OBJECT_DELETE_STATUS_ARB = 0x8B80;
    public static final int GL_OBJECT_COMPILE_STATUS_ARB = 0x8B81;
    public static final int GL_OBJECT_LINK_STATUS_ARB = 0x8B82;
    public static final int GL_OBJECT_VALIDATE_STATUS_ARB = 0x8B83;
    public static final int GL_OBJECT_INFO_LOG_LENGTH_ARB = 0x8B84;
    public static final int GL_OBJECT_ATTACHED_OBJECTS_ARB = 0x8B85;
    public static final int GL_OBJECT_ACTIVE_UNIFORMS_ARB = 0x8B86;
    public static final int GL_OBJECT_ACTIVE_UNIFORM_MAX_LENGTH_ARB = 0x8B87;
    public static final int GL_OBJECT_SHADER_SOURCE_LENGTH_ARB = 0x8B88;

    @FFMDefinition("void glDeleteObjectARB(GLhandleARB obj)")
    void DeleteObjectARB(int obj);

    @FFMDefinition("GLhandleARB glGetHandleARB(GLenum pname)")
    int GetHandleARB(int pname);

    @FFMDefinition("void glDetachObjectARB(GLhandleARB containerObj, GLhandleARB attachedObj)")
    void DetachObjectARB(int containerObj, int attachedObj);

    @FFMDefinition("GLhandleARB glCreateShaderObjectARB(GLenum shaderType)")
    int CreateShaderObjectARB(int shaderType);

    @FFMDefinition("void glShaderSourceARB(GLhandleARB shaderObj, GLsizei count, const GLcharARB** string, const GLint* length)")
    void ShaderSourceARB(int shaderObj, int count, @FFMNullable MemorySegment string, @FFMNullable MemorySegment length);

    @FFMDefinition("void glCompileShaderARB(GLhandleARB shaderObj)")
    void CompileShaderARB(int shaderObj);

    @FFMDefinition("GLhandleARB glCreateProgramObjectARB()")
    int CreateProgramObjectARB();

    @FFMDefinition("void glAttachObjectARB(GLhandleARB containerObj, GLhandleARB obj)")
    void AttachObjectARB(int containerObj, int obj);

    @FFMDefinition("void glLinkProgramARB(GLhandleARB programObj)")
    void LinkProgramARB(int programObj);

    @FFMDefinition("void glUseProgramObjectARB(GLhandleARB programObj)")
    void UseProgramObjectARB(int programObj);

    @FFMDefinition("void glValidateProgramARB(GLhandleARB programObj)")
    void ValidateProgramARB(int programObj);

    @FFMDefinition("void glUniform1fARB(GLint location, GLfloat v0)")
    void Uniform1fARB(int location, float v0);

    @FFMDefinition("void glUniform2fARB(GLint location, GLfloat v0, GLfloat v1)")
    void Uniform2fARB(int location, float v0, float v1);

    @FFMDefinition("void glUniform3fARB(GLint location, GLfloat v0, GLfloat v1, GLfloat v2)")
    void Uniform3fARB(int location, float v0, float v1, float v2);

    @FFMDefinition("void glUniform4fARB(GLint location, GLfloat v0, GLfloat v1, GLfloat v2, GLfloat v3)")
    void Uniform4fARB(int location, float v0, float v1, float v2, float v3);

    @FFMDefinition("void glUniform1iARB(GLint location, GLint v0)")
    void Uniform1iARB(int location, int v0);

    @FFMDefinition("void glUniform2iARB(GLint location, GLint v0, GLint v1)")
    void Uniform2iARB(int location, int v0, int v1);

    @FFMDefinition("void glUniform3iARB(GLint location, GLint v0, GLint v1, GLint v2)")
    void Uniform3iARB(int location, int v0, int v1, int v2);

    @FFMDefinition("void glUniform4iARB(GLint location, GLint v0, GLint v1, GLint v2, GLint v3)")
    void Uniform4iARB(int location, int v0, int v1, int v2, int v3);

    @FFMDefinition("void glUniform1fvARB(GLint location, GLsizei count, const GLfloat* value)")
    void Uniform1fvARB(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform2fvARB(GLint location, GLsizei count, const GLfloat* value)")
    void Uniform2fvARB(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform3fvARB(GLint location, GLsizei count, const GLfloat* value)")
    void Uniform3fvARB(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform4fvARB(GLint location, GLsizei count, const GLfloat* value)")
    void Uniform4fvARB(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform1ivARB(GLint location, GLsizei count, const GLint* value)")
    void Uniform1ivARB(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform2ivARB(GLint location, GLsizei count, const GLint* value)")
    void Uniform2ivARB(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform3ivARB(GLint location, GLsizei count, const GLint* value)")
    void Uniform3ivARB(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform4ivARB(GLint location, GLsizei count, const GLint* value)")
    void Uniform4ivARB(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniformMatrix2fvARB(GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void UniformMatrix2fvARB(int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniformMatrix3fvARB(GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void UniformMatrix3fvARB(int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniformMatrix4fvARB(GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void UniformMatrix4fvARB(int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glGetObjectParameterfvARB(GLhandleARB obj, GLenum pname, GLfloat* params)")
    void GetObjectParameterfvARB(int obj, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetObjectParameterivARB(GLhandleARB obj, GLenum pname, GLint* params)")
    void GetObjectParameterivARB(int obj, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetInfoLogARB(GLhandleARB obj, GLsizei maxLength, GLsizei* length, GLcharARB* infoLog)")
    void GetInfoLogARB(int obj, int maxLength, @FFMNullable MemorySegment length, @FFMNullable MemorySegment infoLog);

    @FFMDefinition("void glGetAttachedObjectsARB(GLhandleARB containerObj, GLsizei maxCount, GLsizei* count, GLhandleARB* obj)")
    void GetAttachedObjectsARB(int containerObj, int maxCount, @FFMNullable MemorySegment count, @FFMNullable MemorySegment obj);

    @FFMDefinition("GLint glGetUniformLocationARB(GLhandleARB programObj, const GLcharARB* name)")
    int GetUniformLocationARB(int programObj, @FFMNullable MemorySegment name);

    @FFMDefinition("void glGetActiveUniformARB(GLhandleARB programObj, GLuint index, GLsizei maxLength, GLsizei* length, GLint* size, GLenum* type, GLcharARB* name)")
    void GetActiveUniformARB(int programObj, int index, int maxLength, @FFMNullable MemorySegment length, @FFMNullable MemorySegment size, @FFMNullable MemorySegment type, @FFMNullable MemorySegment name);

    @FFMDefinition("void glGetUniformfvARB(GLhandleARB programObj, GLint location, GLfloat* params)")
    void GetUniformfvARB(int programObj, int location, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetUniformivARB(GLhandleARB programObj, GLint location, GLint* params)")
    void GetUniformivARB(int programObj, int location, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetShaderSourceARB(GLhandleARB obj, GLsizei maxLength, GLsizei* length, GLcharARB* source)")
    void GetShaderSourceARB(int obj, int maxLength, @FFMNullable MemorySegment length, @FFMNullable MemorySegment source);

}
