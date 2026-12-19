// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_vertex_attrib_binding`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBVertexAttribBinding {
    public static final int GL_VERTEX_ATTRIB_BINDING = 0x82D4;
    public static final int GL_VERTEX_ATTRIB_RELATIVE_OFFSET = 0x82D5;
    public static final int GL_VERTEX_BINDING_DIVISOR = 0x82D6;
    public static final int GL_VERTEX_BINDING_OFFSET = 0x82D7;
    public static final int GL_VERTEX_BINDING_STRIDE = 0x82D8;
    public static final int GL_MAX_VERTEX_ATTRIB_RELATIVE_OFFSET = 0x82D9;
    public static final int GL_MAX_VERTEX_ATTRIB_BINDINGS = 0x82DA;

    @FFMDefinition("void glBindVertexBuffer(GLuint bindingindex, GLuint buffer, GLintptr offset, GLsizei stride)")
    void BindVertexBuffer(int bindingindex, int buffer, long offset, int stride);

    @FFMDefinition("void glVertexAttribFormat(GLuint attribindex, GLint size, GLenum type, GLboolean normalized, GLuint relativeoffset)")
    void VertexAttribFormat(int attribindex, int size, int type, boolean normalized, int relativeoffset);

    @FFMDefinition("void glVertexAttribIFormat(GLuint attribindex, GLint size, GLenum type, GLuint relativeoffset)")
    void VertexAttribIFormat(int attribindex, int size, int type, int relativeoffset);

    @FFMDefinition("void glVertexAttribLFormat(GLuint attribindex, GLint size, GLenum type, GLuint relativeoffset)")
    void VertexAttribLFormat(int attribindex, int size, int type, int relativeoffset);

    @FFMDefinition("void glVertexAttribBinding(GLuint attribindex, GLuint bindingindex)")
    void VertexAttribBinding(int attribindex, int bindingindex);

    @FFMDefinition("void glVertexBindingDivisor(GLuint bindingindex, GLuint divisor)")
    void VertexBindingDivisor(int bindingindex, int divisor);

}
