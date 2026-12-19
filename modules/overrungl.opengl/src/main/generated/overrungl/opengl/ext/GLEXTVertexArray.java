// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_vertex_array`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTVertexArray {
    public static final int GL_VERTEX_ARRAY_EXT = 0x8074;
    public static final int GL_NORMAL_ARRAY_EXT = 0x8075;
    public static final int GL_COLOR_ARRAY_EXT = 0x8076;
    public static final int GL_INDEX_ARRAY_EXT = 0x8077;
    public static final int GL_TEXTURE_COORD_ARRAY_EXT = 0x8078;
    public static final int GL_EDGE_FLAG_ARRAY_EXT = 0x8079;
    public static final int GL_VERTEX_ARRAY_SIZE_EXT = 0x807A;
    public static final int GL_VERTEX_ARRAY_TYPE_EXT = 0x807B;
    public static final int GL_VERTEX_ARRAY_STRIDE_EXT = 0x807C;
    public static final int GL_VERTEX_ARRAY_COUNT_EXT = 0x807D;
    public static final int GL_NORMAL_ARRAY_TYPE_EXT = 0x807E;
    public static final int GL_NORMAL_ARRAY_STRIDE_EXT = 0x807F;
    public static final int GL_NORMAL_ARRAY_COUNT_EXT = 0x8080;
    public static final int GL_COLOR_ARRAY_SIZE_EXT = 0x8081;
    public static final int GL_COLOR_ARRAY_TYPE_EXT = 0x8082;
    public static final int GL_COLOR_ARRAY_STRIDE_EXT = 0x8083;
    public static final int GL_COLOR_ARRAY_COUNT_EXT = 0x8084;
    public static final int GL_INDEX_ARRAY_TYPE_EXT = 0x8085;
    public static final int GL_INDEX_ARRAY_STRIDE_EXT = 0x8086;
    public static final int GL_INDEX_ARRAY_COUNT_EXT = 0x8087;
    public static final int GL_TEXTURE_COORD_ARRAY_SIZE_EXT = 0x8088;
    public static final int GL_TEXTURE_COORD_ARRAY_TYPE_EXT = 0x8089;
    public static final int GL_TEXTURE_COORD_ARRAY_STRIDE_EXT = 0x808A;
    public static final int GL_TEXTURE_COORD_ARRAY_COUNT_EXT = 0x808B;
    public static final int GL_EDGE_FLAG_ARRAY_STRIDE_EXT = 0x808C;
    public static final int GL_EDGE_FLAG_ARRAY_COUNT_EXT = 0x808D;
    public static final int GL_VERTEX_ARRAY_POINTER_EXT = 0x808E;
    public static final int GL_NORMAL_ARRAY_POINTER_EXT = 0x808F;
    public static final int GL_COLOR_ARRAY_POINTER_EXT = 0x8090;
    public static final int GL_INDEX_ARRAY_POINTER_EXT = 0x8091;
    public static final int GL_TEXTURE_COORD_ARRAY_POINTER_EXT = 0x8092;
    public static final int GL_EDGE_FLAG_ARRAY_POINTER_EXT = 0x8093;

    @FFMDefinition("void glArrayElementEXT(GLint i)")
    void ArrayElementEXT(int i);

    @FFMDefinition("void glColorPointerEXT(GLint size, GLenum type, GLsizei stride, GLsizei count, const void* pointer)")
    void ColorPointerEXT(int size, int type, int stride, int count, @FFMNullable MemorySegment pointer);

    @FFMDefinition("void glDrawArraysEXT(GLenum mode, GLint first, GLsizei count)")
    void DrawArraysEXT(int mode, int first, int count);

    @FFMDefinition("void glEdgeFlagPointerEXT(GLsizei stride, GLsizei count, const GLboolean* pointer)")
    void EdgeFlagPointerEXT(int stride, int count, @FFMNullable MemorySegment pointer);

    @FFMDefinition("void glGetPointervEXT(GLenum pname, void** params)")
    void GetPointervEXT(int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glIndexPointerEXT(GLenum type, GLsizei stride, GLsizei count, const void* pointer)")
    void IndexPointerEXT(int type, int stride, int count, @FFMNullable MemorySegment pointer);

    @FFMDefinition("void glNormalPointerEXT(GLenum type, GLsizei stride, GLsizei count, const void* pointer)")
    void NormalPointerEXT(int type, int stride, int count, @FFMNullable MemorySegment pointer);

    @FFMDefinition("void glTexCoordPointerEXT(GLint size, GLenum type, GLsizei stride, GLsizei count, const void* pointer)")
    void TexCoordPointerEXT(int size, int type, int stride, int count, @FFMNullable MemorySegment pointer);

    @FFMDefinition("void glVertexPointerEXT(GLint size, GLenum type, GLsizei stride, GLsizei count, const void* pointer)")
    void VertexPointerEXT(int size, int type, int stride, int count, @FFMNullable MemorySegment pointer);

}
