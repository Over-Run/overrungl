// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_timer_query`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTTimerQuery {
    public static final int GL_TIME_ELAPSED_EXT = 0x88BF;

    @FFMDefinition("void glGetQueryObjecti64vEXT(GLuint id, GLenum pname, GLint64* params)")
    void GetQueryObjecti64vEXT(int id, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetQueryObjectui64vEXT(GLuint id, GLenum pname, GLuint64* params)")
    void GetQueryObjectui64vEXT(int id, int pname, @FFMNullable MemorySegment params);

}
