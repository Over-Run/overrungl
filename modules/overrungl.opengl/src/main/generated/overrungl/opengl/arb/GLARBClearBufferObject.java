// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_clear_buffer_object`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBClearBufferObject {

    @FFMDefinition("void glClearBufferData(GLenum target, GLenum internalformat, GLenum format, GLenum type, const void* data)")
    void ClearBufferData(int target, int internalformat, int format, int type, @FFMNullable MemorySegment data);

    @FFMDefinition("void glClearBufferSubData(GLenum target, GLenum internalformat, GLintptr offset, GLsizeiptr size, GLenum format, GLenum type, const void* data)")
    void ClearBufferSubData(int target, int internalformat, long offset, long size, int format, int type, @FFMNullable MemorySegment data);

}
