// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.amd;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_AMD_multi_draw_indirect`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLAMDMultiDrawIndirect {

    @FFMDefinition("void glMultiDrawArraysIndirectAMD(GLenum mode, const void* indirect, GLsizei primcount, GLsizei stride)")
    void MultiDrawArraysIndirectAMD(int mode, @FFMNullable MemorySegment indirect, int primcount, int stride);

    @FFMDefinition("void glMultiDrawElementsIndirectAMD(GLenum mode, GLenum type, const void* indirect, GLsizei primcount, GLsizei stride)")
    void MultiDrawElementsIndirectAMD(int mode, int type, @FFMNullable MemorySegment indirect, int primcount, int stride);

}
