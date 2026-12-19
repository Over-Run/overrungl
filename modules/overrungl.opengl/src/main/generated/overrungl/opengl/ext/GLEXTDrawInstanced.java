// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_draw_instanced`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTDrawInstanced {

    @FFMDefinition("void glDrawArraysInstancedEXT(GLenum mode, GLint start, GLsizei count, GLsizei primcount)")
    void DrawArraysInstancedEXT(int mode, int start, int count, int primcount);

    @FFMDefinition("void glDrawElementsInstancedEXT(GLenum mode, GLsizei count, GLenum type, const void* indices, GLsizei primcount)")
    void DrawElementsInstancedEXT(int mode, int count, int type, @FFMNullable MemorySegment indices, int primcount);

}
