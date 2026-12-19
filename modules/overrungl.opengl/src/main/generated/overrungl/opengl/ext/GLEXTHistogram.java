// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_histogram`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTHistogram {
    public static final int GL_HISTOGRAM_EXT = 0x8024;
    public static final int GL_PROXY_HISTOGRAM_EXT = 0x8025;
    public static final int GL_HISTOGRAM_WIDTH_EXT = 0x8026;
    public static final int GL_HISTOGRAM_FORMAT_EXT = 0x8027;
    public static final int GL_HISTOGRAM_RED_SIZE_EXT = 0x8028;
    public static final int GL_HISTOGRAM_GREEN_SIZE_EXT = 0x8029;
    public static final int GL_HISTOGRAM_BLUE_SIZE_EXT = 0x802A;
    public static final int GL_HISTOGRAM_ALPHA_SIZE_EXT = 0x802B;
    public static final int GL_HISTOGRAM_LUMINANCE_SIZE_EXT = 0x802C;
    public static final int GL_HISTOGRAM_SINK_EXT = 0x802D;
    public static final int GL_MINMAX_EXT = 0x802E;
    public static final int GL_MINMAX_FORMAT_EXT = 0x802F;
    public static final int GL_MINMAX_SINK_EXT = 0x8030;
    public static final int GL_TABLE_TOO_LARGE_EXT = 0x8031;

    @FFMDefinition("void glGetHistogramEXT(GLenum target, GLboolean reset, GLenum format, GLenum type, void* values)")
    void GetHistogramEXT(int target, boolean reset, int format, int type, @FFMNullable MemorySegment values);

    @FFMDefinition("void glGetHistogramParameterfvEXT(GLenum target, GLenum pname, GLfloat* params)")
    void GetHistogramParameterfvEXT(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetHistogramParameterivEXT(GLenum target, GLenum pname, GLint* params)")
    void GetHistogramParameterivEXT(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetMinmaxEXT(GLenum target, GLboolean reset, GLenum format, GLenum type, void* values)")
    void GetMinmaxEXT(int target, boolean reset, int format, int type, @FFMNullable MemorySegment values);

    @FFMDefinition("void glGetMinmaxParameterfvEXT(GLenum target, GLenum pname, GLfloat* params)")
    void GetMinmaxParameterfvEXT(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetMinmaxParameterivEXT(GLenum target, GLenum pname, GLint* params)")
    void GetMinmaxParameterivEXT(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glHistogramEXT(GLenum target, GLsizei width, GLenum internalformat, GLboolean sink)")
    void HistogramEXT(int target, int width, int internalformat, boolean sink);

    @FFMDefinition("void glMinmaxEXT(GLenum target, GLenum internalformat, GLboolean sink)")
    void MinmaxEXT(int target, int internalformat, boolean sink);

    @FFMDefinition("void glResetHistogramEXT(GLenum target)")
    void ResetHistogramEXT(int target);

    @FFMDefinition("void glResetMinmaxEXT(GLenum target)")
    void ResetMinmaxEXT(int target);

}
