// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_blend_color`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTBlendColor {
    public static final int GL_CONSTANT_COLOR_EXT = 0x8001;
    public static final int GL_ONE_MINUS_CONSTANT_COLOR_EXT = 0x8002;
    public static final int GL_CONSTANT_ALPHA_EXT = 0x8003;
    public static final int GL_ONE_MINUS_CONSTANT_ALPHA_EXT = 0x8004;
    public static final int GL_BLEND_COLOR_EXT = 0x8005;

    @FFMDefinition("void glBlendColorEXT(GLfloat red, GLfloat green, GLfloat blue, GLfloat alpha)")
    void BlendColorEXT(float red, float green, float blue, float alpha);

}
