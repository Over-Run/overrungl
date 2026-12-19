// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_texture_integer`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTTextureInteger {
    public static final int GL_RGBA32UI_EXT = 0x8D70;
    public static final int GL_RGB32UI_EXT = 0x8D71;
    public static final int GL_ALPHA32UI_EXT = 0x8D72;
    public static final int GL_INTENSITY32UI_EXT = 0x8D73;
    public static final int GL_LUMINANCE32UI_EXT = 0x8D74;
    public static final int GL_LUMINANCE_ALPHA32UI_EXT = 0x8D75;
    public static final int GL_RGBA16UI_EXT = 0x8D76;
    public static final int GL_RGB16UI_EXT = 0x8D77;
    public static final int GL_ALPHA16UI_EXT = 0x8D78;
    public static final int GL_INTENSITY16UI_EXT = 0x8D79;
    public static final int GL_LUMINANCE16UI_EXT = 0x8D7A;
    public static final int GL_LUMINANCE_ALPHA16UI_EXT = 0x8D7B;
    public static final int GL_RGBA8UI_EXT = 0x8D7C;
    public static final int GL_RGB8UI_EXT = 0x8D7D;
    public static final int GL_ALPHA8UI_EXT = 0x8D7E;
    public static final int GL_INTENSITY8UI_EXT = 0x8D7F;
    public static final int GL_LUMINANCE8UI_EXT = 0x8D80;
    public static final int GL_LUMINANCE_ALPHA8UI_EXT = 0x8D81;
    public static final int GL_RGBA32I_EXT = 0x8D82;
    public static final int GL_RGB32I_EXT = 0x8D83;
    public static final int GL_ALPHA32I_EXT = 0x8D84;
    public static final int GL_INTENSITY32I_EXT = 0x8D85;
    public static final int GL_LUMINANCE32I_EXT = 0x8D86;
    public static final int GL_LUMINANCE_ALPHA32I_EXT = 0x8D87;
    public static final int GL_RGBA16I_EXT = 0x8D88;
    public static final int GL_RGB16I_EXT = 0x8D89;
    public static final int GL_ALPHA16I_EXT = 0x8D8A;
    public static final int GL_INTENSITY16I_EXT = 0x8D8B;
    public static final int GL_LUMINANCE16I_EXT = 0x8D8C;
    public static final int GL_LUMINANCE_ALPHA16I_EXT = 0x8D8D;
    public static final int GL_RGBA8I_EXT = 0x8D8E;
    public static final int GL_RGB8I_EXT = 0x8D8F;
    public static final int GL_ALPHA8I_EXT = 0x8D90;
    public static final int GL_INTENSITY8I_EXT = 0x8D91;
    public static final int GL_LUMINANCE8I_EXT = 0x8D92;
    public static final int GL_LUMINANCE_ALPHA8I_EXT = 0x8D93;
    public static final int GL_RED_INTEGER_EXT = 0x8D94;
    public static final int GL_GREEN_INTEGER_EXT = 0x8D95;
    public static final int GL_BLUE_INTEGER_EXT = 0x8D96;
    public static final int GL_ALPHA_INTEGER_EXT = 0x8D97;
    public static final int GL_RGB_INTEGER_EXT = 0x8D98;
    public static final int GL_RGBA_INTEGER_EXT = 0x8D99;
    public static final int GL_BGR_INTEGER_EXT = 0x8D9A;
    public static final int GL_BGRA_INTEGER_EXT = 0x8D9B;
    public static final int GL_LUMINANCE_INTEGER_EXT = 0x8D9C;
    public static final int GL_LUMINANCE_ALPHA_INTEGER_EXT = 0x8D9D;
    public static final int GL_RGBA_INTEGER_MODE_EXT = 0x8D9E;

    @FFMDefinition("void glTexParameterIivEXT(GLenum target, GLenum pname, const GLint* params)")
    void TexParameterIivEXT(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glTexParameterIuivEXT(GLenum target, GLenum pname, const GLuint* params)")
    void TexParameterIuivEXT(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetTexParameterIivEXT(GLenum target, GLenum pname, GLint* params)")
    void GetTexParameterIivEXT(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetTexParameterIuivEXT(GLenum target, GLenum pname, GLuint* params)")
    void GetTexParameterIuivEXT(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glClearColorIiEXT(GLint red, GLint green, GLint blue, GLint alpha)")
    void ClearColorIiEXT(int red, int green, int blue, int alpha);

    @FFMDefinition("void glClearColorIuiEXT(GLuint red, GLuint green, GLuint blue, GLuint alpha)")
    void ClearColorIuiEXT(int red, int green, int blue, int alpha);

}
