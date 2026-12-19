// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_draw_elements_base_vertex`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBDrawElementsBaseVertex {

    @FFMDefinition("void glDrawElementsBaseVertex(GLenum mode, GLsizei count, GLenum type, const void* indices, GLint basevertex)")
    void DrawElementsBaseVertex(int mode, int count, int type, @FFMNullable MemorySegment indices, int basevertex);

    @FFMDefinition("void glDrawRangeElementsBaseVertex(GLenum mode, GLuint start, GLuint end, GLsizei count, GLenum type, const void* indices, GLint basevertex)")
    void DrawRangeElementsBaseVertex(int mode, int start, int end, int count, int type, @FFMNullable MemorySegment indices, int basevertex);

    @FFMDefinition("void glDrawElementsInstancedBaseVertex(GLenum mode, GLsizei count, GLenum type, const void* indices, GLsizei instancecount, GLint basevertex)")
    void DrawElementsInstancedBaseVertex(int mode, int count, int type, @FFMNullable MemorySegment indices, int instancecount, int basevertex);

    @FFMDefinition("void glMultiDrawElementsBaseVertex(GLenum mode, const GLsizei* count, GLenum type, const void* const * indices, GLsizei drawcount, const GLint* basevertex)")
    void MultiDrawElementsBaseVertex(int mode, @FFMNullable MemorySegment count, int type, @FFMNullable MemorySegment indices, int drawcount, @FFMNullable MemorySegment basevertex);

}
