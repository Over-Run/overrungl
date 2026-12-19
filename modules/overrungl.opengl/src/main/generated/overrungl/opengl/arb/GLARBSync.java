// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_sync`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBSync {
    public static final int GL_MAX_SERVER_WAIT_TIMEOUT = 0x9111;
    public static final int GL_OBJECT_TYPE = 0x9112;
    public static final int GL_SYNC_CONDITION = 0x9113;
    public static final int GL_SYNC_STATUS = 0x9114;
    public static final int GL_SYNC_FLAGS = 0x9115;
    public static final int GL_SYNC_FENCE = 0x9116;
    public static final int GL_SYNC_GPU_COMMANDS_COMPLETE = 0x9117;
    public static final int GL_UNSIGNALED = 0x9118;
    public static final int GL_SIGNALED = 0x9119;
    public static final int GL_ALREADY_SIGNALED = 0x911A;
    public static final int GL_TIMEOUT_EXPIRED = 0x911B;
    public static final int GL_CONDITION_SATISFIED = 0x911C;
    public static final int GL_WAIT_FAILED = 0x911D;
    public static final int GL_SYNC_FLUSH_COMMANDS_BIT = 0x00000001;
    public static final long GL_TIMEOUT_IGNORED = 0xFFFFFFFFFFFFFFFFL;

    @FFMDefinition("GLsync glFenceSync(GLenum condition, GLbitfield flags)")
    MemorySegment FenceSync(int condition, int flags);

    @FFMDefinition("GLboolean glIsSync(GLsync sync)")
    boolean IsSync(@FFMNullable MemorySegment sync);

    @FFMDefinition("void glDeleteSync(GLsync sync)")
    void DeleteSync(@FFMNullable MemorySegment sync);

    @FFMDefinition("GLenum glClientWaitSync(GLsync sync, GLbitfield flags, GLuint64 timeout)")
    int ClientWaitSync(@FFMNullable MemorySegment sync, int flags, long timeout);

    @FFMDefinition("void glWaitSync(GLsync sync, GLbitfield flags, GLuint64 timeout)")
    void WaitSync(@FFMNullable MemorySegment sync, int flags, long timeout);

    @FFMDefinition("void glGetInteger64v(GLenum pname, GLint64* data)")
    void GetInteger64v(int pname, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetSynciv(GLsync sync, GLenum pname, GLsizei count, GLsizei* length, GLint* values)")
    void GetSynciv(@FFMNullable MemorySegment sync, int pname, int count, @FFMNullable MemorySegment length, @FFMNullable MemorySegment values);

}
