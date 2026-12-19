// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_semaphore_win32`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTSemaphoreWin32 {
    public static final int GL_HANDLE_TYPE_OPAQUE_WIN32_EXT = 0x9587;
    public static final int GL_HANDLE_TYPE_OPAQUE_WIN32_KMT_EXT = 0x9588;
    public static final int GL_DEVICE_LUID_EXT = 0x9599;
    public static final int GL_DEVICE_NODE_MASK_EXT = 0x959A;
    public static final int GL_LUID_SIZE_EXT = 8;
    public static final int GL_HANDLE_TYPE_D3D12_FENCE_EXT = 0x9594;
    public static final int GL_D3D12_FENCE_VALUE_EXT = 0x9595;

    @FFMDefinition("void glImportSemaphoreWin32HandleEXT(GLuint semaphore, GLenum handleType, void* handle)")
    void ImportSemaphoreWin32HandleEXT(int semaphore, int handleType, @FFMNullable MemorySegment handle);

    @FFMDefinition("void glImportSemaphoreWin32NameEXT(GLuint semaphore, GLenum handleType, const void* name)")
    void ImportSemaphoreWin32NameEXT(int semaphore, int handleType, @FFMNullable MemorySegment name);

}
