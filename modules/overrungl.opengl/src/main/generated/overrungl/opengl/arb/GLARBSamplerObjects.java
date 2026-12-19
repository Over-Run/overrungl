// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_sampler_objects`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBSamplerObjects {
    public static final int GL_SAMPLER_BINDING = 0x8919;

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

}
