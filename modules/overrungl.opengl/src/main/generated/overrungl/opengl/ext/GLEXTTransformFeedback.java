// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_transform_feedback`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTTransformFeedback {
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_EXT = 0x8C8E;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_START_EXT = 0x8C84;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_SIZE_EXT = 0x8C85;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_BINDING_EXT = 0x8C8F;
    public static final int GL_INTERLEAVED_ATTRIBS_EXT = 0x8C8C;
    public static final int GL_SEPARATE_ATTRIBS_EXT = 0x8C8D;
    public static final int GL_PRIMITIVES_GENERATED_EXT = 0x8C87;
    public static final int GL_TRANSFORM_FEEDBACK_PRIMITIVES_WRITTEN_EXT = 0x8C88;
    public static final int GL_RASTERIZER_DISCARD_EXT = 0x8C89;
    public static final int GL_MAX_TRANSFORM_FEEDBACK_INTERLEAVED_COMPONENTS_EXT = 0x8C8A;
    public static final int GL_MAX_TRANSFORM_FEEDBACK_SEPARATE_ATTRIBS_EXT = 0x8C8B;
    public static final int GL_MAX_TRANSFORM_FEEDBACK_SEPARATE_COMPONENTS_EXT = 0x8C80;
    public static final int GL_TRANSFORM_FEEDBACK_VARYINGS_EXT = 0x8C83;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_MODE_EXT = 0x8C7F;
    public static final int GL_TRANSFORM_FEEDBACK_VARYING_MAX_LENGTH_EXT = 0x8C76;

    @FFMDefinition("void glBeginTransformFeedbackEXT(GLenum primitiveMode)")
    void BeginTransformFeedbackEXT(int primitiveMode);

    @FFMDefinition("void glEndTransformFeedbackEXT()")
    void EndTransformFeedbackEXT();

    @FFMDefinition("void glBindBufferRangeEXT(GLenum target, GLuint index, GLuint buffer, GLintptr offset, GLsizeiptr size)")
    void BindBufferRangeEXT(int target, int index, int buffer, long offset, long size);

    @FFMDefinition("void glBindBufferOffsetEXT(GLenum target, GLuint index, GLuint buffer, GLintptr offset)")
    void BindBufferOffsetEXT(int target, int index, int buffer, long offset);

    @FFMDefinition("void glBindBufferBaseEXT(GLenum target, GLuint index, GLuint buffer)")
    void BindBufferBaseEXT(int target, int index, int buffer);

    @FFMDefinition("void glTransformFeedbackVaryingsEXT(GLuint program, GLsizei count, const GLchar* const * varyings, GLenum bufferMode)")
    void TransformFeedbackVaryingsEXT(int program, int count, @FFMNullable MemorySegment varyings, int bufferMode);

    @FFMDefinition("void glGetTransformFeedbackVaryingEXT(GLuint program, GLuint index, GLsizei bufSize, GLsizei* length, GLsizei* size, GLenum* type, GLchar* name)")
    void GetTransformFeedbackVaryingEXT(int program, int index, int bufSize, @FFMNullable MemorySegment length, @FFMNullable MemorySegment size, @FFMNullable MemorySegment type, @FFMNullable MemorySegment name);

}
