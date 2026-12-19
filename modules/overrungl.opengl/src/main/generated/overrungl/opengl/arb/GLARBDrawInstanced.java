// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_draw_instanced`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBDrawInstanced {

    @FFMDefinition("void glDrawArraysInstancedARB(GLenum mode, GLint first, GLsizei count, GLsizei primcount)")
    void DrawArraysInstancedARB(int mode, int first, int count, int primcount);

    @FFMDefinition("void glDrawElementsInstancedARB(GLenum mode, GLsizei count, GLenum type, const void* indices, GLsizei primcount)")
    void DrawElementsInstancedARB(int mode, int count, int type, @FFMNullable MemorySegment indices, int primcount);

}
