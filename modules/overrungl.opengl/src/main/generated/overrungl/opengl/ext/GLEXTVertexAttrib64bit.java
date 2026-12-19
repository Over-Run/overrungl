// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_vertex_attrib_64bit`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTVertexAttrib64bit {
    public static final int GL_DOUBLE = 0x140A;
    public static final int GL_DOUBLE_VEC2_EXT = 0x8FFC;
    public static final int GL_DOUBLE_VEC3_EXT = 0x8FFD;
    public static final int GL_DOUBLE_VEC4_EXT = 0x8FFE;
    public static final int GL_DOUBLE_MAT2_EXT = 0x8F46;
    public static final int GL_DOUBLE_MAT3_EXT = 0x8F47;
    public static final int GL_DOUBLE_MAT4_EXT = 0x8F48;
    public static final int GL_DOUBLE_MAT2x3_EXT = 0x8F49;
    public static final int GL_DOUBLE_MAT2x4_EXT = 0x8F4A;
    public static final int GL_DOUBLE_MAT3x2_EXT = 0x8F4B;
    public static final int GL_DOUBLE_MAT3x4_EXT = 0x8F4C;
    public static final int GL_DOUBLE_MAT4x2_EXT = 0x8F4D;
    public static final int GL_DOUBLE_MAT4x3_EXT = 0x8F4E;

    @FFMDefinition("void glVertexAttribL1dEXT(GLuint index, GLdouble x)")
    void VertexAttribL1dEXT(int index, double x);

    @FFMDefinition("void glVertexAttribL2dEXT(GLuint index, GLdouble x, GLdouble y)")
    void VertexAttribL2dEXT(int index, double x, double y);

    @FFMDefinition("void glVertexAttribL3dEXT(GLuint index, GLdouble x, GLdouble y, GLdouble z)")
    void VertexAttribL3dEXT(int index, double x, double y, double z);

    @FFMDefinition("void glVertexAttribL4dEXT(GLuint index, GLdouble x, GLdouble y, GLdouble z, GLdouble w)")
    void VertexAttribL4dEXT(int index, double x, double y, double z, double w);

    @FFMDefinition("void glVertexAttribL1dvEXT(GLuint index, const GLdouble* v)")
    void VertexAttribL1dvEXT(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribL2dvEXT(GLuint index, const GLdouble* v)")
    void VertexAttribL2dvEXT(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribL3dvEXT(GLuint index, const GLdouble* v)")
    void VertexAttribL3dvEXT(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribL4dvEXT(GLuint index, const GLdouble* v)")
    void VertexAttribL4dvEXT(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribLPointerEXT(GLuint index, GLint size, GLenum type, GLsizei stride, const void* pointer)")
    void VertexAttribLPointerEXT(int index, int size, int type, int stride, @FFMNullable MemorySegment pointer);

    @FFMDefinition("void glGetVertexAttribLdvEXT(GLuint index, GLenum pname, GLdouble* params)")
    void GetVertexAttribLdvEXT(int index, int pname, @FFMNullable MemorySegment params);

}
