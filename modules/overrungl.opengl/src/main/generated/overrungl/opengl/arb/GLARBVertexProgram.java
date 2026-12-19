// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_vertex_program`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBVertexProgram {
    public static final int GL_COLOR_SUM_ARB = 0x8458;
    public static final int GL_VERTEX_PROGRAM_ARB = 0x8620;
    public static final int GL_VERTEX_ATTRIB_ARRAY_ENABLED_ARB = 0x8622;
    public static final int GL_VERTEX_ATTRIB_ARRAY_SIZE_ARB = 0x8623;
    public static final int GL_VERTEX_ATTRIB_ARRAY_STRIDE_ARB = 0x8624;
    public static final int GL_VERTEX_ATTRIB_ARRAY_TYPE_ARB = 0x8625;
    public static final int GL_CURRENT_VERTEX_ATTRIB_ARB = 0x8626;
    public static final int GL_PROGRAM_LENGTH_ARB = 0x8627;
    public static final int GL_PROGRAM_STRING_ARB = 0x8628;
    public static final int GL_MAX_PROGRAM_MATRIX_STACK_DEPTH_ARB = 0x862E;
    public static final int GL_MAX_PROGRAM_MATRICES_ARB = 0x862F;
    public static final int GL_CURRENT_MATRIX_STACK_DEPTH_ARB = 0x8640;
    public static final int GL_CURRENT_MATRIX_ARB = 0x8641;
    public static final int GL_VERTEX_PROGRAM_POINT_SIZE_ARB = 0x8642;
    public static final int GL_VERTEX_PROGRAM_TWO_SIDE_ARB = 0x8643;
    public static final int GL_VERTEX_ATTRIB_ARRAY_POINTER_ARB = 0x8645;
    public static final int GL_PROGRAM_ERROR_POSITION_ARB = 0x864B;
    public static final int GL_PROGRAM_BINDING_ARB = 0x8677;
    public static final int GL_MAX_VERTEX_ATTRIBS_ARB = 0x8869;
    public static final int GL_VERTEX_ATTRIB_ARRAY_NORMALIZED_ARB = 0x886A;
    public static final int GL_PROGRAM_ERROR_STRING_ARB = 0x8874;
    public static final int GL_PROGRAM_FORMAT_ASCII_ARB = 0x8875;
    public static final int GL_PROGRAM_FORMAT_ARB = 0x8876;
    public static final int GL_PROGRAM_INSTRUCTIONS_ARB = 0x88A0;
    public static final int GL_MAX_PROGRAM_INSTRUCTIONS_ARB = 0x88A1;
    public static final int GL_PROGRAM_NATIVE_INSTRUCTIONS_ARB = 0x88A2;
    public static final int GL_MAX_PROGRAM_NATIVE_INSTRUCTIONS_ARB = 0x88A3;
    public static final int GL_PROGRAM_TEMPORARIES_ARB = 0x88A4;
    public static final int GL_MAX_PROGRAM_TEMPORARIES_ARB = 0x88A5;
    public static final int GL_PROGRAM_NATIVE_TEMPORARIES_ARB = 0x88A6;
    public static final int GL_MAX_PROGRAM_NATIVE_TEMPORARIES_ARB = 0x88A7;
    public static final int GL_PROGRAM_PARAMETERS_ARB = 0x88A8;
    public static final int GL_MAX_PROGRAM_PARAMETERS_ARB = 0x88A9;
    public static final int GL_PROGRAM_NATIVE_PARAMETERS_ARB = 0x88AA;
    public static final int GL_MAX_PROGRAM_NATIVE_PARAMETERS_ARB = 0x88AB;
    public static final int GL_PROGRAM_ATTRIBS_ARB = 0x88AC;
    public static final int GL_MAX_PROGRAM_ATTRIBS_ARB = 0x88AD;
    public static final int GL_PROGRAM_NATIVE_ATTRIBS_ARB = 0x88AE;
    public static final int GL_MAX_PROGRAM_NATIVE_ATTRIBS_ARB = 0x88AF;
    public static final int GL_PROGRAM_ADDRESS_REGISTERS_ARB = 0x88B0;
    public static final int GL_MAX_PROGRAM_ADDRESS_REGISTERS_ARB = 0x88B1;
    public static final int GL_PROGRAM_NATIVE_ADDRESS_REGISTERS_ARB = 0x88B2;
    public static final int GL_MAX_PROGRAM_NATIVE_ADDRESS_REGISTERS_ARB = 0x88B3;
    public static final int GL_MAX_PROGRAM_LOCAL_PARAMETERS_ARB = 0x88B4;
    public static final int GL_MAX_PROGRAM_ENV_PARAMETERS_ARB = 0x88B5;
    public static final int GL_PROGRAM_UNDER_NATIVE_LIMITS_ARB = 0x88B6;
    public static final int GL_TRANSPOSE_CURRENT_MATRIX_ARB = 0x88B7;
    public static final int GL_MATRIX0_ARB = 0x88C0;
    public static final int GL_MATRIX1_ARB = 0x88C1;
    public static final int GL_MATRIX2_ARB = 0x88C2;
    public static final int GL_MATRIX3_ARB = 0x88C3;
    public static final int GL_MATRIX4_ARB = 0x88C4;
    public static final int GL_MATRIX5_ARB = 0x88C5;
    public static final int GL_MATRIX6_ARB = 0x88C6;
    public static final int GL_MATRIX7_ARB = 0x88C7;
    public static final int GL_MATRIX8_ARB = 0x88C8;
    public static final int GL_MATRIX9_ARB = 0x88C9;
    public static final int GL_MATRIX10_ARB = 0x88CA;
    public static final int GL_MATRIX11_ARB = 0x88CB;
    public static final int GL_MATRIX12_ARB = 0x88CC;
    public static final int GL_MATRIX13_ARB = 0x88CD;
    public static final int GL_MATRIX14_ARB = 0x88CE;
    public static final int GL_MATRIX15_ARB = 0x88CF;
    public static final int GL_MATRIX16_ARB = 0x88D0;
    public static final int GL_MATRIX17_ARB = 0x88D1;
    public static final int GL_MATRIX18_ARB = 0x88D2;
    public static final int GL_MATRIX19_ARB = 0x88D3;
    public static final int GL_MATRIX20_ARB = 0x88D4;
    public static final int GL_MATRIX21_ARB = 0x88D5;
    public static final int GL_MATRIX22_ARB = 0x88D6;
    public static final int GL_MATRIX23_ARB = 0x88D7;
    public static final int GL_MATRIX24_ARB = 0x88D8;
    public static final int GL_MATRIX25_ARB = 0x88D9;
    public static final int GL_MATRIX26_ARB = 0x88DA;
    public static final int GL_MATRIX27_ARB = 0x88DB;
    public static final int GL_MATRIX28_ARB = 0x88DC;
    public static final int GL_MATRIX29_ARB = 0x88DD;
    public static final int GL_MATRIX30_ARB = 0x88DE;
    public static final int GL_MATRIX31_ARB = 0x88DF;

    @FFMDefinition("void glVertexAttrib1dARB(GLuint index, GLdouble x)")
    void VertexAttrib1dARB(int index, double x);

    @FFMDefinition("void glVertexAttrib1dvARB(GLuint index, const GLdouble* v)")
    void VertexAttrib1dvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib1fARB(GLuint index, GLfloat x)")
    void VertexAttrib1fARB(int index, float x);

    @FFMDefinition("void glVertexAttrib1fvARB(GLuint index, const GLfloat* v)")
    void VertexAttrib1fvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib1sARB(GLuint index, GLshort x)")
    void VertexAttrib1sARB(int index, short x);

    @FFMDefinition("void glVertexAttrib1svARB(GLuint index, const GLshort* v)")
    void VertexAttrib1svARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib2dARB(GLuint index, GLdouble x, GLdouble y)")
    void VertexAttrib2dARB(int index, double x, double y);

    @FFMDefinition("void glVertexAttrib2dvARB(GLuint index, const GLdouble* v)")
    void VertexAttrib2dvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib2fARB(GLuint index, GLfloat x, GLfloat y)")
    void VertexAttrib2fARB(int index, float x, float y);

    @FFMDefinition("void glVertexAttrib2fvARB(GLuint index, const GLfloat* v)")
    void VertexAttrib2fvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib2sARB(GLuint index, GLshort x, GLshort y)")
    void VertexAttrib2sARB(int index, short x, short y);

    @FFMDefinition("void glVertexAttrib2svARB(GLuint index, const GLshort* v)")
    void VertexAttrib2svARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib3dARB(GLuint index, GLdouble x, GLdouble y, GLdouble z)")
    void VertexAttrib3dARB(int index, double x, double y, double z);

    @FFMDefinition("void glVertexAttrib3dvARB(GLuint index, const GLdouble* v)")
    void VertexAttrib3dvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib3fARB(GLuint index, GLfloat x, GLfloat y, GLfloat z)")
    void VertexAttrib3fARB(int index, float x, float y, float z);

    @FFMDefinition("void glVertexAttrib3fvARB(GLuint index, const GLfloat* v)")
    void VertexAttrib3fvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib3sARB(GLuint index, GLshort x, GLshort y, GLshort z)")
    void VertexAttrib3sARB(int index, short x, short y, short z);

    @FFMDefinition("void glVertexAttrib3svARB(GLuint index, const GLshort* v)")
    void VertexAttrib3svARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4NbvARB(GLuint index, const GLbyte* v)")
    void VertexAttrib4NbvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4NivARB(GLuint index, const GLint* v)")
    void VertexAttrib4NivARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4NsvARB(GLuint index, const GLshort* v)")
    void VertexAttrib4NsvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4NubARB(GLuint index, GLubyte x, GLubyte y, GLubyte z, GLubyte w)")
    void VertexAttrib4NubARB(int index, byte x, byte y, byte z, byte w);

    @FFMDefinition("void glVertexAttrib4NubvARB(GLuint index, const GLubyte* v)")
    void VertexAttrib4NubvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4NuivARB(GLuint index, const GLuint* v)")
    void VertexAttrib4NuivARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4NusvARB(GLuint index, const GLushort* v)")
    void VertexAttrib4NusvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4bvARB(GLuint index, const GLbyte* v)")
    void VertexAttrib4bvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4dARB(GLuint index, GLdouble x, GLdouble y, GLdouble z, GLdouble w)")
    void VertexAttrib4dARB(int index, double x, double y, double z, double w);

    @FFMDefinition("void glVertexAttrib4dvARB(GLuint index, const GLdouble* v)")
    void VertexAttrib4dvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4fARB(GLuint index, GLfloat x, GLfloat y, GLfloat z, GLfloat w)")
    void VertexAttrib4fARB(int index, float x, float y, float z, float w);

    @FFMDefinition("void glVertexAttrib4fvARB(GLuint index, const GLfloat* v)")
    void VertexAttrib4fvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4ivARB(GLuint index, const GLint* v)")
    void VertexAttrib4ivARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4sARB(GLuint index, GLshort x, GLshort y, GLshort z, GLshort w)")
    void VertexAttrib4sARB(int index, short x, short y, short z, short w);

    @FFMDefinition("void glVertexAttrib4svARB(GLuint index, const GLshort* v)")
    void VertexAttrib4svARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4ubvARB(GLuint index, const GLubyte* v)")
    void VertexAttrib4ubvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4uivARB(GLuint index, const GLuint* v)")
    void VertexAttrib4uivARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttrib4usvARB(GLuint index, const GLushort* v)")
    void VertexAttrib4usvARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribPointerARB(GLuint index, GLint size, GLenum type, GLboolean normalized, GLsizei stride, const void* pointer)")
    void VertexAttribPointerARB(int index, int size, int type, boolean normalized, int stride, @FFMNullable MemorySegment pointer);

    @FFMDefinition("void glEnableVertexAttribArrayARB(GLuint index)")
    void EnableVertexAttribArrayARB(int index);

    @FFMDefinition("void glDisableVertexAttribArrayARB(GLuint index)")
    void DisableVertexAttribArrayARB(int index);

    @FFMDefinition("void glProgramStringARB(GLenum target, GLenum format, GLsizei len, const void* string)")
    void ProgramStringARB(int target, int format, int len, @FFMNullable MemorySegment string);

    @FFMDefinition("void glBindProgramARB(GLenum target, GLuint program)")
    void BindProgramARB(int target, int program);

    @FFMDefinition("void glDeleteProgramsARB(GLsizei n, const GLuint* programs)")
    void DeleteProgramsARB(int n, @FFMNullable MemorySegment programs);

    @FFMDefinition("void glGenProgramsARB(GLsizei n, GLuint* programs)")
    void GenProgramsARB(int n, @FFMNullable MemorySegment programs);

    @FFMDefinition("void glProgramEnvParameter4dARB(GLenum target, GLuint index, GLdouble x, GLdouble y, GLdouble z, GLdouble w)")
    void ProgramEnvParameter4dARB(int target, int index, double x, double y, double z, double w);

    @FFMDefinition("void glProgramEnvParameter4dvARB(GLenum target, GLuint index, const GLdouble* params)")
    void ProgramEnvParameter4dvARB(int target, int index, @FFMNullable MemorySegment params);

    @FFMDefinition("void glProgramEnvParameter4fARB(GLenum target, GLuint index, GLfloat x, GLfloat y, GLfloat z, GLfloat w)")
    void ProgramEnvParameter4fARB(int target, int index, float x, float y, float z, float w);

    @FFMDefinition("void glProgramEnvParameter4fvARB(GLenum target, GLuint index, const GLfloat* params)")
    void ProgramEnvParameter4fvARB(int target, int index, @FFMNullable MemorySegment params);

    @FFMDefinition("void glProgramLocalParameter4dARB(GLenum target, GLuint index, GLdouble x, GLdouble y, GLdouble z, GLdouble w)")
    void ProgramLocalParameter4dARB(int target, int index, double x, double y, double z, double w);

    @FFMDefinition("void glProgramLocalParameter4dvARB(GLenum target, GLuint index, const GLdouble* params)")
    void ProgramLocalParameter4dvARB(int target, int index, @FFMNullable MemorySegment params);

    @FFMDefinition("void glProgramLocalParameter4fARB(GLenum target, GLuint index, GLfloat x, GLfloat y, GLfloat z, GLfloat w)")
    void ProgramLocalParameter4fARB(int target, int index, float x, float y, float z, float w);

    @FFMDefinition("void glProgramLocalParameter4fvARB(GLenum target, GLuint index, const GLfloat* params)")
    void ProgramLocalParameter4fvARB(int target, int index, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetProgramEnvParameterdvARB(GLenum target, GLuint index, GLdouble* params)")
    void GetProgramEnvParameterdvARB(int target, int index, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetProgramEnvParameterfvARB(GLenum target, GLuint index, GLfloat* params)")
    void GetProgramEnvParameterfvARB(int target, int index, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetProgramLocalParameterdvARB(GLenum target, GLuint index, GLdouble* params)")
    void GetProgramLocalParameterdvARB(int target, int index, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetProgramLocalParameterfvARB(GLenum target, GLuint index, GLfloat* params)")
    void GetProgramLocalParameterfvARB(int target, int index, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetProgramivARB(GLenum target, GLenum pname, GLint* params)")
    void GetProgramivARB(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetProgramStringARB(GLenum target, GLenum pname, void* string)")
    void GetProgramStringARB(int target, int pname, @FFMNullable MemorySegment string);

    @FFMDefinition("void glGetVertexAttribdvARB(GLuint index, GLenum pname, GLdouble* params)")
    void GetVertexAttribdvARB(int index, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetVertexAttribfvARB(GLuint index, GLenum pname, GLfloat* params)")
    void GetVertexAttribfvARB(int index, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetVertexAttribivARB(GLuint index, GLenum pname, GLint* params)")
    void GetVertexAttribivARB(int index, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetVertexAttribPointervARB(GLuint index, GLenum pname, void** pointer)")
    void GetVertexAttribPointervARB(int index, int pname, @FFMNullable MemorySegment pointer);

    @FFMDefinition("GLboolean glIsProgramARB(GLuint program)")
    boolean IsProgramARB(int program);

}
