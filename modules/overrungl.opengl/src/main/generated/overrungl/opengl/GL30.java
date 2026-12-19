// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import static overrungl.internal.RuntimeHelper.*;
/// Constants and functions of OpenGL 3.0.
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GL30 extends GL21 {
    public static final int GL_COMPARE_REF_TO_TEXTURE = 0x884E;
    public static final int GL_CLIP_DISTANCE0 = 0x3000;
    public static final int GL_CLIP_DISTANCE1 = 0x3001;
    public static final int GL_CLIP_DISTANCE2 = 0x3002;
    public static final int GL_CLIP_DISTANCE3 = 0x3003;
    public static final int GL_CLIP_DISTANCE4 = 0x3004;
    public static final int GL_CLIP_DISTANCE5 = 0x3005;
    public static final int GL_CLIP_DISTANCE6 = 0x3006;
    public static final int GL_CLIP_DISTANCE7 = 0x3007;
    public static final int GL_MAX_CLIP_DISTANCES = 0x0D32;
    public static final int GL_MAJOR_VERSION = 0x821B;
    public static final int GL_MINOR_VERSION = 0x821C;
    public static final int GL_NUM_EXTENSIONS = 0x821D;
    public static final int GL_CONTEXT_FLAGS = 0x821E;
    public static final int GL_COMPRESSED_RED = 0x8225;
    public static final int GL_COMPRESSED_RG = 0x8226;
    public static final int GL_CONTEXT_FLAG_FORWARD_COMPATIBLE_BIT = 0x00000001;
    public static final int GL_RGBA32F = 0x8814;
    public static final int GL_RGB32F = 0x8815;
    public static final int GL_RGBA16F = 0x881A;
    public static final int GL_RGB16F = 0x881B;
    public static final int GL_VERTEX_ATTRIB_ARRAY_INTEGER = 0x88FD;
    public static final int GL_MAX_ARRAY_TEXTURE_LAYERS = 0x88FF;
    public static final int GL_MIN_PROGRAM_TEXEL_OFFSET = 0x8904;
    public static final int GL_MAX_PROGRAM_TEXEL_OFFSET = 0x8905;
    public static final int GL_CLAMP_READ_COLOR = 0x891C;
    public static final int GL_FIXED_ONLY = 0x891D;
    public static final int GL_MAX_VARYING_COMPONENTS = 0x8B4B;
    public static final int GL_TEXTURE_1D_ARRAY = 0x8C18;
    public static final int GL_PROXY_TEXTURE_1D_ARRAY = 0x8C19;
    public static final int GL_TEXTURE_2D_ARRAY = 0x8C1A;
    public static final int GL_PROXY_TEXTURE_2D_ARRAY = 0x8C1B;
    public static final int GL_TEXTURE_BINDING_1D_ARRAY = 0x8C1C;
    public static final int GL_TEXTURE_BINDING_2D_ARRAY = 0x8C1D;
    public static final int GL_R11F_G11F_B10F = 0x8C3A;
    public static final int GL_UNSIGNED_INT_10F_11F_11F_REV = 0x8C3B;
    public static final int GL_RGB9_E5 = 0x8C3D;
    public static final int GL_UNSIGNED_INT_5_9_9_9_REV = 0x8C3E;
    public static final int GL_TEXTURE_SHARED_SIZE = 0x8C3F;
    public static final int GL_TRANSFORM_FEEDBACK_VARYING_MAX_LENGTH = 0x8C76;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_MODE = 0x8C7F;
    public static final int GL_MAX_TRANSFORM_FEEDBACK_SEPARATE_COMPONENTS = 0x8C80;
    public static final int GL_TRANSFORM_FEEDBACK_VARYINGS = 0x8C83;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_START = 0x8C84;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_SIZE = 0x8C85;
    public static final int GL_PRIMITIVES_GENERATED = 0x8C87;
    public static final int GL_TRANSFORM_FEEDBACK_PRIMITIVES_WRITTEN = 0x8C88;
    public static final int GL_RASTERIZER_DISCARD = 0x8C89;
    public static final int GL_MAX_TRANSFORM_FEEDBACK_INTERLEAVED_COMPONENTS = 0x8C8A;
    public static final int GL_MAX_TRANSFORM_FEEDBACK_SEPARATE_ATTRIBS = 0x8C8B;
    public static final int GL_INTERLEAVED_ATTRIBS = 0x8C8C;
    public static final int GL_SEPARATE_ATTRIBS = 0x8C8D;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER = 0x8C8E;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_BINDING = 0x8C8F;
    public static final int GL_RGBA32UI = 0x8D70;
    public static final int GL_RGB32UI = 0x8D71;
    public static final int GL_RGBA16UI = 0x8D76;
    public static final int GL_RGB16UI = 0x8D77;
    public static final int GL_RGBA8UI = 0x8D7C;
    public static final int GL_RGB8UI = 0x8D7D;
    public static final int GL_RGBA32I = 0x8D82;
    public static final int GL_RGB32I = 0x8D83;
    public static final int GL_RGBA16I = 0x8D88;
    public static final int GL_RGB16I = 0x8D89;
    public static final int GL_RGBA8I = 0x8D8E;
    public static final int GL_RGB8I = 0x8D8F;
    public static final int GL_RED_INTEGER = 0x8D94;
    public static final int GL_GREEN_INTEGER = 0x8D95;
    public static final int GL_BLUE_INTEGER = 0x8D96;
    public static final int GL_RGB_INTEGER = 0x8D98;
    public static final int GL_RGBA_INTEGER = 0x8D99;
    public static final int GL_BGR_INTEGER = 0x8D9A;
    public static final int GL_BGRA_INTEGER = 0x8D9B;
    public static final int GL_SAMPLER_1D_ARRAY = 0x8DC0;
    public static final int GL_SAMPLER_2D_ARRAY = 0x8DC1;
    public static final int GL_SAMPLER_1D_ARRAY_SHADOW = 0x8DC3;
    public static final int GL_SAMPLER_2D_ARRAY_SHADOW = 0x8DC4;
    public static final int GL_SAMPLER_CUBE_SHADOW = 0x8DC5;
    public static final int GL_UNSIGNED_INT_VEC2 = 0x8DC6;
    public static final int GL_UNSIGNED_INT_VEC3 = 0x8DC7;
    public static final int GL_UNSIGNED_INT_VEC4 = 0x8DC8;
    public static final int GL_INT_SAMPLER_1D = 0x8DC9;
    public static final int GL_INT_SAMPLER_2D = 0x8DCA;
    public static final int GL_INT_SAMPLER_3D = 0x8DCB;
    public static final int GL_INT_SAMPLER_CUBE = 0x8DCC;
    public static final int GL_INT_SAMPLER_1D_ARRAY = 0x8DCE;
    public static final int GL_INT_SAMPLER_2D_ARRAY = 0x8DCF;
    public static final int GL_UNSIGNED_INT_SAMPLER_1D = 0x8DD1;
    public static final int GL_UNSIGNED_INT_SAMPLER_2D = 0x8DD2;
    public static final int GL_UNSIGNED_INT_SAMPLER_3D = 0x8DD3;
    public static final int GL_UNSIGNED_INT_SAMPLER_CUBE = 0x8DD4;
    public static final int GL_UNSIGNED_INT_SAMPLER_1D_ARRAY = 0x8DD6;
    public static final int GL_UNSIGNED_INT_SAMPLER_2D_ARRAY = 0x8DD7;
    public static final int GL_QUERY_WAIT = 0x8E13;
    public static final int GL_QUERY_NO_WAIT = 0x8E14;
    public static final int GL_QUERY_BY_REGION_WAIT = 0x8E15;
    public static final int GL_QUERY_BY_REGION_NO_WAIT = 0x8E16;
    public static final int GL_BUFFER_ACCESS_FLAGS = 0x911F;
    public static final int GL_BUFFER_MAP_LENGTH = 0x9120;
    public static final int GL_BUFFER_MAP_OFFSET = 0x9121;
    public static final int GL_DEPTH_COMPONENT32F = 0x8CAC;
    public static final int GL_DEPTH32F_STENCIL8 = 0x8CAD;
    public static final int GL_FLOAT_32_UNSIGNED_INT_24_8_REV = 0x8DAD;
    public static final int GL_INVALID_FRAMEBUFFER_OPERATION = 0x0506;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_COLOR_ENCODING = 0x8210;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_COMPONENT_TYPE = 0x8211;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_RED_SIZE = 0x8212;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_GREEN_SIZE = 0x8213;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_BLUE_SIZE = 0x8214;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_ALPHA_SIZE = 0x8215;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_DEPTH_SIZE = 0x8216;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_STENCIL_SIZE = 0x8217;
    public static final int GL_FRAMEBUFFER_DEFAULT = 0x8218;
    public static final int GL_FRAMEBUFFER_UNDEFINED = 0x8219;
    public static final int GL_DEPTH_STENCIL_ATTACHMENT = 0x821A;
    public static final int GL_MAX_RENDERBUFFER_SIZE = 0x84E8;
    public static final int GL_DEPTH_STENCIL = 0x84F9;
    public static final int GL_UNSIGNED_INT_24_8 = 0x84FA;
    public static final int GL_DEPTH24_STENCIL8 = 0x88F0;
    public static final int GL_TEXTURE_STENCIL_SIZE = 0x88F1;
    public static final int GL_TEXTURE_RED_TYPE = 0x8C10;
    public static final int GL_TEXTURE_GREEN_TYPE = 0x8C11;
    public static final int GL_TEXTURE_BLUE_TYPE = 0x8C12;
    public static final int GL_TEXTURE_ALPHA_TYPE = 0x8C13;
    public static final int GL_TEXTURE_DEPTH_TYPE = 0x8C16;
    public static final int GL_UNSIGNED_NORMALIZED = 0x8C17;
    public static final int GL_FRAMEBUFFER_BINDING = 0x8CA6;
    public static final int GL_DRAW_FRAMEBUFFER_BINDING = 0x8CA6;
    public static final int GL_RENDERBUFFER_BINDING = 0x8CA7;
    public static final int GL_READ_FRAMEBUFFER = 0x8CA8;
    public static final int GL_DRAW_FRAMEBUFFER = 0x8CA9;
    public static final int GL_READ_FRAMEBUFFER_BINDING = 0x8CAA;
    public static final int GL_RENDERBUFFER_SAMPLES = 0x8CAB;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_OBJECT_TYPE = 0x8CD0;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_OBJECT_NAME = 0x8CD1;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_TEXTURE_LEVEL = 0x8CD2;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_TEXTURE_CUBE_MAP_FACE = 0x8CD3;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_TEXTURE_LAYER = 0x8CD4;
    public static final int GL_FRAMEBUFFER_COMPLETE = 0x8CD5;
    public static final int GL_FRAMEBUFFER_INCOMPLETE_ATTACHMENT = 0x8CD6;
    public static final int GL_FRAMEBUFFER_INCOMPLETE_MISSING_ATTACHMENT = 0x8CD7;
    public static final int GL_FRAMEBUFFER_INCOMPLETE_DRAW_BUFFER = 0x8CDB;
    public static final int GL_FRAMEBUFFER_INCOMPLETE_READ_BUFFER = 0x8CDC;
    public static final int GL_FRAMEBUFFER_UNSUPPORTED = 0x8CDD;
    public static final int GL_MAX_COLOR_ATTACHMENTS = 0x8CDF;
    public static final int GL_COLOR_ATTACHMENT0 = 0x8CE0;
    public static final int GL_COLOR_ATTACHMENT1 = 0x8CE1;
    public static final int GL_COLOR_ATTACHMENT2 = 0x8CE2;
    public static final int GL_COLOR_ATTACHMENT3 = 0x8CE3;
    public static final int GL_COLOR_ATTACHMENT4 = 0x8CE4;
    public static final int GL_COLOR_ATTACHMENT5 = 0x8CE5;
    public static final int GL_COLOR_ATTACHMENT6 = 0x8CE6;
    public static final int GL_COLOR_ATTACHMENT7 = 0x8CE7;
    public static final int GL_COLOR_ATTACHMENT8 = 0x8CE8;
    public static final int GL_COLOR_ATTACHMENT9 = 0x8CE9;
    public static final int GL_COLOR_ATTACHMENT10 = 0x8CEA;
    public static final int GL_COLOR_ATTACHMENT11 = 0x8CEB;
    public static final int GL_COLOR_ATTACHMENT12 = 0x8CEC;
    public static final int GL_COLOR_ATTACHMENT13 = 0x8CED;
    public static final int GL_COLOR_ATTACHMENT14 = 0x8CEE;
    public static final int GL_COLOR_ATTACHMENT15 = 0x8CEF;
    public static final int GL_COLOR_ATTACHMENT16 = 0x8CF0;
    public static final int GL_COLOR_ATTACHMENT17 = 0x8CF1;
    public static final int GL_COLOR_ATTACHMENT18 = 0x8CF2;
    public static final int GL_COLOR_ATTACHMENT19 = 0x8CF3;
    public static final int GL_COLOR_ATTACHMENT20 = 0x8CF4;
    public static final int GL_COLOR_ATTACHMENT21 = 0x8CF5;
    public static final int GL_COLOR_ATTACHMENT22 = 0x8CF6;
    public static final int GL_COLOR_ATTACHMENT23 = 0x8CF7;
    public static final int GL_COLOR_ATTACHMENT24 = 0x8CF8;
    public static final int GL_COLOR_ATTACHMENT25 = 0x8CF9;
    public static final int GL_COLOR_ATTACHMENT26 = 0x8CFA;
    public static final int GL_COLOR_ATTACHMENT27 = 0x8CFB;
    public static final int GL_COLOR_ATTACHMENT28 = 0x8CFC;
    public static final int GL_COLOR_ATTACHMENT29 = 0x8CFD;
    public static final int GL_COLOR_ATTACHMENT30 = 0x8CFE;
    public static final int GL_COLOR_ATTACHMENT31 = 0x8CFF;
    public static final int GL_DEPTH_ATTACHMENT = 0x8D00;
    public static final int GL_STENCIL_ATTACHMENT = 0x8D20;
    public static final int GL_FRAMEBUFFER = 0x8D40;
    public static final int GL_RENDERBUFFER = 0x8D41;
    public static final int GL_RENDERBUFFER_WIDTH = 0x8D42;
    public static final int GL_RENDERBUFFER_HEIGHT = 0x8D43;
    public static final int GL_RENDERBUFFER_INTERNAL_FORMAT = 0x8D44;
    public static final int GL_STENCIL_INDEX1 = 0x8D46;
    public static final int GL_STENCIL_INDEX4 = 0x8D47;
    public static final int GL_STENCIL_INDEX8 = 0x8D48;
    public static final int GL_STENCIL_INDEX16 = 0x8D49;
    public static final int GL_RENDERBUFFER_RED_SIZE = 0x8D50;
    public static final int GL_RENDERBUFFER_GREEN_SIZE = 0x8D51;
    public static final int GL_RENDERBUFFER_BLUE_SIZE = 0x8D52;
    public static final int GL_RENDERBUFFER_ALPHA_SIZE = 0x8D53;
    public static final int GL_RENDERBUFFER_DEPTH_SIZE = 0x8D54;
    public static final int GL_RENDERBUFFER_STENCIL_SIZE = 0x8D55;
    public static final int GL_FRAMEBUFFER_INCOMPLETE_MULTISAMPLE = 0x8D56;
    public static final int GL_MAX_SAMPLES = 0x8D57;
    public static final int GL_FRAMEBUFFER_SRGB = 0x8DB9;
    public static final int GL_HALF_FLOAT = 0x140B;
    public static final int GL_MAP_READ_BIT = 0x0001;
    public static final int GL_MAP_WRITE_BIT = 0x0002;
    public static final int GL_MAP_INVALIDATE_RANGE_BIT = 0x0004;
    public static final int GL_MAP_INVALIDATE_BUFFER_BIT = 0x0008;
    public static final int GL_MAP_FLUSH_EXPLICIT_BIT = 0x0010;
    public static final int GL_MAP_UNSYNCHRONIZED_BIT = 0x0020;
    public static final int GL_COMPRESSED_RED_RGTC1 = 0x8DBB;
    public static final int GL_COMPRESSED_SIGNED_RED_RGTC1 = 0x8DBC;
    public static final int GL_COMPRESSED_RG_RGTC2 = 0x8DBD;
    public static final int GL_COMPRESSED_SIGNED_RG_RGTC2 = 0x8DBE;
    public static final int GL_RG = 0x8227;
    public static final int GL_RG_INTEGER = 0x8228;
    public static final int GL_R8 = 0x8229;
    public static final int GL_R16 = 0x822A;
    public static final int GL_RG8 = 0x822B;
    public static final int GL_RG16 = 0x822C;
    public static final int GL_R16F = 0x822D;
    public static final int GL_R32F = 0x822E;
    public static final int GL_RG16F = 0x822F;
    public static final int GL_RG32F = 0x8230;
    public static final int GL_R8I = 0x8231;
    public static final int GL_R8UI = 0x8232;
    public static final int GL_R16I = 0x8233;
    public static final int GL_R16UI = 0x8234;
    public static final int GL_R32I = 0x8235;
    public static final int GL_R32UI = 0x8236;
    public static final int GL_RG8I = 0x8237;
    public static final int GL_RG8UI = 0x8238;
    public static final int GL_RG16I = 0x8239;
    public static final int GL_RG16UI = 0x823A;
    public static final int GL_RG32I = 0x823B;
    public static final int GL_RG32UI = 0x823C;
    public static final int GL_VERTEX_ARRAY_BINDING = 0x85B5;

    @FFMDefinition("void glColorMaski(GLuint index, GLboolean r, GLboolean g, GLboolean b, GLboolean a)")
    void ColorMaski(int index, boolean r, boolean g, boolean b, boolean a);

    @FFMDefinition("void glGetBooleani_v(GLenum target, GLuint index, GLboolean* data)")
    void GetBooleani_v(int target, int index, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetIntegeri_v(GLenum target, GLuint index, GLint* data)")
    void GetIntegeri_v(int target, int index, @FFMNullable MemorySegment data);

    @FFMDefinition("void glEnablei(GLenum target, GLuint index)")
    void Enablei(int target, int index);

    @FFMDefinition("void glDisablei(GLenum target, GLuint index)")
    void Disablei(int target, int index);

    @FFMDefinition("GLboolean glIsEnabledi(GLenum target, GLuint index)")
    boolean IsEnabledi(int target, int index);

    @FFMDefinition("void glBeginTransformFeedback(GLenum primitiveMode)")
    void BeginTransformFeedback(int primitiveMode);

    @FFMDefinition("void glEndTransformFeedback()")
    void EndTransformFeedback();

    @FFMDefinition("void glBindBufferRange(GLenum target, GLuint index, GLuint buffer, GLintptr offset, GLsizeiptr size)")
    void BindBufferRange(int target, int index, int buffer, long offset, long size);

    @FFMDefinition("void glBindBufferBase(GLenum target, GLuint index, GLuint buffer)")
    void BindBufferBase(int target, int index, int buffer);

    @FFMDefinition("void glTransformFeedbackVaryings(GLuint program, GLsizei count, const GLchar* const * varyings, GLenum bufferMode)")
    void TransformFeedbackVaryings(int program, int count, @FFMNullable MemorySegment varyings, int bufferMode);

    @FFMDefinition("void glGetTransformFeedbackVarying(GLuint program, GLuint index, GLsizei bufSize, GLsizei* length, GLsizei* size, GLenum* type, GLchar* name)")
    void GetTransformFeedbackVarying(int program, int index, int bufSize, @FFMNullable MemorySegment length, @FFMNullable MemorySegment size, @FFMNullable MemorySegment type, @FFMNullable MemorySegment name);

    @FFMDefinition("void glClampColor(GLenum target, GLenum clamp)")
    void ClampColor(int target, int clamp);

    @FFMDefinition("void glBeginConditionalRender(GLuint id, GLenum mode)")
    void BeginConditionalRender(int id, int mode);

    @FFMDefinition("void glEndConditionalRender()")
    void EndConditionalRender();

    @FFMDefinition("void glVertexAttribIPointer(GLuint index, GLint size, GLenum type, GLsizei stride, const void* pointer)")
    void VertexAttribIPointer(int index, int size, int type, int stride, @FFMNullable MemorySegment pointer);

    @FFMDefinition("void glGetVertexAttribIiv(GLuint index, GLenum pname, GLint* params)")
    void GetVertexAttribIiv(int index, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetVertexAttribIuiv(GLuint index, GLenum pname, GLuint* params)")
    void GetVertexAttribIuiv(int index, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glVertexAttribI1i(GLuint index, GLint x)")
    void VertexAttribI1i(int index, int x);

    @FFMDefinition("void glVertexAttribI2i(GLuint index, GLint x, GLint y)")
    void VertexAttribI2i(int index, int x, int y);

    @FFMDefinition("void glVertexAttribI3i(GLuint index, GLint x, GLint y, GLint z)")
    void VertexAttribI3i(int index, int x, int y, int z);

    @FFMDefinition("void glVertexAttribI4i(GLuint index, GLint x, GLint y, GLint z, GLint w)")
    void VertexAttribI4i(int index, int x, int y, int z, int w);

    @FFMDefinition("void glVertexAttribI1ui(GLuint index, GLuint x)")
    void VertexAttribI1ui(int index, int x);

    @FFMDefinition("void glVertexAttribI2ui(GLuint index, GLuint x, GLuint y)")
    void VertexAttribI2ui(int index, int x, int y);

    @FFMDefinition("void glVertexAttribI3ui(GLuint index, GLuint x, GLuint y, GLuint z)")
    void VertexAttribI3ui(int index, int x, int y, int z);

    @FFMDefinition("void glVertexAttribI4ui(GLuint index, GLuint x, GLuint y, GLuint z, GLuint w)")
    void VertexAttribI4ui(int index, int x, int y, int z, int w);

    @FFMDefinition("void glVertexAttribI1iv(GLuint index, const GLint* v)")
    void VertexAttribI1iv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribI2iv(GLuint index, const GLint* v)")
    void VertexAttribI2iv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribI3iv(GLuint index, const GLint* v)")
    void VertexAttribI3iv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribI4iv(GLuint index, const GLint* v)")
    void VertexAttribI4iv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribI1uiv(GLuint index, const GLuint* v)")
    void VertexAttribI1uiv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribI2uiv(GLuint index, const GLuint* v)")
    void VertexAttribI2uiv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribI3uiv(GLuint index, const GLuint* v)")
    void VertexAttribI3uiv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribI4uiv(GLuint index, const GLuint* v)")
    void VertexAttribI4uiv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribI4bv(GLuint index, const GLbyte* v)")
    void VertexAttribI4bv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribI4sv(GLuint index, const GLshort* v)")
    void VertexAttribI4sv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribI4ubv(GLuint index, const GLubyte* v)")
    void VertexAttribI4ubv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribI4usv(GLuint index, const GLushort* v)")
    void VertexAttribI4usv(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glGetUniformuiv(GLuint program, GLint location, GLuint* params)")
    void GetUniformuiv(int program, int location, @FFMNullable MemorySegment params);

    @FFMDefinition("void glBindFragDataLocation(GLuint program, GLuint color, const GLchar* name)")
    void BindFragDataLocation(int program, int color, @FFMNullable MemorySegment name);

    @FFMDefinition("GLint glGetFragDataLocation(GLuint program, const GLchar* name)")
    int GetFragDataLocation(int program, @FFMNullable MemorySegment name);

    @FFMDefinition("void glUniform1ui(GLint location, GLuint v0)")
    void Uniform1ui(int location, int v0);

    @FFMDefinition("void glUniform2ui(GLint location, GLuint v0, GLuint v1)")
    void Uniform2ui(int location, int v0, int v1);

    @FFMDefinition("void glUniform3ui(GLint location, GLuint v0, GLuint v1, GLuint v2)")
    void Uniform3ui(int location, int v0, int v1, int v2);

    @FFMDefinition("void glUniform4ui(GLint location, GLuint v0, GLuint v1, GLuint v2, GLuint v3)")
    void Uniform4ui(int location, int v0, int v1, int v2, int v3);

    @FFMDefinition("void glUniform1uiv(GLint location, GLsizei count, const GLuint* value)")
    void Uniform1uiv(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform2uiv(GLint location, GLsizei count, const GLuint* value)")
    void Uniform2uiv(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform3uiv(GLint location, GLsizei count, const GLuint* value)")
    void Uniform3uiv(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform4uiv(GLint location, GLsizei count, const GLuint* value)")
    void Uniform4uiv(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glTexParameterIiv(GLenum target, GLenum pname, const GLint* params)")
    void TexParameterIiv(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glTexParameterIuiv(GLenum target, GLenum pname, const GLuint* params)")
    void TexParameterIuiv(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetTexParameterIiv(GLenum target, GLenum pname, GLint* params)")
    void GetTexParameterIiv(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetTexParameterIuiv(GLenum target, GLenum pname, GLuint* params)")
    void GetTexParameterIuiv(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glClearBufferiv(GLenum buffer, GLint drawbuffer, const GLint* value)")
    void ClearBufferiv(int buffer, int drawbuffer, @FFMNullable MemorySegment value);

    @FFMDefinition("void glClearBufferuiv(GLenum buffer, GLint drawbuffer, const GLuint* value)")
    void ClearBufferuiv(int buffer, int drawbuffer, @FFMNullable MemorySegment value);

    @FFMDefinition("void glClearBufferfv(GLenum buffer, GLint drawbuffer, const GLfloat* value)")
    void ClearBufferfv(int buffer, int drawbuffer, @FFMNullable MemorySegment value);

    @FFMDefinition("void glClearBufferfi(GLenum buffer, GLint drawbuffer, GLfloat depth, GLint stencil)")
    void ClearBufferfi(int buffer, int drawbuffer, float depth, int stencil);

    @FFMDefinition("const GLubyte* glGetStringi(GLenum name, GLuint index)")
    MemorySegment GetStringi(int name, int index);

    @FFMDefinition("GLboolean glIsRenderbuffer(GLuint renderbuffer)")
    boolean IsRenderbuffer(int renderbuffer);

    @FFMDefinition("void glBindRenderbuffer(GLenum target, GLuint renderbuffer)")
    void BindRenderbuffer(int target, int renderbuffer);

    @FFMDefinition("void glDeleteRenderbuffers(GLsizei n, const GLuint* renderbuffers)")
    void DeleteRenderbuffers(int n, @FFMNullable MemorySegment renderbuffers);

    @FFMDefinition("void glGenRenderbuffers(GLsizei n, GLuint* renderbuffers)")
    void GenRenderbuffers(int n, @FFMNullable MemorySegment renderbuffers);

    @FFMDefinition("void glRenderbufferStorage(GLenum target, GLenum internalformat, GLsizei width, GLsizei height)")
    void RenderbufferStorage(int target, int internalformat, int width, int height);

    @FFMDefinition("void glGetRenderbufferParameteriv(GLenum target, GLenum pname, GLint* params)")
    void GetRenderbufferParameteriv(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("GLboolean glIsFramebuffer(GLuint framebuffer)")
    boolean IsFramebuffer(int framebuffer);

    @FFMDefinition("void glBindFramebuffer(GLenum target, GLuint framebuffer)")
    void BindFramebuffer(int target, int framebuffer);

    @FFMDefinition("void glDeleteFramebuffers(GLsizei n, const GLuint* framebuffers)")
    void DeleteFramebuffers(int n, @FFMNullable MemorySegment framebuffers);

    @FFMDefinition("void glGenFramebuffers(GLsizei n, GLuint* framebuffers)")
    void GenFramebuffers(int n, @FFMNullable MemorySegment framebuffers);

    @FFMDefinition("GLenum glCheckFramebufferStatus(GLenum target)")
    int CheckFramebufferStatus(int target);

    @FFMDefinition("void glFramebufferTexture1D(GLenum target, GLenum attachment, GLenum textarget, GLuint texture, GLint level)")
    void FramebufferTexture1D(int target, int attachment, int textarget, int texture, int level);

    @FFMDefinition("void glFramebufferTexture2D(GLenum target, GLenum attachment, GLenum textarget, GLuint texture, GLint level)")
    void FramebufferTexture2D(int target, int attachment, int textarget, int texture, int level);

    @FFMDefinition("void glFramebufferTexture3D(GLenum target, GLenum attachment, GLenum textarget, GLuint texture, GLint level, GLint zoffset)")
    void FramebufferTexture3D(int target, int attachment, int textarget, int texture, int level, int zoffset);

    @FFMDefinition("void glFramebufferRenderbuffer(GLenum target, GLenum attachment, GLenum renderbuffertarget, GLuint renderbuffer)")
    void FramebufferRenderbuffer(int target, int attachment, int renderbuffertarget, int renderbuffer);

    @FFMDefinition("void glGetFramebufferAttachmentParameteriv(GLenum target, GLenum attachment, GLenum pname, GLint* params)")
    void GetFramebufferAttachmentParameteriv(int target, int attachment, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGenerateMipmap(GLenum target)")
    void GenerateMipmap(int target);

    @FFMDefinition("void glBlitFramebuffer(GLint srcX0, GLint srcY0, GLint srcX1, GLint srcY1, GLint dstX0, GLint dstY0, GLint dstX1, GLint dstY1, GLbitfield mask, GLenum filter)")
    void BlitFramebuffer(int srcX0, int srcY0, int srcX1, int srcY1, int dstX0, int dstY0, int dstX1, int dstY1, int mask, int filter);

    @FFMDefinition("void glRenderbufferStorageMultisample(GLenum target, GLsizei samples, GLenum internalformat, GLsizei width, GLsizei height)")
    void RenderbufferStorageMultisample(int target, int samples, int internalformat, int width, int height);

    @FFMDefinition("void glFramebufferTextureLayer(GLenum target, GLenum attachment, GLuint texture, GLint level, GLint layer)")
    void FramebufferTextureLayer(int target, int attachment, int texture, int level, int layer);

    @FFMDefinition("void* glMapBufferRange(GLenum target, GLintptr offset, GLsizeiptr length, GLbitfield access)")
    MemorySegment MapBufferRange(int target, long offset, long length, int access);

    @FFMDefinition("void glFlushMappedBufferRange(GLenum target, GLintptr offset, GLsizeiptr length)")
    void FlushMappedBufferRange(int target, long offset, long length);

    @FFMDefinition("void glBindVertexArray(GLuint array)")
    void BindVertexArray(int array);

    @FFMDefinition("void glDeleteVertexArrays(GLsizei n, const GLuint* arrays)")
    void DeleteVertexArrays(int n, @FFMNullable MemorySegment arrays);

    @FFMDefinition("void glGenVertexArrays(GLsizei n, GLuint* arrays)")
    void GenVertexArrays(int n, @FFMNullable MemorySegment arrays);

    @FFMDefinition("GLboolean glIsVertexArray(GLuint array)")
    boolean IsVertexArray(int array);

}
