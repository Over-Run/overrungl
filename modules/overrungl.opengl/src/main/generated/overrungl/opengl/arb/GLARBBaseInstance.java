// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_base_instance`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBBaseInstance {

    @FFMDefinition("void glDrawArraysInstancedBaseInstance(GLenum mode, GLint first, GLsizei count, GLsizei instancecount, GLuint baseinstance)")
    void DrawArraysInstancedBaseInstance(int mode, int first, int count, int instancecount, int baseinstance);

    @FFMDefinition("void glDrawElementsInstancedBaseInstance(GLenum mode, GLsizei count, GLenum type, const void* indices, GLsizei instancecount, GLuint baseinstance)")
    void DrawElementsInstancedBaseInstance(int mode, int count, int type, @FFMNullable MemorySegment indices, int instancecount, int baseinstance);

    @FFMDefinition("void glDrawElementsInstancedBaseVertexBaseInstance(GLenum mode, GLsizei count, GLenum type, const void* indices, GLsizei instancecount, GLint basevertex, GLuint baseinstance)")
    void DrawElementsInstancedBaseVertexBaseInstance(int mode, int count, int type, @FFMNullable MemorySegment indices, int instancecount, int basevertex, int baseinstance);

}
