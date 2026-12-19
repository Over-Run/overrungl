// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import static overrungl.internal.RuntimeHelper.*;
/// Constants and functions of OpenGL 3.3.
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GL33 extends GL32 {
    public static final int GL_VERTEX_ATTRIB_ARRAY_DIVISOR = 0x88FE;
    public static final int GL_SRC1_COLOR = 0x88F9;
    public static final int GL_ONE_MINUS_SRC1_COLOR = 0x88FA;
    public static final int GL_ONE_MINUS_SRC1_ALPHA = 0x88FB;
    public static final int GL_MAX_DUAL_SOURCE_DRAW_BUFFERS = 0x88FC;
    public static final int GL_ANY_SAMPLES_PASSED = 0x8C2F;
    public static final int GL_SAMPLER_BINDING = 0x8919;
    public static final int GL_RGB10_A2UI = 0x906F;
    public static final int GL_TEXTURE_SWIZZLE_R = 0x8E42;
    public static final int GL_TEXTURE_SWIZZLE_G = 0x8E43;
    public static final int GL_TEXTURE_SWIZZLE_B = 0x8E44;
    public static final int GL_TEXTURE_SWIZZLE_A = 0x8E45;
    public static final int GL_TEXTURE_SWIZZLE_RGBA = 0x8E46;
    public static final int GL_TIME_ELAPSED = 0x88BF;
    public static final int GL_TIMESTAMP = 0x8E28;
    public static final int GL_INT_2_10_10_10_REV = 0x8D9F;

    @FFMDefinition("void glBindFragDataLocationIndexed(GLuint program, GLuint colorNumber, GLuint index, const GLchar* name)")
    void BindFragDataLocationIndexed(int program, int colorNumber, int index, @FFMNullable MemorySegment name);

    @FFMDefinition("GLint glGetFragDataIndex(GLuint program, const GLchar* name)")
    int GetFragDataIndex(int program, @FFMNullable MemorySegment name);

    @FFMDefinition("void glGenSamplers(GLsizei count, GLuint* samplers)")
    void GenSamplers(int count, @FFMNullable MemorySegment samplers);

    @FFMDefinition("void glDeleteSamplers(GLsizei count, const GLuint* samplers)")
    void DeleteSamplers(int count, @FFMNullable MemorySegment samplers);

    @FFMDefinition("GLboolean glIsSampler(GLuint sampler)")
    boolean IsSampler(int sampler);

    @FFMDefinition("void glBindSampler(GLuint unit, GLuint sampler)")
    void BindSampler(int unit, int sampler);

    @FFMDefinition("void glSamplerParameteri(GLuint sampler, GLenum pname, GLint param)")
    void SamplerParameteri(int sampler, int pname, int param);

    @FFMDefinition("void glSamplerParameteriv(GLuint sampler, GLenum pname, const GLint* param)")
    void SamplerParameteriv(int sampler, int pname, @FFMNullable MemorySegment param);

    @FFMDefinition("void glSamplerParameterf(GLuint sampler, GLenum pname, GLfloat param)")
    void SamplerParameterf(int sampler, int pname, float param);

    @FFMDefinition("void glSamplerParameterfv(GLuint sampler, GLenum pname, const GLfloat* param)")
    void SamplerParameterfv(int sampler, int pname, @FFMNullable MemorySegment param);

    @FFMDefinition("void glSamplerParameterIiv(GLuint sampler, GLenum pname, const GLint* param)")
    void SamplerParameterIiv(int sampler, int pname, @FFMNullable MemorySegment param);

    @FFMDefinition("void glSamplerParameterIuiv(GLuint sampler, GLenum pname, const GLuint* param)")
    void SamplerParameterIuiv(int sampler, int pname, @FFMNullable MemorySegment param);

    @FFMDefinition("void glGetSamplerParameteriv(GLuint sampler, GLenum pname, GLint* params)")
    void GetSamplerParameteriv(int sampler, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetSamplerParameterIiv(GLuint sampler, GLenum pname, GLint* params)")
    void GetSamplerParameterIiv(int sampler, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetSamplerParameterfv(GLuint sampler, GLenum pname, GLfloat* params)")
    void GetSamplerParameterfv(int sampler, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetSamplerParameterIuiv(GLuint sampler, GLenum pname, GLuint* params)")
    void GetSamplerParameterIuiv(int sampler, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glQueryCounter(GLuint id, GLenum target)")
    void QueryCounter(int id, int target);

    @FFMDefinition("void glGetQueryObjecti64v(GLuint id, GLenum pname, GLint64* params)")
    void GetQueryObjecti64v(int id, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetQueryObjectui64v(GLuint id, GLenum pname, GLuint64* params)")
    void GetQueryObjectui64v(int id, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glVertexAttribDivisor(GLuint index, GLuint divisor)")
    void VertexAttribDivisor(int index, int divisor);

    @FFMDefinition("void glVertexAttribP1ui(GLuint index, GLenum type, GLboolean normalized, GLuint value)")
    void VertexAttribP1ui(int index, int type, boolean normalized, int value);

    @FFMDefinition("void glVertexAttribP1uiv(GLuint index, GLenum type, GLboolean normalized, const GLuint* value)")
    void VertexAttribP1uiv(int index, int type, boolean normalized, @FFMNullable MemorySegment value);

    @FFMDefinition("void glVertexAttribP2ui(GLuint index, GLenum type, GLboolean normalized, GLuint value)")
    void VertexAttribP2ui(int index, int type, boolean normalized, int value);

    @FFMDefinition("void glVertexAttribP2uiv(GLuint index, GLenum type, GLboolean normalized, const GLuint* value)")
    void VertexAttribP2uiv(int index, int type, boolean normalized, @FFMNullable MemorySegment value);

    @FFMDefinition("void glVertexAttribP3ui(GLuint index, GLenum type, GLboolean normalized, GLuint value)")
    void VertexAttribP3ui(int index, int type, boolean normalized, int value);

    @FFMDefinition("void glVertexAttribP3uiv(GLuint index, GLenum type, GLboolean normalized, const GLuint* value)")
    void VertexAttribP3uiv(int index, int type, boolean normalized, @FFMNullable MemorySegment value);

    @FFMDefinition("void glVertexAttribP4ui(GLuint index, GLenum type, GLboolean normalized, GLuint value)")
    void VertexAttribP4ui(int index, int type, boolean normalized, int value);

    @FFMDefinition("void glVertexAttribP4uiv(GLuint index, GLenum type, GLboolean normalized, const GLuint* value)")
    void VertexAttribP4uiv(int index, int type, boolean normalized, @FFMNullable MemorySegment value);

}
