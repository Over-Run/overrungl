// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_draw_buffers_blend`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBDrawBuffersBlend {

    @FFMDefinition("void glBlendEquationiARB(GLuint buf, GLenum mode)")
    void BlendEquationiARB(int buf, int mode);

    @FFMDefinition("void glBlendEquationSeparateiARB(GLuint buf, GLenum modeRGB, GLenum modeAlpha)")
    void BlendEquationSeparateiARB(int buf, int modeRGB, int modeAlpha);

    @FFMDefinition("void glBlendFunciARB(GLuint buf, GLenum src, GLenum dst)")
    void BlendFunciARB(int buf, int src, int dst);

    @FFMDefinition("void glBlendFuncSeparateiARB(GLuint buf, GLenum srcRGB, GLenum dstRGB, GLenum srcAlpha, GLenum dstAlpha)")
    void BlendFuncSeparateiARB(int buf, int srcRGB, int dstRGB, int srcAlpha, int dstAlpha);

}
