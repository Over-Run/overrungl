// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_fragment_program`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBFragmentProgram {
    public static final int GL_FRAGMENT_PROGRAM_ARB = 0x8804;
    public static final int GL_PROGRAM_FORMAT_ASCII_ARB = 0x8875;
    public static final int GL_PROGRAM_LENGTH_ARB = 0x8627;
    public static final int GL_PROGRAM_FORMAT_ARB = 0x8876;
    public static final int GL_PROGRAM_BINDING_ARB = 0x8677;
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
    public static final int GL_MAX_PROGRAM_LOCAL_PARAMETERS_ARB = 0x88B4;
    public static final int GL_MAX_PROGRAM_ENV_PARAMETERS_ARB = 0x88B5;
    public static final int GL_PROGRAM_UNDER_NATIVE_LIMITS_ARB = 0x88B6;
    public static final int GL_PROGRAM_ALU_INSTRUCTIONS_ARB = 0x8805;
    public static final int GL_PROGRAM_TEX_INSTRUCTIONS_ARB = 0x8806;
    public static final int GL_PROGRAM_TEX_INDIRECTIONS_ARB = 0x8807;
    public static final int GL_PROGRAM_NATIVE_ALU_INSTRUCTIONS_ARB = 0x8808;
    public static final int GL_PROGRAM_NATIVE_TEX_INSTRUCTIONS_ARB = 0x8809;
    public static final int GL_PROGRAM_NATIVE_TEX_INDIRECTIONS_ARB = 0x880A;
    public static final int GL_MAX_PROGRAM_ALU_INSTRUCTIONS_ARB = 0x880B;
    public static final int GL_MAX_PROGRAM_TEX_INSTRUCTIONS_ARB = 0x880C;
    public static final int GL_MAX_PROGRAM_TEX_INDIRECTIONS_ARB = 0x880D;
    public static final int GL_MAX_PROGRAM_NATIVE_ALU_INSTRUCTIONS_ARB = 0x880E;
    public static final int GL_MAX_PROGRAM_NATIVE_TEX_INSTRUCTIONS_ARB = 0x880F;
    public static final int GL_MAX_PROGRAM_NATIVE_TEX_INDIRECTIONS_ARB = 0x8810;
    public static final int GL_PROGRAM_STRING_ARB = 0x8628;
    public static final int GL_PROGRAM_ERROR_POSITION_ARB = 0x864B;
    public static final int GL_CURRENT_MATRIX_ARB = 0x8641;
    public static final int GL_TRANSPOSE_CURRENT_MATRIX_ARB = 0x88B7;
    public static final int GL_CURRENT_MATRIX_STACK_DEPTH_ARB = 0x8640;
    public static final int GL_MAX_PROGRAM_MATRICES_ARB = 0x862F;
    public static final int GL_MAX_PROGRAM_MATRIX_STACK_DEPTH_ARB = 0x862E;
    public static final int GL_MAX_TEXTURE_COORDS_ARB = 0x8871;
    public static final int GL_MAX_TEXTURE_IMAGE_UNITS_ARB = 0x8872;
    public static final int GL_PROGRAM_ERROR_STRING_ARB = 0x8874;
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

    @FFMDefinition("GLboolean glIsProgramARB(GLuint program)")
    boolean IsProgramARB(int program);

}
