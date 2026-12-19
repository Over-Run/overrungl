// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_convolution`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTConvolution {
    public static final int GL_CONVOLUTION_1D_EXT = 0x8010;
    public static final int GL_CONVOLUTION_2D_EXT = 0x8011;
    public static final int GL_SEPARABLE_2D_EXT = 0x8012;
    public static final int GL_CONVOLUTION_BORDER_MODE_EXT = 0x8013;
    public static final int GL_CONVOLUTION_FILTER_SCALE_EXT = 0x8014;
    public static final int GL_CONVOLUTION_FILTER_BIAS_EXT = 0x8015;
    public static final int GL_REDUCE_EXT = 0x8016;
    public static final int GL_CONVOLUTION_FORMAT_EXT = 0x8017;
    public static final int GL_CONVOLUTION_WIDTH_EXT = 0x8018;
    public static final int GL_CONVOLUTION_HEIGHT_EXT = 0x8019;
    public static final int GL_MAX_CONVOLUTION_WIDTH_EXT = 0x801A;
    public static final int GL_MAX_CONVOLUTION_HEIGHT_EXT = 0x801B;
    public static final int GL_POST_CONVOLUTION_RED_SCALE_EXT = 0x801C;
    public static final int GL_POST_CONVOLUTION_GREEN_SCALE_EXT = 0x801D;
    public static final int GL_POST_CONVOLUTION_BLUE_SCALE_EXT = 0x801E;
    public static final int GL_POST_CONVOLUTION_ALPHA_SCALE_EXT = 0x801F;
    public static final int GL_POST_CONVOLUTION_RED_BIAS_EXT = 0x8020;
    public static final int GL_POST_CONVOLUTION_GREEN_BIAS_EXT = 0x8021;
    public static final int GL_POST_CONVOLUTION_BLUE_BIAS_EXT = 0x8022;
    public static final int GL_POST_CONVOLUTION_ALPHA_BIAS_EXT = 0x8023;

    @FFMDefinition("void glConvolutionFilter1DEXT(GLenum target, GLenum internalformat, GLsizei width, GLenum format, GLenum type, const void* image)")
    void ConvolutionFilter1DEXT(int target, int internalformat, int width, int format, int type, @FFMNullable MemorySegment image);

    @FFMDefinition("void glConvolutionFilter2DEXT(GLenum target, GLenum internalformat, GLsizei width, GLsizei height, GLenum format, GLenum type, const void* image)")
    void ConvolutionFilter2DEXT(int target, int internalformat, int width, int height, int format, int type, @FFMNullable MemorySegment image);

    @FFMDefinition("void glConvolutionParameterfEXT(GLenum target, GLenum pname, GLfloat params)")
    void ConvolutionParameterfEXT(int target, int pname, float params);

    @FFMDefinition("void glConvolutionParameterfvEXT(GLenum target, GLenum pname, const GLfloat* params)")
    void ConvolutionParameterfvEXT(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glConvolutionParameteriEXT(GLenum target, GLenum pname, GLint params)")
    void ConvolutionParameteriEXT(int target, int pname, int params);

    @FFMDefinition("void glConvolutionParameterivEXT(GLenum target, GLenum pname, const GLint* params)")
    void ConvolutionParameterivEXT(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glCopyConvolutionFilter1DEXT(GLenum target, GLenum internalformat, GLint x, GLint y, GLsizei width)")
    void CopyConvolutionFilter1DEXT(int target, int internalformat, int x, int y, int width);

    @FFMDefinition("void glCopyConvolutionFilter2DEXT(GLenum target, GLenum internalformat, GLint x, GLint y, GLsizei width, GLsizei height)")
    void CopyConvolutionFilter2DEXT(int target, int internalformat, int x, int y, int width, int height);

    @FFMDefinition("void glGetConvolutionFilterEXT(GLenum target, GLenum format, GLenum type, void* image)")
    void GetConvolutionFilterEXT(int target, int format, int type, @FFMNullable MemorySegment image);

    @FFMDefinition("void glGetConvolutionParameterfvEXT(GLenum target, GLenum pname, GLfloat* params)")
    void GetConvolutionParameterfvEXT(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetConvolutionParameterivEXT(GLenum target, GLenum pname, GLint* params)")
    void GetConvolutionParameterivEXT(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetSeparableFilterEXT(GLenum target, GLenum format, GLenum type, void* row, void* column, void* span)")
    void GetSeparableFilterEXT(int target, int format, int type, @FFMNullable MemorySegment row, @FFMNullable MemorySegment column, @FFMNullable MemorySegment span);

    @FFMDefinition("void glSeparableFilter2DEXT(GLenum target, GLenum internalformat, GLsizei width, GLsizei height, GLenum format, GLenum type, const void* row, const void* column)")
    void SeparableFilter2DEXT(int target, int internalformat, int width, int height, int format, int type, @FFMNullable MemorySegment row, @FFMNullable MemorySegment column);

}
