// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.khr;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_KHR_debug`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLKHRDebug {
    public static final int GL_DEBUG_OUTPUT_SYNCHRONOUS = 0x8242;
    public static final int GL_DEBUG_NEXT_LOGGED_MESSAGE_LENGTH = 0x8243;
    public static final int GL_DEBUG_CALLBACK_FUNCTION = 0x8244;
    public static final int GL_DEBUG_CALLBACK_USER_PARAM = 0x8245;
    public static final int GL_DEBUG_SOURCE_API = 0x8246;
    public static final int GL_DEBUG_SOURCE_WINDOW_SYSTEM = 0x8247;
    public static final int GL_DEBUG_SOURCE_SHADER_COMPILER = 0x8248;
    public static final int GL_DEBUG_SOURCE_THIRD_PARTY = 0x8249;
    public static final int GL_DEBUG_SOURCE_APPLICATION = 0x824A;
    public static final int GL_DEBUG_SOURCE_OTHER = 0x824B;
    public static final int GL_DEBUG_TYPE_ERROR = 0x824C;
    public static final int GL_DEBUG_TYPE_DEPRECATED_BEHAVIOR = 0x824D;
    public static final int GL_DEBUG_TYPE_UNDEFINED_BEHAVIOR = 0x824E;
    public static final int GL_DEBUG_TYPE_PORTABILITY = 0x824F;
    public static final int GL_DEBUG_TYPE_PERFORMANCE = 0x8250;
    public static final int GL_DEBUG_TYPE_OTHER = 0x8251;
    public static final int GL_DEBUG_TYPE_MARKER = 0x8268;
    public static final int GL_DEBUG_TYPE_PUSH_GROUP = 0x8269;
    public static final int GL_DEBUG_TYPE_POP_GROUP = 0x826A;
    public static final int GL_DEBUG_SEVERITY_NOTIFICATION = 0x826B;
    public static final int GL_MAX_DEBUG_GROUP_STACK_DEPTH = 0x826C;
    public static final int GL_DEBUG_GROUP_STACK_DEPTH = 0x826D;
    public static final int GL_BUFFER = 0x82E0;
    public static final int GL_SHADER = 0x82E1;
    public static final int GL_PROGRAM = 0x82E2;
    public static final int GL_VERTEX_ARRAY = 0x8074;
    public static final int GL_QUERY = 0x82E3;
    public static final int GL_PROGRAM_PIPELINE = 0x82E4;
    public static final int GL_SAMPLER = 0x82E6;
    public static final int GL_MAX_LABEL_LENGTH = 0x82E8;
    public static final int GL_MAX_DEBUG_MESSAGE_LENGTH = 0x9143;
    public static final int GL_MAX_DEBUG_LOGGED_MESSAGES = 0x9144;
    public static final int GL_DEBUG_LOGGED_MESSAGES = 0x9145;
    public static final int GL_DEBUG_SEVERITY_HIGH = 0x9146;
    public static final int GL_DEBUG_SEVERITY_MEDIUM = 0x9147;
    public static final int GL_DEBUG_SEVERITY_LOW = 0x9148;
    public static final int GL_DEBUG_OUTPUT = 0x92E0;
    public static final int GL_CONTEXT_FLAG_DEBUG_BIT = 0x00000002;
    public static final int GL_STACK_OVERFLOW = 0x0503;
    public static final int GL_STACK_UNDERFLOW = 0x0504;
    public static final int GL_DISPLAY_LIST = 0x82E7;

    @FFMDefinition("void glDebugMessageControl(GLenum source, GLenum type, GLenum severity, GLsizei count, const GLuint* ids, GLboolean enabled)")
    void DebugMessageControl(int source, int type, int severity, int count, @FFMNullable MemorySegment ids, boolean enabled);

    @FFMDefinition("void glDebugMessageInsert(GLenum source, GLenum type, GLuint id, GLenum severity, GLsizei length, const GLchar* buf)")
    void DebugMessageInsert(int source, int type, int id, int severity, int length, @FFMNullable MemorySegment buf);

    @FFMDefinition("void glDebugMessageCallback(GLDEBUGPROC callback, const void* userParam)")
    void DebugMessageCallback(@FFMNullable MemorySegment callback, @FFMNullable MemorySegment userParam);

    @FFMDefinition("void glDebugMessageCallback(GLDEBUGPROC callback, const void* userParam)")
    void DebugMessageCallback(@Nullable Arena arena, @Nullable GLDebugProc callback, @FFMNullable MemorySegment userParam);

    @FFMDefinition("GLuint glGetDebugMessageLog(GLuint count, GLsizei bufSize, GLenum* sources, GLenum* types, GLuint* ids, GLenum* severities, GLsizei* lengths, GLchar* messageLog)")
    int GetDebugMessageLog(int count, int bufSize, @FFMNullable MemorySegment sources, @FFMNullable MemorySegment types, @FFMNullable MemorySegment ids, @FFMNullable MemorySegment severities, @FFMNullable MemorySegment lengths, @FFMNullable MemorySegment messageLog);

    @FFMDefinition("void glPushDebugGroup(GLenum source, GLuint id, GLsizei length, const GLchar* message)")
    void PushDebugGroup(int source, int id, int length, @FFMNullable MemorySegment message);

    @FFMDefinition("void glPopDebugGroup()")
    void PopDebugGroup();

    @FFMDefinition("void glObjectLabel(GLenum identifier, GLuint name, GLsizei length, const GLchar* label)")
    void ObjectLabel(int identifier, int name, int length, @FFMNullable MemorySegment label);

    @FFMDefinition("void glGetObjectLabel(GLenum identifier, GLuint name, GLsizei bufSize, GLsizei* length, GLchar* label)")
    void GetObjectLabel(int identifier, int name, int bufSize, @FFMNullable MemorySegment length, @FFMNullable MemorySegment label);

    @FFMDefinition("void glObjectPtrLabel(const void* ptr, GLsizei length, const GLchar* label)")
    void ObjectPtrLabel(@FFMNullable MemorySegment ptr, int length, @FFMNullable MemorySegment label);

    @FFMDefinition("void glGetObjectPtrLabel(const void* ptr, GLsizei bufSize, GLsizei* length, GLchar* label)")
    void GetObjectPtrLabel(@FFMNullable MemorySegment ptr, int bufSize, @FFMNullable MemorySegment length, @FFMNullable MemorySegment label);

    @FFMDefinition("void glGetPointerv(GLenum pname, void** params)")
    void GetPointerv(int pname, @FFMNullable MemorySegment params);

}
