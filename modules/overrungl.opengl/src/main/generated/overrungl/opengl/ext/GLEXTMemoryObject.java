// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_memory_object`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTMemoryObject {
    public static final int GL_TEXTURE_TILING_EXT = 0x9580;
    public static final int GL_DEDICATED_MEMORY_OBJECT_EXT = 0x9581;
    public static final int GL_PROTECTED_MEMORY_OBJECT_EXT = 0x959B;
    public static final int GL_NUM_TILING_TYPES_EXT = 0x9582;
    public static final int GL_TILING_TYPES_EXT = 0x9583;
    public static final int GL_OPTIMAL_TILING_EXT = 0x9584;
    public static final int GL_LINEAR_TILING_EXT = 0x9585;
    public static final int GL_NUM_DEVICE_UUIDS_EXT = 0x9596;
    public static final int GL_DEVICE_UUID_EXT = 0x9597;
    public static final int GL_DRIVER_UUID_EXT = 0x9598;
    public static final int GL_UUID_SIZE_EXT = 16;

    @FFMDefinition("void glGetUnsignedBytevEXT(GLenum pname, GLubyte* data)")
    void GetUnsignedBytevEXT(int pname, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetUnsignedBytei_vEXT(GLenum target, GLuint index, GLubyte* data)")
    void GetUnsignedBytei_vEXT(int target, int index, @FFMNullable MemorySegment data);

    @FFMDefinition("void glDeleteMemoryObjectsEXT(GLsizei n, const GLuint* memoryObjects)")
    void DeleteMemoryObjectsEXT(int n, @FFMNullable MemorySegment memoryObjects);

    @FFMDefinition("GLboolean glIsMemoryObjectEXT(GLuint memoryObject)")
    boolean IsMemoryObjectEXT(int memoryObject);

    @FFMDefinition("void glCreateMemoryObjectsEXT(GLsizei n, GLuint* memoryObjects)")
    void CreateMemoryObjectsEXT(int n, @FFMNullable MemorySegment memoryObjects);

    @FFMDefinition("void glMemoryObjectParameterivEXT(GLuint memoryObject, GLenum pname, const GLint* params)")
    void MemoryObjectParameterivEXT(int memoryObject, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetMemoryObjectParameterivEXT(GLuint memoryObject, GLenum pname, GLint* params)")
    void GetMemoryObjectParameterivEXT(int memoryObject, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glTexStorageMem2DEXT(GLenum target, GLsizei levels, GLenum internalFormat, GLsizei width, GLsizei height, GLuint memory, GLuint64 offset)")
    void TexStorageMem2DEXT(int target, int levels, int internalFormat, int width, int height, int memory, long offset);

    @FFMDefinition("void glTexStorageMem2DMultisampleEXT(GLenum target, GLsizei samples, GLenum internalFormat, GLsizei width, GLsizei height, GLboolean fixedSampleLocations, GLuint memory, GLuint64 offset)")
    void TexStorageMem2DMultisampleEXT(int target, int samples, int internalFormat, int width, int height, boolean fixedSampleLocations, int memory, long offset);

    @FFMDefinition("void glTexStorageMem3DEXT(GLenum target, GLsizei levels, GLenum internalFormat, GLsizei width, GLsizei height, GLsizei depth, GLuint memory, GLuint64 offset)")
    void TexStorageMem3DEXT(int target, int levels, int internalFormat, int width, int height, int depth, int memory, long offset);

    @FFMDefinition("void glTexStorageMem3DMultisampleEXT(GLenum target, GLsizei samples, GLenum internalFormat, GLsizei width, GLsizei height, GLsizei depth, GLboolean fixedSampleLocations, GLuint memory, GLuint64 offset)")
    void TexStorageMem3DMultisampleEXT(int target, int samples, int internalFormat, int width, int height, int depth, boolean fixedSampleLocations, int memory, long offset);

    @FFMDefinition("void glBufferStorageMemEXT(GLenum target, GLsizeiptr size, GLuint memory, GLuint64 offset)")
    void BufferStorageMemEXT(int target, long size, int memory, long offset);

    @FFMDefinition("void glTextureStorageMem2DEXT(GLuint texture, GLsizei levels, GLenum internalFormat, GLsizei width, GLsizei height, GLuint memory, GLuint64 offset)")
    void TextureStorageMem2DEXT(int texture, int levels, int internalFormat, int width, int height, int memory, long offset);

    @FFMDefinition("void glTextureStorageMem2DMultisampleEXT(GLuint texture, GLsizei samples, GLenum internalFormat, GLsizei width, GLsizei height, GLboolean fixedSampleLocations, GLuint memory, GLuint64 offset)")
    void TextureStorageMem2DMultisampleEXT(int texture, int samples, int internalFormat, int width, int height, boolean fixedSampleLocations, int memory, long offset);

    @FFMDefinition("void glTextureStorageMem3DEXT(GLuint texture, GLsizei levels, GLenum internalFormat, GLsizei width, GLsizei height, GLsizei depth, GLuint memory, GLuint64 offset)")
    void TextureStorageMem3DEXT(int texture, int levels, int internalFormat, int width, int height, int depth, int memory, long offset);

    @FFMDefinition("void glTextureStorageMem3DMultisampleEXT(GLuint texture, GLsizei samples, GLenum internalFormat, GLsizei width, GLsizei height, GLsizei depth, GLboolean fixedSampleLocations, GLuint memory, GLuint64 offset)")
    void TextureStorageMem3DMultisampleEXT(int texture, int samples, int internalFormat, int width, int height, int depth, boolean fixedSampleLocations, int memory, long offset);

    @FFMDefinition("void glNamedBufferStorageMemEXT(GLuint buffer, GLsizeiptr size, GLuint memory, GLuint64 offset)")
    void NamedBufferStorageMemEXT(int buffer, long size, int memory, long offset);

    @FFMDefinition("void glTexStorageMem1DEXT(GLenum target, GLsizei levels, GLenum internalFormat, GLsizei width, GLuint memory, GLuint64 offset)")
    void TexStorageMem1DEXT(int target, int levels, int internalFormat, int width, int memory, long offset);

    @FFMDefinition("void glTextureStorageMem1DEXT(GLuint texture, GLsizei levels, GLenum internalFormat, GLsizei width, GLuint memory, GLuint64 offset)")
    void TextureStorageMem1DEXT(int texture, int levels, int internalFormat, int width, int memory, long offset);

}
