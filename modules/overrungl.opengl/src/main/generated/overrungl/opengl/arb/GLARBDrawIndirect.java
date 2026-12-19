// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_draw_indirect`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBDrawIndirect {
    public static final int GL_DRAW_INDIRECT_BUFFER = 0x8F3F;
    public static final int GL_DRAW_INDIRECT_BUFFER_BINDING = 0x8F43;

    @FFMDefinition("void glDrawArraysIndirect(GLenum mode, const void* indirect)")
    void DrawArraysIndirect(int mode, @FFMNullable MemorySegment indirect);

    @FFMDefinition("void glDrawElementsIndirect(GLenum mode, GLenum type, const void* indirect)")
    void DrawElementsIndirect(int mode, int type, @FFMNullable MemorySegment indirect);

}
