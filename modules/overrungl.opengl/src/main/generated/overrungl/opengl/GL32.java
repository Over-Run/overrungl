// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import static overrungl.internal.RuntimeHelper.*;
/// Constants and functions of OpenGL 3.2.
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GL32 extends GL31 {
    public static final int GL_CONTEXT_CORE_PROFILE_BIT = 0x00000001;
    public static final int GL_CONTEXT_COMPATIBILITY_PROFILE_BIT = 0x00000002;
    public static final int GL_LINES_ADJACENCY = 0x000A;
    public static final int GL_LINE_STRIP_ADJACENCY = 0x000B;
    public static final int GL_TRIANGLES_ADJACENCY = 0x000C;
    public static final int GL_TRIANGLE_STRIP_ADJACENCY = 0x000D;
    public static final int GL_PROGRAM_POINT_SIZE = 0x8642;
    public static final int GL_MAX_GEOMETRY_TEXTURE_IMAGE_UNITS = 0x8C29;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_LAYERED = 0x8DA7;
    public static final int GL_FRAMEBUFFER_INCOMPLETE_LAYER_TARGETS = 0x8DA8;
    public static final int GL_GEOMETRY_SHADER = 0x8DD9;
    public static final int GL_GEOMETRY_VERTICES_OUT = 0x8916;
    public static final int GL_GEOMETRY_INPUT_TYPE = 0x8917;
    public static final int GL_GEOMETRY_OUTPUT_TYPE = 0x8918;
    public static final int GL_MAX_GEOMETRY_UNIFORM_COMPONENTS = 0x8DDF;
    public static final int GL_MAX_GEOMETRY_OUTPUT_VERTICES = 0x8DE0;
    public static final int GL_MAX_GEOMETRY_TOTAL_OUTPUT_COMPONENTS = 0x8DE1;
    public static final int GL_MAX_VERTEX_OUTPUT_COMPONENTS = 0x9122;
    public static final int GL_MAX_GEOMETRY_INPUT_COMPONENTS = 0x9123;
    public static final int GL_MAX_GEOMETRY_OUTPUT_COMPONENTS = 0x9124;
    public static final int GL_MAX_FRAGMENT_INPUT_COMPONENTS = 0x9125;
    public static final int GL_CONTEXT_PROFILE_MASK = 0x9126;
    public static final int GL_DEPTH_CLAMP = 0x864F;
    public static final int GL_QUADS_FOLLOW_PROVOKING_VERTEX_CONVENTION = 0x8E4C;
    public static final int GL_FIRST_VERTEX_CONVENTION = 0x8E4D;
    public static final int GL_LAST_VERTEX_CONVENTION = 0x8E4E;
    public static final int GL_PROVOKING_VERTEX = 0x8E4F;
    public static final int GL_TEXTURE_CUBE_MAP_SEAMLESS = 0x884F;
    public static final int GL_MAX_SERVER_WAIT_TIMEOUT = 0x9111;
    public static final int GL_OBJECT_TYPE = 0x9112;
    public static final int GL_SYNC_CONDITION = 0x9113;
    public static final int GL_SYNC_STATUS = 0x9114;
    public static final int GL_SYNC_FLAGS = 0x9115;
    public static final int GL_SYNC_FENCE = 0x9116;
    public static final int GL_SYNC_GPU_COMMANDS_COMPLETE = 0x9117;
    public static final int GL_UNSIGNALED = 0x9118;
    public static final int GL_SIGNALED = 0x9119;
    public static final int GL_ALREADY_SIGNALED = 0x911A;
    public static final int GL_TIMEOUT_EXPIRED = 0x911B;
    public static final int GL_CONDITION_SATISFIED = 0x911C;
    public static final int GL_WAIT_FAILED = 0x911D;
    public static final long GL_TIMEOUT_IGNORED = 0xFFFFFFFFFFFFFFFFL;
    public static final int GL_SYNC_FLUSH_COMMANDS_BIT = 0x00000001;
    public static final int GL_SAMPLE_POSITION = 0x8E50;
    public static final int GL_SAMPLE_MASK = 0x8E51;
    public static final int GL_SAMPLE_MASK_VALUE = 0x8E52;
    public static final int GL_MAX_SAMPLE_MASK_WORDS = 0x8E59;
    public static final int GL_TEXTURE_2D_MULTISAMPLE = 0x9100;
    public static final int GL_PROXY_TEXTURE_2D_MULTISAMPLE = 0x9101;
    public static final int GL_TEXTURE_2D_MULTISAMPLE_ARRAY = 0x9102;
    public static final int GL_PROXY_TEXTURE_2D_MULTISAMPLE_ARRAY = 0x9103;
    public static final int GL_TEXTURE_BINDING_2D_MULTISAMPLE = 0x9104;
    public static final int GL_TEXTURE_BINDING_2D_MULTISAMPLE_ARRAY = 0x9105;
    public static final int GL_TEXTURE_SAMPLES = 0x9106;
    public static final int GL_TEXTURE_FIXED_SAMPLE_LOCATIONS = 0x9107;
    public static final int GL_SAMPLER_2D_MULTISAMPLE = 0x9108;
    public static final int GL_INT_SAMPLER_2D_MULTISAMPLE = 0x9109;
    public static final int GL_UNSIGNED_INT_SAMPLER_2D_MULTISAMPLE = 0x910A;
    public static final int GL_SAMPLER_2D_MULTISAMPLE_ARRAY = 0x910B;
    public static final int GL_INT_SAMPLER_2D_MULTISAMPLE_ARRAY = 0x910C;
    public static final int GL_UNSIGNED_INT_SAMPLER_2D_MULTISAMPLE_ARRAY = 0x910D;
    public static final int GL_MAX_COLOR_TEXTURE_SAMPLES = 0x910E;
    public static final int GL_MAX_DEPTH_TEXTURE_SAMPLES = 0x910F;
    public static final int GL_MAX_INTEGER_SAMPLES = 0x9110;

    @FFMDefinition("void glDrawElementsBaseVertex(GLenum mode, GLsizei count, GLenum type, const void* indices, GLint basevertex)")
    void DrawElementsBaseVertex(int mode, int count, int type, @FFMNullable MemorySegment indices, int basevertex);

    @FFMDefinition("void glDrawRangeElementsBaseVertex(GLenum mode, GLuint start, GLuint end, GLsizei count, GLenum type, const void* indices, GLint basevertex)")
    void DrawRangeElementsBaseVertex(int mode, int start, int end, int count, int type, @FFMNullable MemorySegment indices, int basevertex);

    @FFMDefinition("void glDrawElementsInstancedBaseVertex(GLenum mode, GLsizei count, GLenum type, const void* indices, GLsizei instancecount, GLint basevertex)")
    void DrawElementsInstancedBaseVertex(int mode, int count, int type, @FFMNullable MemorySegment indices, int instancecount, int basevertex);

    @FFMDefinition("void glMultiDrawElementsBaseVertex(GLenum mode, const GLsizei* count, GLenum type, const void* const * indices, GLsizei drawcount, const GLint* basevertex)")
    void MultiDrawElementsBaseVertex(int mode, @FFMNullable MemorySegment count, int type, @FFMNullable MemorySegment indices, int drawcount, @FFMNullable MemorySegment basevertex);

    @FFMDefinition("void glProvokingVertex(GLenum mode)")
    void ProvokingVertex(int mode);

    @FFMDefinition("GLsync glFenceSync(GLenum condition, GLbitfield flags)")
    MemorySegment FenceSync(int condition, int flags);

    @FFMDefinition("GLboolean glIsSync(GLsync sync)")
    boolean IsSync(@FFMNullable MemorySegment sync);

    @FFMDefinition("void glDeleteSync(GLsync sync)")
    void DeleteSync(@FFMNullable MemorySegment sync);

    @FFMDefinition("GLenum glClientWaitSync(GLsync sync, GLbitfield flags, GLuint64 timeout)")
    int ClientWaitSync(@FFMNullable MemorySegment sync, int flags, long timeout);

    @FFMDefinition("void glWaitSync(GLsync sync, GLbitfield flags, GLuint64 timeout)")
    void WaitSync(@FFMNullable MemorySegment sync, int flags, long timeout);

    @FFMDefinition("void glGetInteger64v(GLenum pname, GLint64* data)")
    void GetInteger64v(int pname, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetSynciv(GLsync sync, GLenum pname, GLsizei count, GLsizei* length, GLint* values)")
    void GetSynciv(@FFMNullable MemorySegment sync, int pname, int count, @FFMNullable MemorySegment length, @FFMNullable MemorySegment values);

    @FFMDefinition("void glGetInteger64i_v(GLenum target, GLuint index, GLint64* data)")
    void GetInteger64i_v(int target, int index, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetBufferParameteri64v(GLenum target, GLenum pname, GLint64* params)")
    void GetBufferParameteri64v(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glFramebufferTexture(GLenum target, GLenum attachment, GLuint texture, GLint level)")
    void FramebufferTexture(int target, int attachment, int texture, int level);

    @FFMDefinition("void glTexImage2DMultisample(GLenum target, GLsizei samples, GLenum internalformat, GLsizei width, GLsizei height, GLboolean fixedsamplelocations)")
    void TexImage2DMultisample(int target, int samples, int internalformat, int width, int height, boolean fixedsamplelocations);

    @FFMDefinition("void glTexImage3DMultisample(GLenum target, GLsizei samples, GLenum internalformat, GLsizei width, GLsizei height, GLsizei depth, GLboolean fixedsamplelocations)")
    void TexImage3DMultisample(int target, int samples, int internalformat, int width, int height, int depth, boolean fixedsamplelocations);

    @FFMDefinition("void glGetMultisamplefv(GLenum pname, GLuint index, GLfloat* val)")
    void GetMultisamplefv(int pname, int index, @FFMNullable MemorySegment val);

    @FFMDefinition("void glSampleMaski(GLuint maskNumber, GLbitfield mask)")
    void SampleMaski(int maskNumber, int mask);

}
