// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_multi_draw_arrays`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTMultiDrawArrays {

    @FFMDefinition("void glMultiDrawArraysEXT(GLenum mode, const GLint* first, const GLsizei* count, GLsizei primcount)")
    void MultiDrawArraysEXT(int mode, @FFMNullable MemorySegment first, @FFMNullable MemorySegment count, int primcount);

    @FFMDefinition("void glMultiDrawElementsEXT(GLenum mode, const GLsizei* count, GLenum type, const void* const * indices, GLsizei primcount)")
    void MultiDrawElementsEXT(int mode, @FFMNullable MemorySegment count, int type, @FFMNullable MemorySegment indices, int primcount);

}
