// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_vertex_shader`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTVertexShader {
    public static final int GL_VERTEX_SHADER_EXT = 0x8780;
    public static final int GL_VERTEX_SHADER_BINDING_EXT = 0x8781;
    public static final int GL_OP_INDEX_EXT = 0x8782;
    public static final int GL_OP_NEGATE_EXT = 0x8783;
    public static final int GL_OP_DOT3_EXT = 0x8784;
    public static final int GL_OP_DOT4_EXT = 0x8785;
    public static final int GL_OP_MUL_EXT = 0x8786;
    public static final int GL_OP_ADD_EXT = 0x8787;
    public static final int GL_OP_MADD_EXT = 0x8788;
    public static final int GL_OP_FRAC_EXT = 0x8789;
    public static final int GL_OP_MAX_EXT = 0x878A;
    public static final int GL_OP_MIN_EXT = 0x878B;
    public static final int GL_OP_SET_GE_EXT = 0x878C;
    public static final int GL_OP_SET_LT_EXT = 0x878D;
    public static final int GL_OP_CLAMP_EXT = 0x878E;
    public static final int GL_OP_FLOOR_EXT = 0x878F;
    public static final int GL_OP_ROUND_EXT = 0x8790;
    public static final int GL_OP_EXP_BASE_2_EXT = 0x8791;
    public static final int GL_OP_LOG_BASE_2_EXT = 0x8792;
    public static final int GL_OP_POWER_EXT = 0x8793;
    public static final int GL_OP_RECIP_EXT = 0x8794;
    public static final int GL_OP_RECIP_SQRT_EXT = 0x8795;
    public static final int GL_OP_SUB_EXT = 0x8796;
    public static final int GL_OP_CROSS_PRODUCT_EXT = 0x8797;
    public static final int GL_OP_MULTIPLY_MATRIX_EXT = 0x8798;
    public static final int GL_OP_MOV_EXT = 0x8799;
    public static final int GL_OUTPUT_VERTEX_EXT = 0x879A;
    public static final int GL_OUTPUT_COLOR0_EXT = 0x879B;
    public static final int GL_OUTPUT_COLOR1_EXT = 0x879C;
    public static final int GL_OUTPUT_TEXTURE_COORD0_EXT = 0x879D;
    public static final int GL_OUTPUT_TEXTURE_COORD1_EXT = 0x879E;
    public static final int GL_OUTPUT_TEXTURE_COORD2_EXT = 0x879F;
    public static final int GL_OUTPUT_TEXTURE_COORD3_EXT = 0x87A0;
    public static final int GL_OUTPUT_TEXTURE_COORD4_EXT = 0x87A1;
    public static final int GL_OUTPUT_TEXTURE_COORD5_EXT = 0x87A2;
    public static final int GL_OUTPUT_TEXTURE_COORD6_EXT = 0x87A3;
    public static final int GL_OUTPUT_TEXTURE_COORD7_EXT = 0x87A4;
    public static final int GL_OUTPUT_TEXTURE_COORD8_EXT = 0x87A5;
    public static final int GL_OUTPUT_TEXTURE_COORD9_EXT = 0x87A6;
    public static final int GL_OUTPUT_TEXTURE_COORD10_EXT = 0x87A7;
    public static final int GL_OUTPUT_TEXTURE_COORD11_EXT = 0x87A8;
    public static final int GL_OUTPUT_TEXTURE_COORD12_EXT = 0x87A9;
    public static final int GL_OUTPUT_TEXTURE_COORD13_EXT = 0x87AA;
    public static final int GL_OUTPUT_TEXTURE_COORD14_EXT = 0x87AB;
    public static final int GL_OUTPUT_TEXTURE_COORD15_EXT = 0x87AC;
    public static final int GL_OUTPUT_TEXTURE_COORD16_EXT = 0x87AD;
    public static final int GL_OUTPUT_TEXTURE_COORD17_EXT = 0x87AE;
    public static final int GL_OUTPUT_TEXTURE_COORD18_EXT = 0x87AF;
    public static final int GL_OUTPUT_TEXTURE_COORD19_EXT = 0x87B0;
    public static final int GL_OUTPUT_TEXTURE_COORD20_EXT = 0x87B1;
    public static final int GL_OUTPUT_TEXTURE_COORD21_EXT = 0x87B2;
    public static final int GL_OUTPUT_TEXTURE_COORD22_EXT = 0x87B3;
    public static final int GL_OUTPUT_TEXTURE_COORD23_EXT = 0x87B4;
    public static final int GL_OUTPUT_TEXTURE_COORD24_EXT = 0x87B5;
    public static final int GL_OUTPUT_TEXTURE_COORD25_EXT = 0x87B6;
    public static final int GL_OUTPUT_TEXTURE_COORD26_EXT = 0x87B7;
    public static final int GL_OUTPUT_TEXTURE_COORD27_EXT = 0x87B8;
    public static final int GL_OUTPUT_TEXTURE_COORD28_EXT = 0x87B9;
    public static final int GL_OUTPUT_TEXTURE_COORD29_EXT = 0x87BA;
    public static final int GL_OUTPUT_TEXTURE_COORD30_EXT = 0x87BB;
    public static final int GL_OUTPUT_TEXTURE_COORD31_EXT = 0x87BC;
    public static final int GL_OUTPUT_FOG_EXT = 0x87BD;
    public static final int GL_SCALAR_EXT = 0x87BE;
    public static final int GL_VECTOR_EXT = 0x87BF;
    public static final int GL_MATRIX_EXT = 0x87C0;
    public static final int GL_VARIANT_EXT = 0x87C1;
    public static final int GL_INVARIANT_EXT = 0x87C2;
    public static final int GL_LOCAL_CONSTANT_EXT = 0x87C3;
    public static final int GL_LOCAL_EXT = 0x87C4;
    public static final int GL_MAX_VERTEX_SHADER_INSTRUCTIONS_EXT = 0x87C5;
    public static final int GL_MAX_VERTEX_SHADER_VARIANTS_EXT = 0x87C6;
    public static final int GL_MAX_VERTEX_SHADER_INVARIANTS_EXT = 0x87C7;
    public static final int GL_MAX_VERTEX_SHADER_LOCAL_CONSTANTS_EXT = 0x87C8;
    public static final int GL_MAX_VERTEX_SHADER_LOCALS_EXT = 0x87C9;
    public static final int GL_MAX_OPTIMIZED_VERTEX_SHADER_INSTRUCTIONS_EXT = 0x87CA;
    public static final int GL_MAX_OPTIMIZED_VERTEX_SHADER_VARIANTS_EXT = 0x87CB;
    public static final int GL_MAX_OPTIMIZED_VERTEX_SHADER_LOCAL_CONSTANTS_EXT = 0x87CC;
    public static final int GL_MAX_OPTIMIZED_VERTEX_SHADER_INVARIANTS_EXT = 0x87CD;
    public static final int GL_MAX_OPTIMIZED_VERTEX_SHADER_LOCALS_EXT = 0x87CE;
    public static final int GL_VERTEX_SHADER_INSTRUCTIONS_EXT = 0x87CF;
    public static final int GL_VERTEX_SHADER_VARIANTS_EXT = 0x87D0;
    public static final int GL_VERTEX_SHADER_INVARIANTS_EXT = 0x87D1;
    public static final int GL_VERTEX_SHADER_LOCAL_CONSTANTS_EXT = 0x87D2;
    public static final int GL_VERTEX_SHADER_LOCALS_EXT = 0x87D3;
    public static final int GL_VERTEX_SHADER_OPTIMIZED_EXT = 0x87D4;
    public static final int GL_X_EXT = 0x87D5;
    public static final int GL_Y_EXT = 0x87D6;
    public static final int GL_Z_EXT = 0x87D7;
    public static final int GL_W_EXT = 0x87D8;
    public static final int GL_NEGATIVE_X_EXT = 0x87D9;
    public static final int GL_NEGATIVE_Y_EXT = 0x87DA;
    public static final int GL_NEGATIVE_Z_EXT = 0x87DB;
    public static final int GL_NEGATIVE_W_EXT = 0x87DC;
    public static final int GL_ZERO_EXT = 0x87DD;
    public static final int GL_ONE_EXT = 0x87DE;
    public static final int GL_NEGATIVE_ONE_EXT = 0x87DF;
    public static final int GL_NORMALIZED_RANGE_EXT = 0x87E0;
    public static final int GL_FULL_RANGE_EXT = 0x87E1;
    public static final int GL_CURRENT_VERTEX_EXT = 0x87E2;
    public static final int GL_MVP_MATRIX_EXT = 0x87E3;
    public static final int GL_VARIANT_VALUE_EXT = 0x87E4;
    public static final int GL_VARIANT_DATATYPE_EXT = 0x87E5;
    public static final int GL_VARIANT_ARRAY_STRIDE_EXT = 0x87E6;
    public static final int GL_VARIANT_ARRAY_TYPE_EXT = 0x87E7;
    public static final int GL_VARIANT_ARRAY_EXT = 0x87E8;
    public static final int GL_VARIANT_ARRAY_POINTER_EXT = 0x87E9;
    public static final int GL_INVARIANT_VALUE_EXT = 0x87EA;
    public static final int GL_INVARIANT_DATATYPE_EXT = 0x87EB;
    public static final int GL_LOCAL_CONSTANT_VALUE_EXT = 0x87EC;
    public static final int GL_LOCAL_CONSTANT_DATATYPE_EXT = 0x87ED;

    @FFMDefinition("void glBeginVertexShaderEXT()")
    void BeginVertexShaderEXT();

    @FFMDefinition("void glEndVertexShaderEXT()")
    void EndVertexShaderEXT();

    @FFMDefinition("void glBindVertexShaderEXT(GLuint id)")
    void BindVertexShaderEXT(int id);

    @FFMDefinition("GLuint glGenVertexShadersEXT(GLuint range)")
    int GenVertexShadersEXT(int range);

    @FFMDefinition("void glDeleteVertexShaderEXT(GLuint id)")
    void DeleteVertexShaderEXT(int id);

    @FFMDefinition("void glShaderOp1EXT(GLenum op, GLuint res, GLuint arg1)")
    void ShaderOp1EXT(int op, int res, int arg1);

    @FFMDefinition("void glShaderOp2EXT(GLenum op, GLuint res, GLuint arg1, GLuint arg2)")
    void ShaderOp2EXT(int op, int res, int arg1, int arg2);

    @FFMDefinition("void glShaderOp3EXT(GLenum op, GLuint res, GLuint arg1, GLuint arg2, GLuint arg3)")
    void ShaderOp3EXT(int op, int res, int arg1, int arg2, int arg3);

    @FFMDefinition("void glSwizzleEXT(GLuint res, GLuint in, GLenum outX, GLenum outY, GLenum outZ, GLenum outW)")
    void SwizzleEXT(int res, int in, int outX, int outY, int outZ, int outW);

    @FFMDefinition("void glWriteMaskEXT(GLuint res, GLuint in, GLenum outX, GLenum outY, GLenum outZ, GLenum outW)")
    void WriteMaskEXT(int res, int in, int outX, int outY, int outZ, int outW);

    @FFMDefinition("void glInsertComponentEXT(GLuint res, GLuint src, GLuint num)")
    void InsertComponentEXT(int res, int src, int num);

    @FFMDefinition("void glExtractComponentEXT(GLuint res, GLuint src, GLuint num)")
    void ExtractComponentEXT(int res, int src, int num);

    @FFMDefinition("GLuint glGenSymbolsEXT(GLenum datatype, GLenum storagetype, GLenum range, GLuint components)")
    int GenSymbolsEXT(int datatype, int storagetype, int range, int components);

    @FFMDefinition("void glSetInvariantEXT(GLuint id, GLenum type, const void* addr)")
    void SetInvariantEXT(int id, int type, @FFMNullable MemorySegment addr);

    @FFMDefinition("void glSetLocalConstantEXT(GLuint id, GLenum type, const void* addr)")
    void SetLocalConstantEXT(int id, int type, @FFMNullable MemorySegment addr);

    @FFMDefinition("void glVariantbvEXT(GLuint id, const GLbyte* addr)")
    void VariantbvEXT(int id, @FFMNullable MemorySegment addr);

    @FFMDefinition("void glVariantsvEXT(GLuint id, const GLshort* addr)")
    void VariantsvEXT(int id, @FFMNullable MemorySegment addr);

    @FFMDefinition("void glVariantivEXT(GLuint id, const GLint* addr)")
    void VariantivEXT(int id, @FFMNullable MemorySegment addr);

    @FFMDefinition("void glVariantfvEXT(GLuint id, const GLfloat* addr)")
    void VariantfvEXT(int id, @FFMNullable MemorySegment addr);

    @FFMDefinition("void glVariantdvEXT(GLuint id, const GLdouble* addr)")
    void VariantdvEXT(int id, @FFMNullable MemorySegment addr);

    @FFMDefinition("void glVariantubvEXT(GLuint id, const GLubyte* addr)")
    void VariantubvEXT(int id, @FFMNullable MemorySegment addr);

    @FFMDefinition("void glVariantusvEXT(GLuint id, const GLushort* addr)")
    void VariantusvEXT(int id, @FFMNullable MemorySegment addr);

    @FFMDefinition("void glVariantuivEXT(GLuint id, const GLuint* addr)")
    void VariantuivEXT(int id, @FFMNullable MemorySegment addr);

    @FFMDefinition("void glVariantPointerEXT(GLuint id, GLenum type, GLuint stride, const void* addr)")
    void VariantPointerEXT(int id, int type, int stride, @FFMNullable MemorySegment addr);

    @FFMDefinition("void glEnableVariantClientStateEXT(GLuint id)")
    void EnableVariantClientStateEXT(int id);

    @FFMDefinition("void glDisableVariantClientStateEXT(GLuint id)")
    void DisableVariantClientStateEXT(int id);

    @FFMDefinition("GLuint glBindLightParameterEXT(GLenum light, GLenum value)")
    int BindLightParameterEXT(int light, int value);

    @FFMDefinition("GLuint glBindMaterialParameterEXT(GLenum face, GLenum value)")
    int BindMaterialParameterEXT(int face, int value);

    @FFMDefinition("GLuint glBindTexGenParameterEXT(GLenum unit, GLenum coord, GLenum value)")
    int BindTexGenParameterEXT(int unit, int coord, int value);

    @FFMDefinition("GLuint glBindTextureUnitParameterEXT(GLenum unit, GLenum value)")
    int BindTextureUnitParameterEXT(int unit, int value);

    @FFMDefinition("GLuint glBindParameterEXT(GLenum value)")
    int BindParameterEXT(int value);

    @FFMDefinition("GLboolean glIsVariantEnabledEXT(GLuint id, GLenum cap)")
    boolean IsVariantEnabledEXT(int id, int cap);

    @FFMDefinition("void glGetVariantBooleanvEXT(GLuint id, GLenum value, GLboolean* data)")
    void GetVariantBooleanvEXT(int id, int value, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetVariantIntegervEXT(GLuint id, GLenum value, GLint* data)")
    void GetVariantIntegervEXT(int id, int value, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetVariantFloatvEXT(GLuint id, GLenum value, GLfloat* data)")
    void GetVariantFloatvEXT(int id, int value, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetVariantPointervEXT(GLuint id, GLenum value, void** data)")
    void GetVariantPointervEXT(int id, int value, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetInvariantBooleanvEXT(GLuint id, GLenum value, GLboolean* data)")
    void GetInvariantBooleanvEXT(int id, int value, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetInvariantIntegervEXT(GLuint id, GLenum value, GLint* data)")
    void GetInvariantIntegervEXT(int id, int value, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetInvariantFloatvEXT(GLuint id, GLenum value, GLfloat* data)")
    void GetInvariantFloatvEXT(int id, int value, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetLocalConstantBooleanvEXT(GLuint id, GLenum value, GLboolean* data)")
    void GetLocalConstantBooleanvEXT(int id, int value, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetLocalConstantIntegervEXT(GLuint id, GLenum value, GLint* data)")
    void GetLocalConstantIntegervEXT(int id, int value, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetLocalConstantFloatvEXT(GLuint id, GLenum value, GLfloat* data)")
    void GetLocalConstantFloatvEXT(int id, int value, @FFMNullable MemorySegment data);

}
