// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_win32_keyed_mutex`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTWin32KeyedMutex {

    @FFMDefinition("GLboolean glAcquireKeyedMutexWin32EXT(GLuint memory, GLuint64 key, GLuint timeout)")
    boolean AcquireKeyedMutexWin32EXT(int memory, long key, int timeout);

    @FFMDefinition("GLboolean glReleaseKeyedMutexWin32EXT(GLuint memory, GLuint64 key)")
    boolean ReleaseKeyedMutexWin32EXT(int memory, long key);

}
