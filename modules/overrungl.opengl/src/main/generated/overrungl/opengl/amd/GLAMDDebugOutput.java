// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.amd;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_AMD_debug_output`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLAMDDebugOutput {
    public static final int GL_MAX_DEBUG_MESSAGE_LENGTH_AMD = 0x9143;
    public static final int GL_MAX_DEBUG_LOGGED_MESSAGES_AMD = 0x9144;
    public static final int GL_DEBUG_LOGGED_MESSAGES_AMD = 0x9145;
    public static final int GL_DEBUG_SEVERITY_HIGH_AMD = 0x9146;
    public static final int GL_DEBUG_SEVERITY_MEDIUM_AMD = 0x9147;
    public static final int GL_DEBUG_SEVERITY_LOW_AMD = 0x9148;
    public static final int GL_DEBUG_CATEGORY_API_ERROR_AMD = 0x9149;
    public static final int GL_DEBUG_CATEGORY_WINDOW_SYSTEM_AMD = 0x914A;
    public static final int GL_DEBUG_CATEGORY_DEPRECATION_AMD = 0x914B;
    public static final int GL_DEBUG_CATEGORY_UNDEFINED_BEHAVIOR_AMD = 0x914C;
    public static final int GL_DEBUG_CATEGORY_PERFORMANCE_AMD = 0x914D;
    public static final int GL_DEBUG_CATEGORY_SHADER_COMPILER_AMD = 0x914E;
    public static final int GL_DEBUG_CATEGORY_APPLICATION_AMD = 0x914F;
    public static final int GL_DEBUG_CATEGORY_OTHER_AMD = 0x9150;

    @FFMDefinition("void glDebugMessageEnableAMD(GLenum category, GLenum severity, GLsizei count, const GLuint* ids, GLboolean enabled)")
    void DebugMessageEnableAMD(int category, int severity, int count, @FFMNullable MemorySegment ids, boolean enabled);

    @FFMDefinition("void glDebugMessageInsertAMD(GLenum category, GLenum severity, GLuint id, GLsizei length, const GLchar* buf)")
    void DebugMessageInsertAMD(int category, int severity, int id, int length, @FFMNullable MemorySegment buf);

    @FFMDefinition("void glDebugMessageCallbackAMD(GLDEBUGPROCAMD callback, void* userParam)")
    void DebugMessageCallbackAMD(@FFMNullable MemorySegment callback, @FFMNullable MemorySegment userParam);

    @FFMDefinition("void glDebugMessageCallbackAMD(GLDEBUGPROCAMD callback, void* userParam)")
    void DebugMessageCallbackAMD(@Nullable Arena arena, @Nullable GLDebugProcAMD callback, @FFMNullable MemorySegment userParam);

    @FFMDefinition("GLuint glGetDebugMessageLogAMD(GLuint count, GLsizei bufSize, GLenum* categories, GLenum* severities, GLuint* ids, GLsizei* lengths, GLchar* message)")
    int GetDebugMessageLogAMD(int count, int bufSize, @FFMNullable MemorySegment categories, @FFMNullable MemorySegment severities, @FFMNullable MemorySegment ids, @FFMNullable MemorySegment lengths, @FFMNullable MemorySegment message);

}
