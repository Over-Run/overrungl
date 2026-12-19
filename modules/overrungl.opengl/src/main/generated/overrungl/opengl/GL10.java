// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import static overrungl.internal.RuntimeHelper.*;
/// Constants and functions of OpenGL 1.0.
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GL10 {
    public static final int GL_DEPTH_BUFFER_BIT = 0x00000100;
    public static final int GL_STENCIL_BUFFER_BIT = 0x00000400;
    public static final int GL_COLOR_BUFFER_BIT = 0x00004000;
    public static final int GL_FALSE = 0;
    public static final int GL_TRUE = 1;
    public static final int GL_POINTS = 0x0000;
    public static final int GL_LINES = 0x0001;
    public static final int GL_LINE_LOOP = 0x0002;
    public static final int GL_LINE_STRIP = 0x0003;
    public static final int GL_TRIANGLES = 0x0004;
    public static final int GL_TRIANGLE_STRIP = 0x0005;
    public static final int GL_TRIANGLE_FAN = 0x0006;
    public static final int GL_NEVER = 0x0200;
    public static final int GL_LESS = 0x0201;
    public static final int GL_EQUAL = 0x0202;
    public static final int GL_LEQUAL = 0x0203;
    public static final int GL_GREATER = 0x0204;
    public static final int GL_NOTEQUAL = 0x0205;
    public static final int GL_GEQUAL = 0x0206;
    public static final int GL_ALWAYS = 0x0207;
    public static final int GL_ZERO = 0;
    public static final int GL_ONE = 1;
    public static final int GL_SRC_COLOR = 0x0300;
    public static final int GL_ONE_MINUS_SRC_COLOR = 0x0301;
    public static final int GL_SRC_ALPHA = 0x0302;
    public static final int GL_ONE_MINUS_SRC_ALPHA = 0x0303;
    public static final int GL_DST_ALPHA = 0x0304;
    public static final int GL_ONE_MINUS_DST_ALPHA = 0x0305;
    public static final int GL_DST_COLOR = 0x0306;
    public static final int GL_ONE_MINUS_DST_COLOR = 0x0307;
    public static final int GL_SRC_ALPHA_SATURATE = 0x0308;
    public static final int GL_NONE = 0;
    public static final int GL_FRONT_LEFT = 0x0400;
    public static final int GL_FRONT_RIGHT = 0x0401;
    public static final int GL_BACK_LEFT = 0x0402;
    public static final int GL_BACK_RIGHT = 0x0403;
    public static final int GL_FRONT = 0x0404;
    public static final int GL_BACK = 0x0405;
    public static final int GL_LEFT = 0x0406;
    public static final int GL_RIGHT = 0x0407;
    public static final int GL_FRONT_AND_BACK = 0x0408;
    public static final int GL_NO_ERROR = 0;
    public static final int GL_INVALID_ENUM = 0x0500;
    public static final int GL_INVALID_VALUE = 0x0501;
    public static final int GL_INVALID_OPERATION = 0x0502;
    public static final int GL_OUT_OF_MEMORY = 0x0505;
    public static final int GL_CW = 0x0900;
    public static final int GL_CCW = 0x0901;
    public static final int GL_POINT_SIZE = 0x0B11;
    public static final int GL_POINT_SIZE_RANGE = 0x0B12;
    public static final int GL_POINT_SIZE_GRANULARITY = 0x0B13;
    public static final int GL_LINE_SMOOTH = 0x0B20;
    public static final int GL_LINE_WIDTH = 0x0B21;
    public static final int GL_LINE_WIDTH_RANGE = 0x0B22;
    public static final int GL_LINE_WIDTH_GRANULARITY = 0x0B23;
    public static final int GL_POLYGON_MODE = 0x0B40;
    public static final int GL_POLYGON_SMOOTH = 0x0B41;
    public static final int GL_CULL_FACE = 0x0B44;
    public static final int GL_CULL_FACE_MODE = 0x0B45;
    public static final int GL_FRONT_FACE = 0x0B46;
    public static final int GL_DEPTH_RANGE = 0x0B70;
    public static final int GL_DEPTH_TEST = 0x0B71;
    public static final int GL_DEPTH_WRITEMASK = 0x0B72;
    public static final int GL_DEPTH_CLEAR_VALUE = 0x0B73;
    public static final int GL_DEPTH_FUNC = 0x0B74;
    public static final int GL_STENCIL_TEST = 0x0B90;
    public static final int GL_STENCIL_CLEAR_VALUE = 0x0B91;
    public static final int GL_STENCIL_FUNC = 0x0B92;
    public static final int GL_STENCIL_VALUE_MASK = 0x0B93;
    public static final int GL_STENCIL_FAIL = 0x0B94;
    public static final int GL_STENCIL_PASS_DEPTH_FAIL = 0x0B95;
    public static final int GL_STENCIL_PASS_DEPTH_PASS = 0x0B96;
    public static final int GL_STENCIL_REF = 0x0B97;
    public static final int GL_STENCIL_WRITEMASK = 0x0B98;
    public static final int GL_VIEWPORT = 0x0BA2;
    public static final int GL_DITHER = 0x0BD0;
    public static final int GL_BLEND_DST = 0x0BE0;
    public static final int GL_BLEND_SRC = 0x0BE1;
    public static final int GL_BLEND = 0x0BE2;
    public static final int GL_LOGIC_OP_MODE = 0x0BF0;
    public static final int GL_DRAW_BUFFER = 0x0C01;
    public static final int GL_READ_BUFFER = 0x0C02;
    public static final int GL_SCISSOR_BOX = 0x0C10;
    public static final int GL_SCISSOR_TEST = 0x0C11;
    public static final int GL_COLOR_CLEAR_VALUE = 0x0C22;
    public static final int GL_COLOR_WRITEMASK = 0x0C23;
    public static final int GL_DOUBLEBUFFER = 0x0C32;
    public static final int GL_STEREO = 0x0C33;
    public static final int GL_LINE_SMOOTH_HINT = 0x0C52;
    public static final int GL_POLYGON_SMOOTH_HINT = 0x0C53;
    public static final int GL_UNPACK_SWAP_BYTES = 0x0CF0;
    public static final int GL_UNPACK_LSB_FIRST = 0x0CF1;
    public static final int GL_UNPACK_ROW_LENGTH = 0x0CF2;
    public static final int GL_UNPACK_SKIP_ROWS = 0x0CF3;
    public static final int GL_UNPACK_SKIP_PIXELS = 0x0CF4;
    public static final int GL_UNPACK_ALIGNMENT = 0x0CF5;
    public static final int GL_PACK_SWAP_BYTES = 0x0D00;
    public static final int GL_PACK_LSB_FIRST = 0x0D01;
    public static final int GL_PACK_ROW_LENGTH = 0x0D02;
    public static final int GL_PACK_SKIP_ROWS = 0x0D03;
    public static final int GL_PACK_SKIP_PIXELS = 0x0D04;
    public static final int GL_PACK_ALIGNMENT = 0x0D05;
    public static final int GL_MAX_TEXTURE_SIZE = 0x0D33;
    public static final int GL_MAX_VIEWPORT_DIMS = 0x0D3A;
    public static final int GL_SUBPIXEL_BITS = 0x0D50;
    public static final int GL_TEXTURE_1D = 0x0DE0;
    public static final int GL_TEXTURE_2D = 0x0DE1;
    public static final int GL_TEXTURE_WIDTH = 0x1000;
    public static final int GL_TEXTURE_HEIGHT = 0x1001;
    public static final int GL_TEXTURE_BORDER_COLOR = 0x1004;
    public static final int GL_DONT_CARE = 0x1100;
    public static final int GL_FASTEST = 0x1101;
    public static final int GL_NICEST = 0x1102;
    public static final int GL_BYTE = 0x1400;
    public static final int GL_UNSIGNED_BYTE = 0x1401;
    public static final int GL_SHORT = 0x1402;
    public static final int GL_UNSIGNED_SHORT = 0x1403;
    public static final int GL_INT = 0x1404;
    public static final int GL_UNSIGNED_INT = 0x1405;
    public static final int GL_FLOAT = 0x1406;
    public static final int GL_CLEAR = 0x1500;
    public static final int GL_AND = 0x1501;
    public static final int GL_AND_REVERSE = 0x1502;
    public static final int GL_COPY = 0x1503;
    public static final int GL_AND_INVERTED = 0x1504;
    public static final int GL_NOOP = 0x1505;
    public static final int GL_XOR = 0x1506;
    public static final int GL_OR = 0x1507;
    public static final int GL_NOR = 0x1508;
    public static final int GL_EQUIV = 0x1509;
    public static final int GL_INVERT = 0x150A;
    public static final int GL_OR_REVERSE = 0x150B;
    public static final int GL_COPY_INVERTED = 0x150C;
    public static final int GL_OR_INVERTED = 0x150D;
    public static final int GL_NAND = 0x150E;
    public static final int GL_SET = 0x150F;
    public static final int GL_TEXTURE = 0x1702;
    public static final int GL_COLOR = 0x1800;
    public static final int GL_DEPTH = 0x1801;
    public static final int GL_STENCIL = 0x1802;
    public static final int GL_STENCIL_INDEX = 0x1901;
    public static final int GL_DEPTH_COMPONENT = 0x1902;
    public static final int GL_RED = 0x1903;
    public static final int GL_GREEN = 0x1904;
    public static final int GL_BLUE = 0x1905;
    public static final int GL_ALPHA = 0x1906;
    public static final int GL_RGB = 0x1907;
    public static final int GL_RGBA = 0x1908;
    public static final int GL_POINT = 0x1B00;
    public static final int GL_LINE = 0x1B01;
    public static final int GL_FILL = 0x1B02;
    public static final int GL_KEEP = 0x1E00;
    public static final int GL_REPLACE = 0x1E01;
    public static final int GL_INCR = 0x1E02;
    public static final int GL_DECR = 0x1E03;
    public static final int GL_VENDOR = 0x1F00;
    public static final int GL_RENDERER = 0x1F01;
    public static final int GL_VERSION = 0x1F02;
    public static final int GL_EXTENSIONS = 0x1F03;
    public static final int GL_NEAREST = 0x2600;
    public static final int GL_LINEAR = 0x2601;
    public static final int GL_NEAREST_MIPMAP_NEAREST = 0x2700;
    public static final int GL_LINEAR_MIPMAP_NEAREST = 0x2701;
    public static final int GL_NEAREST_MIPMAP_LINEAR = 0x2702;
    public static final int GL_LINEAR_MIPMAP_LINEAR = 0x2703;
    public static final int GL_TEXTURE_MAG_FILTER = 0x2800;
    public static final int GL_TEXTURE_MIN_FILTER = 0x2801;
    public static final int GL_TEXTURE_WRAP_S = 0x2802;
    public static final int GL_TEXTURE_WRAP_T = 0x2803;
    public static final int GL_REPEAT = 0x2901;

    @FFMDefinition("void glCullFace(GLenum mode)")
    void CullFace(int mode);

    @FFMDefinition("void glFrontFace(GLenum mode)")
    void FrontFace(int mode);

    @FFMDefinition("void glHint(GLenum target, GLenum mode)")
    void Hint(int target, int mode);

    @FFMDefinition("void glLineWidth(GLfloat width)")
    void LineWidth(float width);

    @FFMDefinition("void glPointSize(GLfloat size)")
    void PointSize(float size);

    @FFMDefinition("void glPolygonMode(GLenum face, GLenum mode)")
    void PolygonMode(int face, int mode);

    @FFMDefinition("void glScissor(GLint x, GLint y, GLsizei width, GLsizei height)")
    void Scissor(int x, int y, int width, int height);

    @FFMDefinition("void glTexParameterf(GLenum target, GLenum pname, GLfloat param)")
    void TexParameterf(int target, int pname, float param);

    @FFMDefinition("void glTexParameterfv(GLenum target, GLenum pname, const GLfloat* params)")
    void TexParameterfv(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glTexParameteri(GLenum target, GLenum pname, GLint param)")
    void TexParameteri(int target, int pname, int param);

    @FFMDefinition("void glTexParameteriv(GLenum target, GLenum pname, const GLint* params)")
    void TexParameteriv(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glTexImage1D(GLenum target, GLint level, GLint internalformat, GLsizei width, GLint border, GLenum format, GLenum type, const void* pixels)")
    void TexImage1D(int target, int level, int internalformat, int width, int border, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glTexImage2D(GLenum target, GLint level, GLint internalformat, GLsizei width, GLsizei height, GLint border, GLenum format, GLenum type, const void* pixels)")
    void TexImage2D(int target, int level, int internalformat, int width, int height, int border, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glDrawBuffer(GLenum buf)")
    void DrawBuffer(int buf);

    @FFMDefinition("void glClear(GLbitfield mask)")
    void Clear(int mask);

    @FFMDefinition("void glClearColor(GLfloat red, GLfloat green, GLfloat blue, GLfloat alpha)")
    void ClearColor(float red, float green, float blue, float alpha);

    @FFMDefinition("void glClearStencil(GLint s)")
    void ClearStencil(int s);

    @FFMDefinition("void glClearDepth(GLdouble depth)")
    void ClearDepth(double depth);

    @FFMDefinition("void glStencilMask(GLuint mask)")
    void StencilMask(int mask);

    @FFMDefinition("void glColorMask(GLboolean red, GLboolean green, GLboolean blue, GLboolean alpha)")
    void ColorMask(boolean red, boolean green, boolean blue, boolean alpha);

    @FFMDefinition("void glDepthMask(GLboolean flag)")
    void DepthMask(boolean flag);

    @FFMDefinition("void glDisable(GLenum cap)")
    void Disable(int cap);

    @FFMDefinition("void glEnable(GLenum cap)")
    void Enable(int cap);

    @FFMDefinition("void glFinish()")
    void Finish();

    @FFMDefinition("void glFlush()")
    void Flush();

    @FFMDefinition("void glBlendFunc(GLenum sfactor, GLenum dfactor)")
    void BlendFunc(int sfactor, int dfactor);

    @FFMDefinition("void glLogicOp(GLenum opcode)")
    void LogicOp(int opcode);

    @FFMDefinition("void glStencilFunc(GLenum func, GLint ref, GLuint mask)")
    void StencilFunc(int func, int ref, int mask);

    @FFMDefinition("void glStencilOp(GLenum fail, GLenum zfail, GLenum zpass)")
    void StencilOp(int fail, int zfail, int zpass);

    @FFMDefinition("void glDepthFunc(GLenum func)")
    void DepthFunc(int func);

    @FFMDefinition("void glPixelStoref(GLenum pname, GLfloat param)")
    void PixelStoref(int pname, float param);

    @FFMDefinition("void glPixelStorei(GLenum pname, GLint param)")
    void PixelStorei(int pname, int param);

    @FFMDefinition("void glReadBuffer(GLenum src)")
    void ReadBuffer(int src);

    @FFMDefinition("void glReadPixels(GLint x, GLint y, GLsizei width, GLsizei height, GLenum format, GLenum type, void* pixels)")
    void ReadPixels(int x, int y, int width, int height, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glGetBooleanv(GLenum pname, GLboolean* data)")
    void GetBooleanv(int pname, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetDoublev(GLenum pname, GLdouble* data)")
    void GetDoublev(int pname, @FFMNullable MemorySegment data);

    @FFMDefinition("GLenum glGetError()")
    int GetError();

    @FFMDefinition("void glGetFloatv(GLenum pname, GLfloat* data)")
    void GetFloatv(int pname, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetIntegerv(GLenum pname, GLint* data)")
    void GetIntegerv(int pname, @FFMNullable MemorySegment data);

    @FFMDefinition("const GLubyte* glGetString(GLenum name)")
    MemorySegment GetString(int name);

    @FFMDefinition("void glGetTexImage(GLenum target, GLint level, GLenum format, GLenum type, void* pixels)")
    void GetTexImage(int target, int level, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glGetTexParameterfv(GLenum target, GLenum pname, GLfloat* params)")
    void GetTexParameterfv(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetTexParameteriv(GLenum target, GLenum pname, GLint* params)")
    void GetTexParameteriv(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetTexLevelParameterfv(GLenum target, GLint level, GLenum pname, GLfloat* params)")
    void GetTexLevelParameterfv(int target, int level, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetTexLevelParameteriv(GLenum target, GLint level, GLenum pname, GLint* params)")
    void GetTexLevelParameteriv(int target, int level, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("GLboolean glIsEnabled(GLenum cap)")
    boolean IsEnabled(int cap);

    @FFMDefinition("void glDepthRange(GLdouble n, GLdouble f)")
    void DepthRange(double n, double f);

    @FFMDefinition("void glViewport(GLint x, GLint y, GLsizei width, GLsizei height)")
    void Viewport(int x, int y, int width, int height);

}
