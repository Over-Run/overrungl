// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_transform_feedback2`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBTransformFeedback2 {
    public static final int GL_TRANSFORM_FEEDBACK = 0x8E22;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_PAUSED = 0x8E23;
    public static final int GL_TRANSFORM_FEEDBACK_BUFFER_ACTIVE = 0x8E24;
    public static final int GL_TRANSFORM_FEEDBACK_BINDING = 0x8E25;

    @FFMDefinition("void glBindTransformFeedback(GLenum target, GLuint id)")
    void BindTransformFeedback(int target, int id);

    @FFMDefinition("void glDeleteTransformFeedbacks(GLsizei n, const GLuint* ids)")
    void DeleteTransformFeedbacks(int n, @FFMNullable MemorySegment ids);

    @FFMDefinition("void glGenTransformFeedbacks(GLsizei n, GLuint* ids)")
    void GenTransformFeedbacks(int n, @FFMNullable MemorySegment ids);

    @FFMDefinition("GLboolean glIsTransformFeedback(GLuint id)")
    boolean IsTransformFeedback(int id);

    @FFMDefinition("void glPauseTransformFeedback()")
    void PauseTransformFeedback();

    @FFMDefinition("void glResumeTransformFeedback()")
    void ResumeTransformFeedback();

    @FFMDefinition("void glDrawTransformFeedback(GLenum mode, GLuint id)")
    void DrawTransformFeedback(int mode, int id);

}
