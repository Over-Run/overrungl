// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_robustness`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBRobustness {
    public static final int GL_NO_ERROR = 0;
    public static final int GL_CONTEXT_FLAG_ROBUST_ACCESS_BIT_ARB = 0x00000004;
    public static final int GL_LOSE_CONTEXT_ON_RESET_ARB = 0x8252;
    public static final int GL_GUILTY_CONTEXT_RESET_ARB = 0x8253;
    public static final int GL_INNOCENT_CONTEXT_RESET_ARB = 0x8254;
    public static final int GL_UNKNOWN_CONTEXT_RESET_ARB = 0x8255;
    public static final int GL_RESET_NOTIFICATION_STRATEGY_ARB = 0x8256;
    public static final int GL_NO_RESET_NOTIFICATION_ARB = 0x8261;

    @FFMDefinition("GLenum glGetGraphicsResetStatusARB()")
    int GetGraphicsResetStatusARB();

    @FFMDefinition("void glGetnTexImageARB(GLenum target, GLint level, GLenum format, GLenum type, GLsizei bufSize, void* img)")
    void GetnTexImageARB(int target, int level, int format, int type, int bufSize, @FFMNullable MemorySegment img);

    @FFMDefinition("void glReadnPixelsARB(GLint x, GLint y, GLsizei width, GLsizei height, GLenum format, GLenum type, GLsizei bufSize, void* data)")
    void ReadnPixelsARB(int x, int y, int width, int height, int format, int type, int bufSize, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetnCompressedTexImageARB(GLenum target, GLint lod, GLsizei bufSize, void* img)")
    void GetnCompressedTexImageARB(int target, int lod, int bufSize, @FFMNullable MemorySegment img);

    @FFMDefinition("void glGetnUniformfvARB(GLuint program, GLint location, GLsizei bufSize, GLfloat* params)")
    void GetnUniformfvARB(int program, int location, int bufSize, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetnUniformivARB(GLuint program, GLint location, GLsizei bufSize, GLint* params)")
    void GetnUniformivARB(int program, int location, int bufSize, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetnUniformuivARB(GLuint program, GLint location, GLsizei bufSize, GLuint* params)")
    void GetnUniformuivARB(int program, int location, int bufSize, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetnUniformdvARB(GLuint program, GLint location, GLsizei bufSize, GLdouble* params)")
    void GetnUniformdvARB(int program, int location, int bufSize, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetnMapdvARB(GLenum target, GLenum query, GLsizei bufSize, GLdouble* v)")
    void GetnMapdvARB(int target, int query, int bufSize, @FFMNullable MemorySegment v);

    @FFMDefinition("void glGetnMapfvARB(GLenum target, GLenum query, GLsizei bufSize, GLfloat* v)")
    void GetnMapfvARB(int target, int query, int bufSize, @FFMNullable MemorySegment v);

    @FFMDefinition("void glGetnMapivARB(GLenum target, GLenum query, GLsizei bufSize, GLint* v)")
    void GetnMapivARB(int target, int query, int bufSize, @FFMNullable MemorySegment v);

    @FFMDefinition("void glGetnPixelMapfvARB(GLenum map, GLsizei bufSize, GLfloat* values)")
    void GetnPixelMapfvARB(int map, int bufSize, @FFMNullable MemorySegment values);

    @FFMDefinition("void glGetnPixelMapuivARB(GLenum map, GLsizei bufSize, GLuint* values)")
    void GetnPixelMapuivARB(int map, int bufSize, @FFMNullable MemorySegment values);

    @FFMDefinition("void glGetnPixelMapusvARB(GLenum map, GLsizei bufSize, GLushort* values)")
    void GetnPixelMapusvARB(int map, int bufSize, @FFMNullable MemorySegment values);

    @FFMDefinition("void glGetnPolygonStippleARB(GLsizei bufSize, GLubyte* pattern)")
    void GetnPolygonStippleARB(int bufSize, @FFMNullable MemorySegment pattern);

    @FFMDefinition("void glGetnColorTableARB(GLenum target, GLenum format, GLenum type, GLsizei bufSize, void* table)")
    void GetnColorTableARB(int target, int format, int type, int bufSize, @FFMNullable MemorySegment table);

    @FFMDefinition("void glGetnConvolutionFilterARB(GLenum target, GLenum format, GLenum type, GLsizei bufSize, void* image)")
    void GetnConvolutionFilterARB(int target, int format, int type, int bufSize, @FFMNullable MemorySegment image);

    @FFMDefinition("void glGetnSeparableFilterARB(GLenum target, GLenum format, GLenum type, GLsizei rowBufSize, void* row, GLsizei columnBufSize, void* column, void* span)")
    void GetnSeparableFilterARB(int target, int format, int type, int rowBufSize, @FFMNullable MemorySegment row, int columnBufSize, @FFMNullable MemorySegment column, @FFMNullable MemorySegment span);

    @FFMDefinition("void glGetnHistogramARB(GLenum target, GLboolean reset, GLenum format, GLenum type, GLsizei bufSize, void* values)")
    void GetnHistogramARB(int target, boolean reset, int format, int type, int bufSize, @FFMNullable MemorySegment values);

    @FFMDefinition("void glGetnMinmaxARB(GLenum target, GLboolean reset, GLenum format, GLenum type, GLsizei bufSize, void* values)")
    void GetnMinmaxARB(int target, boolean reset, int format, int type, int bufSize, @FFMNullable MemorySegment values);

}
