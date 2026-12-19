// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_paletted_texture`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTPalettedTexture {
    public static final int GL_COLOR_INDEX1_EXT = 0x80E2;
    public static final int GL_COLOR_INDEX2_EXT = 0x80E3;
    public static final int GL_COLOR_INDEX4_EXT = 0x80E4;
    public static final int GL_COLOR_INDEX8_EXT = 0x80E5;
    public static final int GL_COLOR_INDEX12_EXT = 0x80E6;
    public static final int GL_COLOR_INDEX16_EXT = 0x80E7;
    public static final int GL_TEXTURE_INDEX_SIZE_EXT = 0x80ED;

    @FFMDefinition("void glColorTableEXT(GLenum target, GLenum internalFormat, GLsizei width, GLenum format, GLenum type, const void* table)")
    void ColorTableEXT(int target, int internalFormat, int width, int format, int type, @FFMNullable MemorySegment table);

    @FFMDefinition("void glGetColorTableEXT(GLenum target, GLenum format, GLenum type, void* data)")
    void GetColorTableEXT(int target, int format, int type, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetColorTableParameterivEXT(GLenum target, GLenum pname, GLint* params)")
    void GetColorTableParameterivEXT(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetColorTableParameterfvEXT(GLenum target, GLenum pname, GLfloat* params)")
    void GetColorTableParameterfvEXT(int target, int pname, @FFMNullable MemorySegment params);

}
