// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_transform_feedback3`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBTransformFeedback3 {
    public static final int GL_MAX_TRANSFORM_FEEDBACK_BUFFERS = 0x8E70;
    public static final int GL_MAX_VERTEX_STREAMS = 0x8E71;

    @FFMDefinition("void glDrawTransformFeedbackStream(GLenum mode, GLuint id, GLuint stream)")
    void DrawTransformFeedbackStream(int mode, int id, int stream);

    @FFMDefinition("void glBeginQueryIndexed(GLenum target, GLuint index, GLuint id)")
    void BeginQueryIndexed(int target, int index, int id);

    @FFMDefinition("void glEndQueryIndexed(GLenum target, GLuint index)")
    void EndQueryIndexed(int target, int index);

    @FFMDefinition("void glGetQueryIndexediv(GLenum target, GLuint index, GLenum pname, GLint* params)")
    void GetQueryIndexediv(int target, int index, int pname, @FFMNullable MemorySegment params);

}
