// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_map_buffer_range`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBMapBufferRange {
    public static final int GL_MAP_READ_BIT = 0x0001;
    public static final int GL_MAP_WRITE_BIT = 0x0002;
    public static final int GL_MAP_INVALIDATE_RANGE_BIT = 0x0004;
    public static final int GL_MAP_INVALIDATE_BUFFER_BIT = 0x0008;
    public static final int GL_MAP_FLUSH_EXPLICIT_BIT = 0x0010;
    public static final int GL_MAP_UNSYNCHRONIZED_BIT = 0x0020;

    @FFMDefinition("void* glMapBufferRange(GLenum target, GLintptr offset, GLsizeiptr length, GLbitfield access)")
    MemorySegment MapBufferRange(int target, long offset, long length, int access);

    @FFMDefinition("void glFlushMappedBufferRange(GLenum target, GLintptr offset, GLsizeiptr length)")
    void FlushMappedBufferRange(int target, long offset, long length);

}
