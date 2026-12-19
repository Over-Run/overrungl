// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import static overrungl.internal.RuntimeHelper.*;
/// Constants and functions of OpenGL 4.4.
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GL44 extends GL43 {
    public static final int GL_MAX_VERTEX_ATTRIB_STRIDE = 0x82E5;
    public static final int GL_PRIMITIVE_RESTART_FOR_PATCHES_SUPPORTED = 0x8221;
    public static final int GL_TEXTURE_BUFFER_BINDING = 0x8C2A;
    public static final int GL_MAP_PERSISTENT_BIT = 0x0040;
    public static final int GL_MAP_COHERENT_BIT = 0x0080;
    public static final int GL_DYNAMIC_STORAGE_BIT = 0x0100;
    public static final int GL_CLIENT_STORAGE_BIT = 0x0200;
    public static final int GL_CLIENT_MAPPED_BUFFER_BARRIER_BIT = 0x00004000;
    public static final int GL_BUFFER_IMMUTABLE_STORAGE = 0x821F;
    public static final int GL_BUFFER_STORAGE_FLAGS = 0x8220;
    public static final int GL_CLEAR_TEXTURE = 0x9365;
    public static final int GL_LOCATION_COMPONENT = 0x934A;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_INDEX = 0x934B;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_STRIDE = 0x934C;
    public static final int GL_QUERY_BUFFER = 0x9192;
    public static final int GL_QUERY_BUFFER_BARRIER_BIT = 0x00008000;
    public static final int GL_QUERY_BUFFER_BINDING = 0x9193;
    public static final int GL_QUERY_RESULT_NO_WAIT = 0x9194;
    public static final int GL_MIRROR_CLAMP_TO_EDGE = 0x8743;

    @FFMDefinition("void glBufferStorage(GLenum target, GLsizeiptr size, const void* data, GLbitfield flags)")
    void BufferStorage(int target, long size, @FFMNullable MemorySegment data, int flags);

    @FFMDefinition("void glClearTexImage(GLuint texture, GLint level, GLenum format, GLenum type, const void* data)")
    void ClearTexImage(int texture, int level, int format, int type, @FFMNullable MemorySegment data);

    @FFMDefinition("void glClearTexSubImage(GLuint texture, GLint level, GLint xoffset, GLint yoffset, GLint zoffset, GLsizei width, GLsizei height, GLsizei depth, GLenum format, GLenum type, const void* data)")
    void ClearTexSubImage(int texture, int level, int xoffset, int yoffset, int zoffset, int width, int height, int depth, int format, int type, @FFMNullable MemorySegment data);

    @FFMDefinition("void glBindBuffersBase(GLenum target, GLuint first, GLsizei count, const GLuint* buffers)")
    void BindBuffersBase(int target, int first, int count, @FFMNullable MemorySegment buffers);

    @FFMDefinition("void glBindBuffersRange(GLenum target, GLuint first, GLsizei count, const GLuint* buffers, const GLintptr* offsets, const GLsizeiptr* sizes)")
    void BindBuffersRange(int target, int first, int count, @FFMNullable MemorySegment buffers, @FFMNullable MemorySegment offsets, @FFMNullable MemorySegment sizes);

    @FFMDefinition("void glBindTextures(GLuint first, GLsizei count, const GLuint* textures)")
    void BindTextures(int first, int count, @FFMNullable MemorySegment textures);

    @FFMDefinition("void glBindSamplers(GLuint first, GLsizei count, const GLuint* samplers)")
    void BindSamplers(int first, int count, @FFMNullable MemorySegment samplers);

    @FFMDefinition("void glBindImageTextures(GLuint first, GLsizei count, const GLuint* textures)")
    void BindImageTextures(int first, int count, @FFMNullable MemorySegment textures);

    @FFMDefinition("void glBindVertexBuffers(GLuint first, GLsizei count, const GLuint* buffers, const GLintptr* offsets, const GLsizei* strides)")
    void BindVertexBuffers(int first, int count, @FFMNullable MemorySegment buffers, @FFMNullable MemorySegment offsets, @FFMNullable MemorySegment strides);

}
