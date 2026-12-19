// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_vertex_attrib_64bit`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBVertexAttrib64bit {
    public static final int GL_RGB32I = 0x8D83;
    public static final int GL_DOUBLE_VEC2 = 0x8FFC;
    public static final int GL_DOUBLE_VEC3 = 0x8FFD;
    public static final int GL_DOUBLE_VEC4 = 0x8FFE;
    public static final int GL_DOUBLE_MAT2 = 0x8F46;
    public static final int GL_DOUBLE_MAT3 = 0x8F47;
    public static final int GL_DOUBLE_MAT4 = 0x8F48;
    public static final int GL_DOUBLE_MAT2x3 = 0x8F49;
    public static final int GL_DOUBLE_MAT2x4 = 0x8F4A;
    public static final int GL_DOUBLE_MAT3x2 = 0x8F4B;
    public static final int GL_DOUBLE_MAT3x4 = 0x8F4C;
    public static final int GL_DOUBLE_MAT4x2 = 0x8F4D;
    public static final int GL_DOUBLE_MAT4x3 = 0x8F4E;

    @FFMDefinition("void glVertexAttribL1d(GLuint index, GLdouble x)")
    void VertexAttribL1d(int index, double x);

    @FFMDefinition("void glVertexAttribL2d(GLuint index, GLdouble x, GLdouble y)")
    void VertexAttribL2d(int index, double x, double y);

    @FFMDefinition("void glVertexAttribL3d(GLuint index, GLdouble x, GLdouble y, GLdouble z)")
    void VertexAttribL3d(int index, double x, double y, double z);

    @FFMDefinition("void glVertexAttribL4d(GLuint index, GLdouble x, GLdouble y, GLdouble z, GLdouble w)")
    void VertexAttribL4d(int index, double x, double y, double z, double w);

    @FFMDefinition("void glVertexAttribL1dv(GLuint index, const GLdouble* v)")
    void VertexAttribL1dv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribL2dv(GLuint index, const GLdouble* v)")
    void VertexAttribL2dv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribL3dv(GLuint index, const GLdouble* v)")
    void VertexAttribL3dv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribL4dv(GLuint index, const GLdouble* v)")
    void VertexAttribL4dv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribLPointer(GLuint index, GLint size, GLenum type, GLsizei stride, const void* pointer)")
    void VertexAttribLPointer(int index, int size, int type, int stride, @FFMNullable MemorySegment pointer);

    @FFMDefinition("void glGetVertexAttribLdv(GLuint index, GLenum pname, GLdouble* params)")
    void GetVertexAttribLdv(int index, int pname, @FFMNullable MemorySegment params);

}
