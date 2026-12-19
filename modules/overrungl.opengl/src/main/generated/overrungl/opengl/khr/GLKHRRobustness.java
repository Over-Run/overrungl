// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.khr;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_KHR_robustness`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLKHRRobustness {
    public static final int GL_NO_ERROR = 0;
    public static final int GL_CONTEXT_ROBUST_ACCESS = 0x90F3;
    public static final int GL_LOSE_CONTEXT_ON_RESET = 0x8252;
    public static final int GL_GUILTY_CONTEXT_RESET = 0x8253;
    public static final int GL_INNOCENT_CONTEXT_RESET = 0x8254;
    public static final int GL_UNKNOWN_CONTEXT_RESET = 0x8255;
    public static final int GL_RESET_NOTIFICATION_STRATEGY = 0x8256;
    public static final int GL_NO_RESET_NOTIFICATION = 0x8261;
    public static final int GL_CONTEXT_LOST = 0x0507;

    @FFMDefinition("GLenum glGetGraphicsResetStatus()")
    int GetGraphicsResetStatus();

    @FFMDefinition("void glReadnPixels(GLint x, GLint y, GLsizei width, GLsizei height, GLenum format, GLenum type, GLsizei bufSize, void* data)")
    void ReadnPixels(int x, int y, int width, int height, int format, int type, int bufSize, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetnUniformfv(GLuint program, GLint location, GLsizei bufSize, GLfloat* params)")
    void GetnUniformfv(int program, int location, int bufSize, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetnUniformiv(GLuint program, GLint location, GLsizei bufSize, GLint* params)")
    void GetnUniformiv(int program, int location, int bufSize, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetnUniformuiv(GLuint program, GLint location, GLsizei bufSize, GLuint* params)")
    void GetnUniformuiv(int program, int location, int bufSize, @FFMNullable MemorySegment params);

}
