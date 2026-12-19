// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_memory_object_fd`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTMemoryObjectFd {
    public static final int GL_HANDLE_TYPE_OPAQUE_FD_EXT = 0x9586;

    @FFMDefinition("void glImportMemoryFdEXT(GLuint memory, GLuint64 size, GLenum handleType, GLint fd)")
    void ImportMemoryFdEXT(int memory, long size, int handleType, int fd);

}
