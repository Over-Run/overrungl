// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_semaphore`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTSemaphore {
    public static final int GL_NUM_DEVICE_UUIDS_EXT = 0x9596;
    public static final int GL_DEVICE_UUID_EXT = 0x9597;
    public static final int GL_DRIVER_UUID_EXT = 0x9598;
    public static final int GL_UUID_SIZE_EXT = 16;
    public static final int GL_LAYOUT_GENERAL_EXT = 0x958D;
    public static final int GL_LAYOUT_COLOR_ATTACHMENT_EXT = 0x958E;
    public static final int GL_LAYOUT_DEPTH_STENCIL_ATTACHMENT_EXT = 0x958F;
    public static final int GL_LAYOUT_DEPTH_STENCIL_READ_ONLY_EXT = 0x9590;
    public static final int GL_LAYOUT_SHADER_READ_ONLY_EXT = 0x9591;
    public static final int GL_LAYOUT_TRANSFER_SRC_EXT = 0x9592;
    public static final int GL_LAYOUT_TRANSFER_DST_EXT = 0x9593;
    public static final int GL_LAYOUT_DEPTH_READ_ONLY_STENCIL_ATTACHMENT_EXT = 0x9530;
    public static final int GL_LAYOUT_DEPTH_ATTACHMENT_STENCIL_READ_ONLY_EXT = 0x9531;

    @FFMDefinition("void glGetUnsignedBytevEXT(GLenum pname, GLubyte* data)")
    void GetUnsignedBytevEXT(int pname, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetUnsignedBytei_vEXT(GLenum target, GLuint index, GLubyte* data)")
    void GetUnsignedBytei_vEXT(int target, int index, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGenSemaphoresEXT(GLsizei n, GLuint* semaphores)")
    void GenSemaphoresEXT(int n, @FFMNullable MemorySegment semaphores);

    @FFMDefinition("void glDeleteSemaphoresEXT(GLsizei n, const GLuint* semaphores)")
    void DeleteSemaphoresEXT(int n, @FFMNullable MemorySegment semaphores);

    @FFMDefinition("GLboolean glIsSemaphoreEXT(GLuint semaphore)")
    boolean IsSemaphoreEXT(int semaphore);

    @FFMDefinition("void glSemaphoreParameterui64vEXT(GLuint semaphore, GLenum pname, const GLuint64* params)")
    void SemaphoreParameterui64vEXT(int semaphore, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetSemaphoreParameterui64vEXT(GLuint semaphore, GLenum pname, GLuint64* params)")
    void GetSemaphoreParameterui64vEXT(int semaphore, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glWaitSemaphoreEXT(GLuint semaphore, GLuint numBufferBarriers, const GLuint* buffers, GLuint numTextureBarriers, const GLuint* textures, const GLenum* srcLayouts)")
    void WaitSemaphoreEXT(int semaphore, int numBufferBarriers, @FFMNullable MemorySegment buffers, int numTextureBarriers, @FFMNullable MemorySegment textures, @FFMNullable MemorySegment srcLayouts);

    @FFMDefinition("void glSignalSemaphoreEXT(GLuint semaphore, GLuint numBufferBarriers, const GLuint* buffers, GLuint numTextureBarriers, const GLuint* textures, const GLenum* dstLayouts)")
    void SignalSemaphoreEXT(int semaphore, int numBufferBarriers, @FFMNullable MemorySegment buffers, int numTextureBarriers, @FFMNullable MemorySegment textures, @FFMNullable MemorySegment dstLayouts);

}
