// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_debug_label`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTDebugLabel {
    public static final int GL_PROGRAM_PIPELINE_OBJECT_EXT = 0x8A4F;
    public static final int GL_PROGRAM_OBJECT_EXT = 0x8B40;
    public static final int GL_SHADER_OBJECT_EXT = 0x8B48;
    public static final int GL_BUFFER_OBJECT_EXT = 0x9151;
    public static final int GL_QUERY_OBJECT_EXT = 0x9153;
    public static final int GL_VERTEX_ARRAY_OBJECT_EXT = 0x9154;
    public static final int GL_SAMPLER = 0x82E6;
    public static final int GL_TRANSFORM_FEEDBACK = 0x8E22;

    @FFMDefinition("void glLabelObjectEXT(GLenum type, GLuint object, GLsizei length, const GLchar* label)")
    void LabelObjectEXT(int type, int object, int length, @FFMNullable MemorySegment label);

    @FFMDefinition("void glGetObjectLabelEXT(GLenum type, GLuint object, GLsizei bufSize, GLsizei* length, GLchar* label)")
    void GetObjectLabelEXT(int type, int object, int bufSize, @FFMNullable MemorySegment length, @FFMNullable MemorySegment label);

}
