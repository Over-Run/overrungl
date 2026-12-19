// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import static overrungl.internal.RuntimeHelper.*;
/// Constants and functions of OpenGL 1.1.
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GL11 extends GL10 {
    public static final int GL_COLOR_LOGIC_OP = 0x0BF2;
    public static final int GL_POLYGON_OFFSET_UNITS = 0x2A00;
    public static final int GL_POLYGON_OFFSET_POINT = 0x2A01;
    public static final int GL_POLYGON_OFFSET_LINE = 0x2A02;
    public static final int GL_POLYGON_OFFSET_FILL = 0x8037;
    public static final int GL_POLYGON_OFFSET_FACTOR = 0x8038;
    public static final int GL_TEXTURE_BINDING_1D = 0x8068;
    public static final int GL_TEXTURE_BINDING_2D = 0x8069;
    public static final int GL_TEXTURE_INTERNAL_FORMAT = 0x1003;
    public static final int GL_TEXTURE_RED_SIZE = 0x805C;
    public static final int GL_TEXTURE_GREEN_SIZE = 0x805D;
    public static final int GL_TEXTURE_BLUE_SIZE = 0x805E;
    public static final int GL_TEXTURE_ALPHA_SIZE = 0x805F;
    public static final int GL_DOUBLE = 0x140A;
    public static final int GL_PROXY_TEXTURE_1D = 0x8063;
    public static final int GL_PROXY_TEXTURE_2D = 0x8064;
    public static final int GL_R3_G3_B2 = 0x2A10;
    public static final int GL_RGB4 = 0x804F;
    public static final int GL_RGB5 = 0x8050;
    public static final int GL_RGB8 = 0x8051;
    public static final int GL_RGB10 = 0x8052;
    public static final int GL_RGB12 = 0x8053;
    public static final int GL_RGB16 = 0x8054;
    public static final int GL_RGBA2 = 0x8055;
    public static final int GL_RGBA4 = 0x8056;
    public static final int GL_RGB5_A1 = 0x8057;
    public static final int GL_RGBA8 = 0x8058;
    public static final int GL_RGB10_A2 = 0x8059;
    public static final int GL_RGBA12 = 0x805A;
    public static final int GL_RGBA16 = 0x805B;

    @FFMDefinition("void glDrawArrays(GLenum mode, GLint first, GLsizei count)")
    void DrawArrays(int mode, int first, int count);

    @FFMDefinition("void glDrawElements(GLenum mode, GLsizei count, GLenum type, const void* indices)")
    void DrawElements(int mode, int count, int type, @FFMNullable MemorySegment indices);

    @FFMDefinition("void glPolygonOffset(GLfloat factor, GLfloat units)")
    void PolygonOffset(float factor, float units);

    @FFMDefinition("void glCopyTexImage1D(GLenum target, GLint level, GLenum internalformat, GLint x, GLint y, GLsizei width, GLint border)")
    void CopyTexImage1D(int target, int level, int internalformat, int x, int y, int width, int border);

    @FFMDefinition("void glCopyTexImage2D(GLenum target, GLint level, GLenum internalformat, GLint x, GLint y, GLsizei width, GLsizei height, GLint border)")
    void CopyTexImage2D(int target, int level, int internalformat, int x, int y, int width, int height, int border);

    @FFMDefinition("void glCopyTexSubImage1D(GLenum target, GLint level, GLint xoffset, GLint x, GLint y, GLsizei width)")
    void CopyTexSubImage1D(int target, int level, int xoffset, int x, int y, int width);

    @FFMDefinition("void glCopyTexSubImage2D(GLenum target, GLint level, GLint xoffset, GLint yoffset, GLint x, GLint y, GLsizei width, GLsizei height)")
    void CopyTexSubImage2D(int target, int level, int xoffset, int yoffset, int x, int y, int width, int height);

    @FFMDefinition("void glTexSubImage1D(GLenum target, GLint level, GLint xoffset, GLsizei width, GLenum format, GLenum type, const void* pixels)")
    void TexSubImage1D(int target, int level, int xoffset, int width, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glTexSubImage2D(GLenum target, GLint level, GLint xoffset, GLint yoffset, GLsizei width, GLsizei height, GLenum format, GLenum type, const void* pixels)")
    void TexSubImage2D(int target, int level, int xoffset, int yoffset, int width, int height, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glBindTexture(GLenum target, GLuint texture)")
    void BindTexture(int target, int texture);

    @FFMDefinition("void glDeleteTextures(GLsizei n, const GLuint* textures)")
    void DeleteTextures(int n, @FFMNullable MemorySegment textures);

    @FFMDefinition("void glGenTextures(GLsizei n, GLuint* textures)")
    void GenTextures(int n, @FFMNullable MemorySegment textures);

    @FFMDefinition("GLboolean glIsTexture(GLuint texture)")
    boolean IsTexture(int texture);

}
