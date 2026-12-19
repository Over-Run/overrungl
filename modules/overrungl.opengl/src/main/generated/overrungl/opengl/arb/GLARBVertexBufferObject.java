// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_vertex_buffer_object`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBVertexBufferObject {
    public static final int GL_BUFFER_SIZE_ARB = 0x8764;
    public static final int GL_BUFFER_USAGE_ARB = 0x8765;
    public static final int GL_ARRAY_BUFFER_ARB = 0x8892;
    public static final int GL_ELEMENT_ARRAY_BUFFER_ARB = 0x8893;
    public static final int GL_ARRAY_BUFFER_BINDING_ARB = 0x8894;
    public static final int GL_ELEMENT_ARRAY_BUFFER_BINDING_ARB = 0x8895;
    public static final int GL_VERTEX_ARRAY_BUFFER_BINDING_ARB = 0x8896;
    public static final int GL_NORMAL_ARRAY_BUFFER_BINDING_ARB = 0x8897;
    public static final int GL_COLOR_ARRAY_BUFFER_BINDING_ARB = 0x8898;
    public static final int GL_INDEX_ARRAY_BUFFER_BINDING_ARB = 0x8899;
    public static final int GL_TEXTURE_COORD_ARRAY_BUFFER_BINDING_ARB = 0x889A;
    public static final int GL_EDGE_FLAG_ARRAY_BUFFER_BINDING_ARB = 0x889B;
    public static final int GL_SECONDARY_COLOR_ARRAY_BUFFER_BINDING_ARB = 0x889C;
    public static final int GL_FOG_COORDINATE_ARRAY_BUFFER_BINDING_ARB = 0x889D;
    public static final int GL_WEIGHT_ARRAY_BUFFER_BINDING_ARB = 0x889E;
    public static final int GL_VERTEX_ATTRIB_ARRAY_BUFFER_BINDING_ARB = 0x889F;
    public static final int GL_READ_ONLY_ARB = 0x88B8;
    public static final int GL_WRITE_ONLY_ARB = 0x88B9;
    public static final int GL_READ_WRITE_ARB = 0x88BA;
    public static final int GL_BUFFER_ACCESS_ARB = 0x88BB;
    public static final int GL_BUFFER_MAPPED_ARB = 0x88BC;
    public static final int GL_BUFFER_MAP_POINTER_ARB = 0x88BD;
    public static final int GL_STREAM_DRAW_ARB = 0x88E0;
    public static final int GL_STREAM_READ_ARB = 0x88E1;
    public static final int GL_STREAM_COPY_ARB = 0x88E2;
    public static final int GL_STATIC_DRAW_ARB = 0x88E4;
    public static final int GL_STATIC_READ_ARB = 0x88E5;
    public static final int GL_STATIC_COPY_ARB = 0x88E6;
    public static final int GL_DYNAMIC_DRAW_ARB = 0x88E8;
    public static final int GL_DYNAMIC_READ_ARB = 0x88E9;
    public static final int GL_DYNAMIC_COPY_ARB = 0x88EA;

    @FFMDefinition("void glBindBufferARB(GLenum target, GLuint buffer)")
    void BindBufferARB(int target, int buffer);

    @FFMDefinition("void glDeleteBuffersARB(GLsizei n, const GLuint* buffers)")
    void DeleteBuffersARB(int n, @FFMNullable MemorySegment buffers);

    @FFMDefinition("void glGenBuffersARB(GLsizei n, GLuint* buffers)")
    void GenBuffersARB(int n, @FFMNullable MemorySegment buffers);

    @FFMDefinition("GLboolean glIsBufferARB(GLuint buffer)")
    boolean IsBufferARB(int buffer);

    @FFMDefinition("void glBufferDataARB(GLenum target, GLsizeiptrARB size, const void* data, GLenum usage)")
    void BufferDataARB(int target, long size, @FFMNullable MemorySegment data, int usage);

    @FFMDefinition("void glBufferSubDataARB(GLenum target, GLintptrARB offset, GLsizeiptrARB size, const void* data)")
    void BufferSubDataARB(int target, long offset, long size, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetBufferSubDataARB(GLenum target, GLintptrARB offset, GLsizeiptrARB size, void* data)")
    void GetBufferSubDataARB(int target, long offset, long size, @FFMNullable MemorySegment data);

    @FFMDefinition("void* glMapBufferARB(GLenum target, GLenum access)")
    MemorySegment MapBufferARB(int target, int access);

    @FFMDefinition("GLboolean glUnmapBufferARB(GLenum target)")
    boolean UnmapBufferARB(int target);

    @FFMDefinition("void glGetBufferParameterivARB(GLenum target, GLenum pname, GLint* params)")
    void GetBufferParameterivARB(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetBufferPointervARB(GLenum target, GLenum pname, void** params)")
    void GetBufferPointervARB(int target, int pname, @FFMNullable MemorySegment params);

}
