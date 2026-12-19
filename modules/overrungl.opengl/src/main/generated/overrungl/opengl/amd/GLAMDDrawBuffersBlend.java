// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.amd;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_AMD_draw_buffers_blend`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLAMDDrawBuffersBlend {

    @FFMDefinition("void glBlendFuncIndexedAMD(GLuint buf, GLenum src, GLenum dst)")
    void BlendFuncIndexedAMD(int buf, int src, int dst);

    @FFMDefinition("void glBlendFuncSeparateIndexedAMD(GLuint buf, GLenum srcRGB, GLenum dstRGB, GLenum srcAlpha, GLenum dstAlpha)")
    void BlendFuncSeparateIndexedAMD(int buf, int srcRGB, int dstRGB, int srcAlpha, int dstAlpha);

    @FFMDefinition("void glBlendEquationIndexedAMD(GLuint buf, GLenum mode)")
    void BlendEquationIndexedAMD(int buf, int mode);

    @FFMDefinition("void glBlendEquationSeparateIndexedAMD(GLuint buf, GLenum modeRGB, GLenum modeAlpha)")
    void BlendEquationSeparateIndexedAMD(int buf, int modeRGB, int modeAlpha);

}
