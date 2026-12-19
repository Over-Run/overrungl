// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_multi_draw_indirect`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBMultiDrawIndirect {

    @FFMDefinition("void glMultiDrawArraysIndirect(GLenum mode, const void* indirect, GLsizei drawcount, GLsizei stride)")
    void MultiDrawArraysIndirect(int mode, @FFMNullable MemorySegment indirect, int drawcount, int stride);

    @FFMDefinition("void glMultiDrawElementsIndirect(GLenum mode, GLenum type, const void* indirect, GLsizei drawcount, GLsizei stride)")
    void MultiDrawElementsIndirect(int mode, int type, @FFMNullable MemorySegment indirect, int drawcount, int stride);

}
