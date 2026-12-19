// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_imaging`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBImaging {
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
    public static final int GL_CONVOLUTION_1D = 0x8010;
    public static final int GL_CONVOLUTION_2D = 0x8011;
    public static final int GL_SEPARABLE_2D = 0x8012;
    public static final int GL_CONVOLUTION_BORDER_MODE = 0x8013;
    public static final int GL_CONVOLUTION_FILTER_SCALE = 0x8014;
    public static final int GL_CONVOLUTION_FILTER_BIAS = 0x8015;
    public static final int GL_REDUCE = 0x8016;
    public static final int GL_CONVOLUTION_FORMAT = 0x8017;
    public static final int GL_CONVOLUTION_WIDTH = 0x8018;
    public static final int GL_CONVOLUTION_HEIGHT = 0x8019;
    public static final int GL_MAX_CONVOLUTION_WIDTH = 0x801A;
    public static final int GL_MAX_CONVOLUTION_HEIGHT = 0x801B;
    public static final int GL_POST_CONVOLUTION_RED_SCALE = 0x801C;
    public static final int GL_POST_CONVOLUTION_GREEN_SCALE = 0x801D;
    public static final int GL_POST_CONVOLUTION_BLUE_SCALE = 0x801E;
    public static final int GL_POST_CONVOLUTION_ALPHA_SCALE = 0x801F;
    public static final int GL_POST_CONVOLUTION_RED_BIAS = 0x8020;
    public static final int GL_POST_CONVOLUTION_GREEN_BIAS = 0x8021;
    public static final int GL_POST_CONVOLUTION_BLUE_BIAS = 0x8022;
    public static final int GL_POST_CONVOLUTION_ALPHA_BIAS = 0x8023;
    public static final int GL_HISTOGRAM = 0x8024;
    public static final int GL_PROXY_HISTOGRAM = 0x8025;
    public static final int GL_HISTOGRAM_WIDTH = 0x8026;
    public static final int GL_HISTOGRAM_FORMAT = 0x8027;
    public static final int GL_HISTOGRAM_RED_SIZE = 0x8028;
    public static final int GL_HISTOGRAM_GREEN_SIZE = 0x8029;
    public static final int GL_HISTOGRAM_BLUE_SIZE = 0x802A;
    public static final int GL_HISTOGRAM_ALPHA_SIZE = 0x802B;
    public static final int GL_HISTOGRAM_LUMINANCE_SIZE = 0x802C;
    public static final int GL_HISTOGRAM_SINK = 0x802D;
    public static final int GL_MINMAX = 0x802E;
    public static final int GL_MINMAX_FORMAT = 0x802F;
    public static final int GL_MINMAX_SINK = 0x8030;
    public static final int GL_TABLE_TOO_LARGE = 0x8031;
    public static final int GL_COLOR_MATRIX = 0x80B1;
    public static final int GL_COLOR_MATRIX_STACK_DEPTH = 0x80B2;
    public static final int GL_MAX_COLOR_MATRIX_STACK_DEPTH = 0x80B3;
    public static final int GL_POST_COLOR_MATRIX_RED_SCALE = 0x80B4;
    public static final int GL_POST_COLOR_MATRIX_GREEN_SCALE = 0x80B5;
    public static final int GL_POST_COLOR_MATRIX_BLUE_SCALE = 0x80B6;
    public static final int GL_POST_COLOR_MATRIX_ALPHA_SCALE = 0x80B7;
    public static final int GL_POST_COLOR_MATRIX_RED_BIAS = 0x80B8;
    public static final int GL_POST_COLOR_MATRIX_GREEN_BIAS = 0x80B9;
    public static final int GL_POST_COLOR_MATRIX_BLUE_BIAS = 0x80BA;
    public static final int GL_POST_COLOR_MATRIX_ALPHA_BIAS = 0x80BB;
    public static final int GL_COLOR_TABLE = 0x80D0;
    public static final int GL_POST_CONVOLUTION_COLOR_TABLE = 0x80D1;
    public static final int GL_POST_COLOR_MATRIX_COLOR_TABLE = 0x80D2;
    public static final int GL_PROXY_COLOR_TABLE = 0x80D3;
    public static final int GL_PROXY_POST_CONVOLUTION_COLOR_TABLE = 0x80D4;
    public static final int GL_PROXY_POST_COLOR_MATRIX_COLOR_TABLE = 0x80D5;
    public static final int GL_COLOR_TABLE_SCALE = 0x80D6;
    public static final int GL_COLOR_TABLE_BIAS = 0x80D7;
    public static final int GL_COLOR_TABLE_FORMAT = 0x80D8;
    public static final int GL_COLOR_TABLE_WIDTH = 0x80D9;
    public static final int GL_COLOR_TABLE_RED_SIZE = 0x80DA;
    public static final int GL_COLOR_TABLE_GREEN_SIZE = 0x80DB;
    public static final int GL_COLOR_TABLE_BLUE_SIZE = 0x80DC;
    public static final int GL_COLOR_TABLE_ALPHA_SIZE = 0x80DD;
    public static final int GL_COLOR_TABLE_LUMINANCE_SIZE = 0x80DE;
    public static final int GL_COLOR_TABLE_INTENSITY_SIZE = 0x80DF;
    public static final int GL_CONSTANT_BORDER = 0x8151;
    public static final int GL_REPLICATE_BORDER = 0x8153;
    public static final int GL_CONVOLUTION_BORDER_COLOR = 0x8154;

    @FFMDefinition("void glBlendColor(GLfloat red, GLfloat green, GLfloat blue, GLfloat alpha)")
    void BlendColor(float red, float green, float blue, float alpha);

    @FFMDefinition("void glBlendEquation(GLenum mode)")
    void BlendEquation(int mode);

    @FFMDefinition("void glColorTable(GLenum target, GLenum internalformat, GLsizei width, GLenum format, GLenum type, const void* table)")
    void ColorTable(int target, int internalformat, int width, int format, int type, @FFMNullable MemorySegment table);

    @FFMDefinition("void glColorTableParameterfv(GLenum target, GLenum pname, const GLfloat* params)")
    void ColorTableParameterfv(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glColorTableParameteriv(GLenum target, GLenum pname, const GLint* params)")
    void ColorTableParameteriv(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glCopyColorTable(GLenum target, GLenum internalformat, GLint x, GLint y, GLsizei width)")
    void CopyColorTable(int target, int internalformat, int x, int y, int width);

    @FFMDefinition("void glGetColorTable(GLenum target, GLenum format, GLenum type, void* table)")
    void GetColorTable(int target, int format, int type, @FFMNullable MemorySegment table);

    @FFMDefinition("void glGetColorTableParameterfv(GLenum target, GLenum pname, GLfloat* params)")
    void GetColorTableParameterfv(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetColorTableParameteriv(GLenum target, GLenum pname, GLint* params)")
    void GetColorTableParameteriv(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glColorSubTable(GLenum target, GLsizei start, GLsizei count, GLenum format, GLenum type, const void* data)")
    void ColorSubTable(int target, int start, int count, int format, int type, @FFMNullable MemorySegment data);

    @FFMDefinition("void glCopyColorSubTable(GLenum target, GLsizei start, GLint x, GLint y, GLsizei width)")
    void CopyColorSubTable(int target, int start, int x, int y, int width);

    @FFMDefinition("void glConvolutionFilter1D(GLenum target, GLenum internalformat, GLsizei width, GLenum format, GLenum type, const void* image)")
    void ConvolutionFilter1D(int target, int internalformat, int width, int format, int type, @FFMNullable MemorySegment image);

    @FFMDefinition("void glConvolutionFilter2D(GLenum target, GLenum internalformat, GLsizei width, GLsizei height, GLenum format, GLenum type, const void* image)")
    void ConvolutionFilter2D(int target, int internalformat, int width, int height, int format, int type, @FFMNullable MemorySegment image);

    @FFMDefinition("void glConvolutionParameterf(GLenum target, GLenum pname, GLfloat params)")
    void ConvolutionParameterf(int target, int pname, float params);

    @FFMDefinition("void glConvolutionParameterfv(GLenum target, GLenum pname, const GLfloat* params)")
    void ConvolutionParameterfv(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glConvolutionParameteri(GLenum target, GLenum pname, GLint params)")
    void ConvolutionParameteri(int target, int pname, int params);

    @FFMDefinition("void glConvolutionParameteriv(GLenum target, GLenum pname, const GLint* params)")
    void ConvolutionParameteriv(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glCopyConvolutionFilter1D(GLenum target, GLenum internalformat, GLint x, GLint y, GLsizei width)")
    void CopyConvolutionFilter1D(int target, int internalformat, int x, int y, int width);

    @FFMDefinition("void glCopyConvolutionFilter2D(GLenum target, GLenum internalformat, GLint x, GLint y, GLsizei width, GLsizei height)")
    void CopyConvolutionFilter2D(int target, int internalformat, int x, int y, int width, int height);

    @FFMDefinition("void glGetConvolutionFilter(GLenum target, GLenum format, GLenum type, void* image)")
    void GetConvolutionFilter(int target, int format, int type, @FFMNullable MemorySegment image);

    @FFMDefinition("void glGetConvolutionParameterfv(GLenum target, GLenum pname, GLfloat* params)")
    void GetConvolutionParameterfv(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetConvolutionParameteriv(GLenum target, GLenum pname, GLint* params)")
    void GetConvolutionParameteriv(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetSeparableFilter(GLenum target, GLenum format, GLenum type, void* row, void* column, void* span)")
    void GetSeparableFilter(int target, int format, int type, @FFMNullable MemorySegment row, @FFMNullable MemorySegment column, @FFMNullable MemorySegment span);

    @FFMDefinition("void glSeparableFilter2D(GLenum target, GLenum internalformat, GLsizei width, GLsizei height, GLenum format, GLenum type, const void* row, const void* column)")
    void SeparableFilter2D(int target, int internalformat, int width, int height, int format, int type, @FFMNullable MemorySegment row, @FFMNullable MemorySegment column);

    @FFMDefinition("void glGetHistogram(GLenum target, GLboolean reset, GLenum format, GLenum type, void* values)")
    void GetHistogram(int target, boolean reset, int format, int type, @FFMNullable MemorySegment values);

    @FFMDefinition("void glGetHistogramParameterfv(GLenum target, GLenum pname, GLfloat* params)")
    void GetHistogramParameterfv(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetHistogramParameteriv(GLenum target, GLenum pname, GLint* params)")
    void GetHistogramParameteriv(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetMinmax(GLenum target, GLboolean reset, GLenum format, GLenum type, void* values)")
    void GetMinmax(int target, boolean reset, int format, int type, @FFMNullable MemorySegment values);

    @FFMDefinition("void glGetMinmaxParameterfv(GLenum target, GLenum pname, GLfloat* params)")
    void GetMinmaxParameterfv(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetMinmaxParameteriv(GLenum target, GLenum pname, GLint* params)")
    void GetMinmaxParameteriv(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glHistogram(GLenum target, GLsizei width, GLenum internalformat, GLboolean sink)")
    void Histogram(int target, int width, int internalformat, boolean sink);

    @FFMDefinition("void glMinmax(GLenum target, GLenum internalformat, GLboolean sink)")
    void Minmax(int target, int internalformat, boolean sink);

    @FFMDefinition("void glResetHistogram(GLenum target)")
    void ResetHistogram(int target);

    @FFMDefinition("void glResetMinmax(GLenum target)")
    void ResetMinmax(int target);

}
