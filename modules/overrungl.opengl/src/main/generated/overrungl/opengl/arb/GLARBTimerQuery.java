// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_timer_query`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBTimerQuery {
    public static final int GL_TIME_ELAPSED = 0x88BF;
    public static final int GL_TIMESTAMP = 0x8E28;

    @FFMDefinition("void glQueryCounter(GLuint id, GLenum target)")
    void QueryCounter(int id, int target);

    @FFMDefinition("void glGetQueryObjecti64v(GLuint id, GLenum pname, GLint64* params)")
    void GetQueryObjecti64v(int id, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetQueryObjectui64v(GLuint id, GLenum pname, GLuint64* params)")
    void GetQueryObjectui64v(int id, int pname, @FFMNullable MemorySegment params);

}
