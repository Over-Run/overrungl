// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_viewport_array`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBViewportArray {
    public static final int GL_SCISSOR_BOX = 0x0C10;
    public static final int GL_VIEWPORT = 0x0BA2;
    public static final int GL_DEPTH_RANGE = 0x0B70;
    public static final int GL_SCISSOR_TEST = 0x0C11;
    public static final int GL_MAX_VIEWPORTS = 0x825B;
    public static final int GL_VIEWPORT_SUBPIXEL_BITS = 0x825C;
    public static final int GL_VIEWPORT_BOUNDS_RANGE = 0x825D;
    public static final int GL_LAYER_PROVOKING_VERTEX = 0x825E;
    public static final int GL_VIEWPORT_INDEX_PROVOKING_VERTEX = 0x825F;
    public static final int GL_UNDEFINED_VERTEX = 0x8260;
    public static final int GL_FIRST_VERTEX_CONVENTION = 0x8E4D;
    public static final int GL_LAST_VERTEX_CONVENTION = 0x8E4E;
    public static final int GL_PROVOKING_VERTEX = 0x8E4F;

    @FFMDefinition("void glViewportArrayv(GLuint first, GLsizei count, const GLfloat* v)")
    void ViewportArrayv(int first, int count, @FFMNullable MemorySegment v);

    @FFMDefinition("void glViewportIndexedf(GLuint index, GLfloat x, GLfloat y, GLfloat w, GLfloat h)")
    void ViewportIndexedf(int index, float x, float y, float w, float h);

    @FFMDefinition("void glViewportIndexedfv(GLuint index, const GLfloat* v)")
    void ViewportIndexedfv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glScissorArrayv(GLuint first, GLsizei count, const GLint* v)")
    void ScissorArrayv(int first, int count, @FFMNullable MemorySegment v);

    @FFMDefinition("void glScissorIndexed(GLuint index, GLint left, GLint bottom, GLsizei width, GLsizei height)")
    void ScissorIndexed(int index, int left, int bottom, int width, int height);

    @FFMDefinition("void glScissorIndexedv(GLuint index, const GLint* v)")
    void ScissorIndexedv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glDepthRangeArrayv(GLuint first, GLsizei count, const GLdouble* v)")
    void DepthRangeArrayv(int first, int count, @FFMNullable MemorySegment v);

    @FFMDefinition("void glDepthRangeIndexed(GLuint index, GLdouble n, GLdouble f)")
    void DepthRangeIndexed(int index, double n, double f);

    @FFMDefinition("void glGetFloati_v(GLenum target, GLuint index, GLfloat* data)")
    void GetFloati_v(int target, int index, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetDoublei_v(GLenum target, GLuint index, GLdouble* data)")
    void GetDoublei_v(int target, int index, @FFMNullable MemorySegment data);

    @FFMDefinition("void glDepthRangeArraydvNV(GLuint first, GLsizei count, const GLdouble* v)")
    void DepthRangeArraydvNV(int first, int count, @FFMNullable MemorySegment v);

    @FFMDefinition("void glDepthRangeIndexeddNV(GLuint index, GLdouble n, GLdouble f)")
    void DepthRangeIndexeddNV(int index, double n, double f);

}
