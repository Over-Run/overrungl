// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_transform_feedback_instanced`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBTransformFeedbackInstanced {

    @FFMDefinition("void glDrawTransformFeedbackInstanced(GLenum mode, GLuint id, GLsizei instancecount)")
    void DrawTransformFeedbackInstanced(int mode, int id, int instancecount);

    @FFMDefinition("void glDrawTransformFeedbackStreamInstanced(GLenum mode, GLuint id, GLuint stream, GLsizei instancecount)")
    void DrawTransformFeedbackStreamInstanced(int mode, int id, int stream, int instancecount);

}
