// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import static overrungl.internal.RuntimeHelper.*;
/// Constants and functions of OpenGL 4.6.
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GL46 extends GL45 {
    public static final int GL_SHADER_BINARY_FORMAT_SPIR_V = 0x9551;
    public static final int GL_SPIR_V_BINARY = 0x9552;
    public static final int GL_PARAMETER_BUFFER = 0x80EE;
    public static final int GL_PARAMETER_BUFFER_BINDING = 0x80EF;
    public static final int GL_CONTEXT_FLAG_NO_ERROR_BIT = 0x00000008;
    public static final int GL_VERTICES_SUBMITTED = 0x82EE;
    public static final int GL_PRIMITIVES_SUBMITTED = 0x82EF;
    public static final int GL_VERTEX_SHADER_INVOCATIONS = 0x82F0;
    public static final int GL_TESS_CONTROL_SHADER_PATCHES = 0x82F1;
    public static final int GL_TESS_EVALUATION_SHADER_INVOCATIONS = 0x82F2;
    public static final int GL_GEOMETRY_SHADER_PRIMITIVES_EMITTED = 0x82F3;
    public static final int GL_FRAGMENT_SHADER_INVOCATIONS = 0x82F4;
    public static final int GL_COMPUTE_SHADER_INVOCATIONS = 0x82F5;
    public static final int GL_CLIPPING_INPUT_PRIMITIVES = 0x82F6;
    public static final int GL_CLIPPING_OUTPUT_PRIMITIVES = 0x82F7;
    public static final int GL_POLYGON_OFFSET_CLAMP = 0x8E1B;
    public static final int GL_SPIR_V_EXTENSIONS = 0x9553;
    public static final int GL_NUM_SPIR_V_EXTENSIONS = 0x9554;
    public static final int GL_TEXTURE_MAX_ANISOTROPY = 0x84FE;
    public static final int GL_MAX_TEXTURE_MAX_ANISOTROPY = 0x84FF;
    public static final int GL_TRANSFORM_FEEDBACK_OVERFLOW = 0x82EC;
    public static final int GL_TRANSFORM_FEEDBACK_STREAM_OVERFLOW = 0x82ED;

    @FFMDefinition("void glSpecializeShader(GLuint shader, const GLchar* pEntryPoint, GLuint numSpecializationConstants, const GLuint* pConstantIndex, const GLuint* pConstantValue)")
    void SpecializeShader(int shader, @FFMNullable MemorySegment pEntryPoint, int numSpecializationConstants, @FFMNullable MemorySegment pConstantIndex, @FFMNullable MemorySegment pConstantValue);

    @FFMDefinition("void glMultiDrawArraysIndirectCount(GLenum mode, const void* indirect, GLintptr drawcount, GLsizei maxdrawcount, GLsizei stride)")
    void MultiDrawArraysIndirectCount(int mode, @FFMNullable MemorySegment indirect, long drawcount, int maxdrawcount, int stride);

    @FFMDefinition("void glMultiDrawElementsIndirectCount(GLenum mode, GLenum type, const void* indirect, GLintptr drawcount, GLsizei maxdrawcount, GLsizei stride)")
    void MultiDrawElementsIndirectCount(int mode, int type, @FFMNullable MemorySegment indirect, long drawcount, int maxdrawcount, int stride);

    @FFMDefinition("void glPolygonOffsetClamp(GLfloat factor, GLfloat units, GLfloat clamp)")
    void PolygonOffsetClamp(float factor, float units, float clamp);

}
