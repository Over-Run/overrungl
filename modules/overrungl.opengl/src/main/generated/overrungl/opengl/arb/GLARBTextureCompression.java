// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_texture_compression`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBTextureCompression {
    public static final int GL_COMPRESSED_ALPHA_ARB = 0x84E9;
    public static final int GL_COMPRESSED_LUMINANCE_ARB = 0x84EA;
    public static final int GL_COMPRESSED_LUMINANCE_ALPHA_ARB = 0x84EB;
    public static final int GL_COMPRESSED_INTENSITY_ARB = 0x84EC;
    public static final int GL_COMPRESSED_RGB_ARB = 0x84ED;
    public static final int GL_COMPRESSED_RGBA_ARB = 0x84EE;
    public static final int GL_TEXTURE_COMPRESSION_HINT_ARB = 0x84EF;
    public static final int GL_TEXTURE_COMPRESSED_IMAGE_SIZE_ARB = 0x86A0;
    public static final int GL_TEXTURE_COMPRESSED_ARB = 0x86A1;
    public static final int GL_NUM_COMPRESSED_TEXTURE_FORMATS_ARB = 0x86A2;
    public static final int GL_COMPRESSED_TEXTURE_FORMATS_ARB = 0x86A3;

    @FFMDefinition("void glCompressedTexImage3DARB(GLenum target, GLint level, GLenum internalformat, GLsizei width, GLsizei height, GLsizei depth, GLint border, GLsizei imageSize, const void* data)")
    void CompressedTexImage3DARB(int target, int level, int internalformat, int width, int height, int depth, int border, int imageSize, @FFMNullable MemorySegment data);

    @FFMDefinition("void glCompressedTexImage2DARB(GLenum target, GLint level, GLenum internalformat, GLsizei width, GLsizei height, GLint border, GLsizei imageSize, const void* data)")
    void CompressedTexImage2DARB(int target, int level, int internalformat, int width, int height, int border, int imageSize, @FFMNullable MemorySegment data);

    @FFMDefinition("void glCompressedTexImage1DARB(GLenum target, GLint level, GLenum internalformat, GLsizei width, GLint border, GLsizei imageSize, const void* data)")
    void CompressedTexImage1DARB(int target, int level, int internalformat, int width, int border, int imageSize, @FFMNullable MemorySegment data);

    @FFMDefinition("void glCompressedTexSubImage3DARB(GLenum target, GLint level, GLint xoffset, GLint yoffset, GLint zoffset, GLsizei width, GLsizei height, GLsizei depth, GLenum format, GLsizei imageSize, const void* data)")
    void CompressedTexSubImage3DARB(int target, int level, int xoffset, int yoffset, int zoffset, int width, int height, int depth, int format, int imageSize, @FFMNullable MemorySegment data);

    @FFMDefinition("void glCompressedTexSubImage2DARB(GLenum target, GLint level, GLint xoffset, GLint yoffset, GLsizei width, GLsizei height, GLenum format, GLsizei imageSize, const void* data)")
    void CompressedTexSubImage2DARB(int target, int level, int xoffset, int yoffset, int width, int height, int format, int imageSize, @FFMNullable MemorySegment data);

    @FFMDefinition("void glCompressedTexSubImage1DARB(GLenum target, GLint level, GLint xoffset, GLsizei width, GLenum format, GLsizei imageSize, const void* data)")
    void CompressedTexSubImage1DARB(int target, int level, int xoffset, int width, int format, int imageSize, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetCompressedTexImageARB(GLenum target, GLint level, void* img)")
    void GetCompressedTexImageARB(int target, int level, @FFMNullable MemorySegment img);

}
