// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_vertex_shader`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBVertexShader {
    public static final int GL_VERTEX_SHADER_ARB = 0x8B31;
    public static final int GL_MAX_VERTEX_UNIFORM_COMPONENTS_ARB = 0x8B4A;
    public static final int GL_MAX_VARYING_FLOATS_ARB = 0x8B4B;
    public static final int GL_MAX_VERTEX_TEXTURE_IMAGE_UNITS_ARB = 0x8B4C;
    public static final int GL_MAX_COMBINED_TEXTURE_IMAGE_UNITS_ARB = 0x8B4D;
    public static final int GL_OBJECT_ACTIVE_ATTRIBUTES_ARB = 0x8B89;
    public static final int GL_OBJECT_ACTIVE_ATTRIBUTE_MAX_LENGTH_ARB = 0x8B8A;
    public static final int GL_MAX_VERTEX_ATTRIBS_ARB = 0x8869;
    public static final int GL_MAX_TEXTURE_IMAGE_UNITS_ARB = 0x8872;
    public static final int GL_MAX_TEXTURE_COORDS_ARB = 0x8871;
    public static final int GL_VERTEX_PROGRAM_POINT_SIZE_ARB = 0x8642;
    public static final int GL_VERTEX_PROGRAM_TWO_SIDE_ARB = 0x8643;
    public static final int GL_VERTEX_ATTRIB_ARRAY_ENABLED_ARB = 0x8622;
    public static final int GL_VERTEX_ATTRIB_ARRAY_SIZE_ARB = 0x8623;
    public static final int GL_VERTEX_ATTRIB_ARRAY_STRIDE_ARB = 0x8624;
    public static final int GL_VERTEX_ATTRIB_ARRAY_TYPE_ARB = 0x8625;
    public static final int GL_VERTEX_ATTRIB_ARRAY_NORMALIZED_ARB = 0x886A;
    public static final int GL_CURRENT_VERTEX_ATTRIB_ARB = 0x8626;
    public static final int GL_VERTEX_ATTRIB_ARRAY_POINTER_ARB = 0x8645;
    public static final int GL_FLOAT = 0x1406;
    public static final int GL_FLOAT_VEC2_ARB = 0x8B50;
    public static final int GL_FLOAT_VEC3_ARB = 0x8B51;
    public static final int GL_FLOAT_VEC4_ARB = 0x8B52;
    public static final int GL_FLOAT_MAT2_ARB = 0x8B5A;
    public static final int GL_FLOAT_MAT3_ARB = 0x8B5B;
    public static final int GL_FLOAT_MAT4_ARB = 0x8B5C;

    @FFMDefinition("void glVertexAttrib1fARB(GLuint index, GLfloat x)")
    void VertexAttrib1fARB(int index, float x);

    @FFMDefinition("void glVertexAttrib1sARB(GLuint index, GLshort x)")
    void VertexAttrib1sARB(int index, short x);

    @FFMDefinition("void glVertexAttrib1dARB(GLuint index, GLdouble x)")
    void VertexAttrib1dARB(int index, double x);

    @FFMDefinition("void glVertexAttrib2fARB(GLuint index, GLfloat x, GLfloat y)")
    void VertexAttrib2fARB(int index, float x, float y);

    @FFMDefinition("void glVertexAttrib2sARB(GLuint index, GLshort x, GLshort y)")
    void VertexAttrib2sARB(int index, short x, short y);

    @FFMDefinition("void glVertexAttrib2dARB(GLuint index, GLdouble x, GLdouble y)")
    void VertexAttrib2dARB(int index, double x, double y);

    @FFMDefinition("void glVertexAttrib3fARB(GLuint index, GLfloat x, GLfloat y, GLfloat z)")
    void VertexAttrib3fARB(int index, float x, float y, float z);

    @FFMDefinition("void glVertexAttrib3sARB(GLuint index, GLshort x, GLshort y, GLshort z)")
    void VertexAttrib3sARB(int index, short x, short y, short z);

    @FFMDefinition("void glVertexAttrib3dARB(GLuint index, GLdouble x, GLdouble y, GLdouble z)")
    void VertexAttrib3dARB(int index, double x, double y, double z);

    @FFMDefinition("void glVertexAttrib4fARB(GLuint index, GLfloat x, GLfloat y, GLfloat z, GLfloat w)")
    void VertexAttrib4fARB(int index, float x, float y, float z, float w);

    @FFMDefinition("void glVertexAttrib4sARB(GLuint index, GLshort x, GLshort y, GLshort z, GLshort w)")
    void VertexAttrib4sARB(int index, short x, short y, short z, short w);

    @FFMDefinition("void glVertexAttrib4dARB(GLuint index, GLdouble x, GLdouble y, GLdouble z, GLdouble w)")
    void VertexAttrib4dARB(int index, double x, double y, double z, double w);

    @FFMDefinition("void glVertexAttrib4NubARB(GLuint index, GLubyte x, GLubyte y, GLubyte z, GLubyte w)")
    void VertexAttrib4NubARB(int index, byte x, byte y, byte z, byte w);

    @FFMDefinition("void glVertexAttrib1fvARB(GLuint index, const GLfloat* v)")
    void VertexAttrib1fvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib1svARB(GLuint index, const GLshort* v)")
    void VertexAttrib1svARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib1dvARB(GLuint index, const GLdouble* v)")
    void VertexAttrib1dvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib2fvARB(GLuint index, const GLfloat* v)")
    void VertexAttrib2fvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib2svARB(GLuint index, const GLshort* v)")
    void VertexAttrib2svARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib2dvARB(GLuint index, const GLdouble* v)")
    void VertexAttrib2dvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib3fvARB(GLuint index, const GLfloat* v)")
    void VertexAttrib3fvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib3svARB(GLuint index, const GLshort* v)")
    void VertexAttrib3svARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib3dvARB(GLuint index, const GLdouble* v)")
    void VertexAttrib3dvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4fvARB(GLuint index, const GLfloat* v)")
    void VertexAttrib4fvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4svARB(GLuint index, const GLshort* v)")
    void VertexAttrib4svARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4dvARB(GLuint index, const GLdouble* v)")
    void VertexAttrib4dvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4ivARB(GLuint index, const GLint* v)")
    void VertexAttrib4ivARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4bvARB(GLuint index, const GLbyte* v)")
    void VertexAttrib4bvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4ubvARB(GLuint index, const GLubyte* v)")
    void VertexAttrib4ubvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4usvARB(GLuint index, const GLushort* v)")
    void VertexAttrib4usvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4uivARB(GLuint index, const GLuint* v)")
    void VertexAttrib4uivARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4NbvARB(GLuint index, const GLbyte* v)")
    void VertexAttrib4NbvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4NsvARB(GLuint index, const GLshort* v)")
    void VertexAttrib4NsvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4NivARB(GLuint index, const GLint* v)")
    void VertexAttrib4NivARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4NubvARB(GLuint index, const GLubyte* v)")
    void VertexAttrib4NubvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4NusvARB(GLuint index, const GLushort* v)")
    void VertexAttrib4NusvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4NuivARB(GLuint index, const GLuint* v)")
    void VertexAttrib4NuivARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribPointerARB(GLuint index, GLint size, GLenum type, GLboolean normalized, GLsizei stride, const void* pointer)")
    void VertexAttribPointerARB(int index, int size, int type, boolean normalized, int stride, @FFMNullable MemorySegment pointer);

    @FFMDefinition("void glEnableVertexAttribArrayARB(GLuint index)")
    void EnableVertexAttribArrayARB(int index);

    @FFMDefinition("void glDisableVertexAttribArrayARB(GLuint index)")
    void DisableVertexAttribArrayARB(int index);

    @FFMDefinition("void glBindAttribLocationARB(GLhandleARB programObj, GLuint index, const GLcharARB* name)")
    void BindAttribLocationARB(int programObj, int index, @FFMNullable MemorySegment name);

    @FFMDefinition("void glGetActiveAttribARB(GLhandleARB programObj, GLuint index, GLsizei maxLength, GLsizei* length, GLint* size, GLenum* type, GLcharARB* name)")
    void GetActiveAttribARB(int programObj, int index, int maxLength, @FFMNullable MemorySegment length, @FFMNullable MemorySegment size, @FFMNullable MemorySegment type, @FFMNullable MemorySegment name);

    @FFMDefinition("GLint glGetAttribLocationARB(GLhandleARB programObj, const GLcharARB* name)")
    int GetAttribLocationARB(int programObj, @FFMNullable MemorySegment name);

    @FFMDefinition("void glGetVertexAttribdvARB(GLuint index, GLenum pname, GLdouble* params)")
    void GetVertexAttribdvARB(int index, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetVertexAttribfvARB(GLuint index, GLenum pname, GLfloat* params)")
    void GetVertexAttribfvARB(int index, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetVertexAttribivARB(GLuint index, GLenum pname, GLint* params)")
    void GetVertexAttribivARB(int index, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetVertexAttribPointervARB(GLuint index, GLenum pname, void** pointer)")
    void GetVertexAttribPointervARB(int index, int pname, @FFMNullable MemorySegment pointer);

}
