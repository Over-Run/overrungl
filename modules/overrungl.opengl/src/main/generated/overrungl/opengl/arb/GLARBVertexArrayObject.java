// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_vertex_array_object`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBVertexArrayObject {
    public static final int GL_VERTEX_ARRAY_BINDING = 0x85B5;

    @FFMDefinition("void glBindVertexArray(GLuint array)")
    void BindVertexArray(int array);

    @FFMDefinition("void glDeleteVertexArrays(GLsizei n, const GLuint* arrays)")
    void DeleteVertexArrays(int n, @FFMNullable MemorySegment arrays);

    @FFMDefinition("void glGenVertexArrays(GLsizei n, GLuint* arrays)")
    void GenVertexArrays(int n, @FFMNullable MemorySegment arrays);

    @FFMDefinition("GLboolean glIsVertexArray(GLuint array)")
    boolean IsVertexArray(int array);

}
