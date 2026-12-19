// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import static overrungl.internal.RuntimeHelper.*;
/// Constants and functions of OpenGL 1.4.
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GL14 extends GL13 {
    public static final int GL_BLEND_DST_RGB = 0x80C8;
    public static final int GL_BLEND_SRC_RGB = 0x80C9;
    public static final int GL_BLEND_DST_ALPHA = 0x80CA;
    public static final int GL_BLEND_SRC_ALPHA = 0x80CB;
    public static final int GL_POINT_FADE_THRESHOLD_SIZE = 0x8128;
    public static final int GL_DEPTH_COMPONENT16 = 0x81A5;
    public static final int GL_DEPTH_COMPONENT24 = 0x81A6;
    public static final int GL_DEPTH_COMPONENT32 = 0x81A7;
    public static final int GL_MIRRORED_REPEAT = 0x8370;
    public static final int GL_MAX_TEXTURE_LOD_BIAS = 0x84FD;
    public static final int GL_TEXTURE_LOD_BIAS = 0x8501;
    public static final int GL_INCR_WRAP = 0x8507;
    public static final int GL_DECR_WRAP = 0x8508;
    public static final int GL_TEXTURE_DEPTH_SIZE = 0x884A;
    public static final int GL_TEXTURE_COMPARE_MODE = 0x884C;
    public static final int GL_TEXTURE_COMPARE_FUNC = 0x884D;
    public static final int GL_BLEND_COLOR = 0x8005;
    public static final int GL_BLEND_EQUATION = 0x8009;
    public static final int GL_CONSTANT_COLOR = 0x8001;
    public static final int GL_ONE_MINUS_CONSTANT_COLOR = 0x8002;
    public static final int GL_CONSTANT_ALPHA = 0x8003;
    public static final int GL_ONE_MINUS_CONSTANT_ALPHA = 0x8004;
    public static final int GL_FUNC_ADD = 0x8006;
    public static final int GL_FUNC_REVERSE_SUBTRACT = 0x800B;
    public static final int GL_FUNC_SUBTRACT = 0x800A;
    public static final int GL_MIN = 0x8007;
    public static final int GL_MAX = 0x8008;

    @FFMDefinition("void glBlendFuncSeparate(GLenum sfactorRGB, GLenum dfactorRGB, GLenum sfactorAlpha, GLenum dfactorAlpha)")
    void BlendFuncSeparate(int sfactorRGB, int dfactorRGB, int sfactorAlpha, int dfactorAlpha);

    @FFMDefinition("void glMultiDrawArrays(GLenum mode, const GLint* first, const GLsizei* count, GLsizei drawcount)")
    void MultiDrawArrays(int mode, @FFMNullable MemorySegment first, @FFMNullable MemorySegment count, int drawcount);

    @FFMDefinition("void glMultiDrawElements(GLenum mode, const GLsizei* count, GLenum type, const void* const * indices, GLsizei drawcount)")
    void MultiDrawElements(int mode, @FFMNullable MemorySegment count, int type, @FFMNullable MemorySegment indices, int drawcount);

    @FFMDefinition("void glPointParameterf(GLenum pname, GLfloat param)")
    void PointParameterf(int pname, float param);

    @FFMDefinition("void glPointParameterfv(GLenum pname, const GLfloat* params)")
    void PointParameterfv(int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glPointParameteri(GLenum pname, GLint param)")
    void PointParameteri(int pname, int param);

    @FFMDefinition("void glPointParameteriv(GLenum pname, const GLint* params)")
    void PointParameteriv(int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glBlendColor(GLfloat red, GLfloat green, GLfloat blue, GLfloat alpha)")
    void BlendColor(float red, float green, float blue, float alpha);

    @FFMDefinition("void glBlendEquation(GLenum mode)")
    void BlendEquation(int mode);

}
