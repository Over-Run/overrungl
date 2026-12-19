// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import static overrungl.internal.RuntimeHelper.*;
/// Constants and functions of OpenGL 1.5.
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GL15 extends GL14 {
    public static final int GL_BUFFER_SIZE = 0x8764;
    public static final int GL_BUFFER_USAGE = 0x8765;
    public static final int GL_QUERY_COUNTER_BITS = 0x8864;
    public static final int GL_CURRENT_QUERY = 0x8865;
    public static final int GL_QUERY_RESULT = 0x8866;
    public static final int GL_QUERY_RESULT_AVAILABLE = 0x8867;
    public static final int GL_ARRAY_BUFFER = 0x8892;
    public static final int GL_ELEMENT_ARRAY_BUFFER = 0x8893;
    public static final int GL_ARRAY_BUFFER_BINDING = 0x8894;
    public static final int GL_ELEMENT_ARRAY_BUFFER_BINDING = 0x8895;
    public static final int GL_VERTEX_ATTRIB_ARRAY_BUFFER_BINDING = 0x889F;
    public static final int GL_READ_ONLY = 0x88B8;
    public static final int GL_WRITE_ONLY = 0x88B9;
    public static final int GL_READ_WRITE = 0x88BA;
    public static final int GL_BUFFER_ACCESS = 0x88BB;
    public static final int GL_BUFFER_MAPPED = 0x88BC;
    public static final int GL_BUFFER_MAP_POINTER = 0x88BD;
    public static final int GL_STREAM_DRAW = 0x88E0;
    public static final int GL_STREAM_READ = 0x88E1;
    public static final int GL_STREAM_COPY = 0x88E2;
    public static final int GL_STATIC_DRAW = 0x88E4;
    public static final int GL_STATIC_READ = 0x88E5;
    public static final int GL_STATIC_COPY = 0x88E6;
    public static final int GL_DYNAMIC_DRAW = 0x88E8;
    public static final int GL_DYNAMIC_READ = 0x88E9;
    public static final int GL_DYNAMIC_COPY = 0x88EA;
    public static final int GL_SAMPLES_PASSED = 0x8914;
    public static final int GL_SRC1_ALPHA = 0x8589;

    @FFMDefinition("void glGenQueries(GLsizei n, GLuint* ids)")
    void GenQueries(int n, @FFMNullable MemorySegment ids);

    @FFMDefinition("void glDeleteQueries(GLsizei n, const GLuint* ids)")
    void DeleteQueries(int n, @FFMNullable MemorySegment ids);

    @FFMDefinition("GLboolean glIsQuery(GLuint id)")
    boolean IsQuery(int id);

    @FFMDefinition("void glBeginQuery(GLenum target, GLuint id)")
    void BeginQuery(int target, int id);

    @FFMDefinition("void glEndQuery(GLenum target)")
    void EndQuery(int target);

    @FFMDefinition("void glGetQueryiv(GLenum target, GLenum pname, GLint* params)")
    void GetQueryiv(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetQueryObjectiv(GLuint id, GLenum pname, GLint* params)")
    void GetQueryObjectiv(int id, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetQueryObjectuiv(GLuint id, GLenum pname, GLuint* params)")
    void GetQueryObjectuiv(int id, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glBindBuffer(GLenum target, GLuint buffer)")
    void BindBuffer(int target, int buffer);

    @FFMDefinition("void glDeleteBuffers(GLsizei n, const GLuint* buffers)")
    void DeleteBuffers(int n, @FFMNullable MemorySegment buffers);

    @FFMDefinition("void glGenBuffers(GLsizei n, GLuint* buffers)")
    void GenBuffers(int n, @FFMNullable MemorySegment buffers);

    @FFMDefinition("GLboolean glIsBuffer(GLuint buffer)")
    boolean IsBuffer(int buffer);

    @FFMDefinition("void glBufferData(GLenum target, GLsizeiptr size, const void* data, GLenum usage)")
    void BufferData(int target, long size, @FFMNullable MemorySegment data, int usage);

    @FFMDefinition("void glBufferSubData(GLenum target, GLintptr offset, GLsizeiptr size, const void* data)")
    void BufferSubData(int target, long offset, long size, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetBufferSubData(GLenum target, GLintptr offset, GLsizeiptr size, void* data)")
    void GetBufferSubData(int target, long offset, long size, @FFMNullable MemorySegment data);

    @FFMDefinition("void* glMapBuffer(GLenum target, GLenum access)")
    MemorySegment MapBuffer(int target, int access);

    @FFMDefinition("GLboolean glUnmapBuffer(GLenum target)")
    boolean UnmapBuffer(int target);

    @FFMDefinition("void glGetBufferParameteriv(GLenum target, GLenum pname, GLint* params)")
    void GetBufferParameteriv(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetBufferPointerv(GLenum target, GLenum pname, void** params)")
    void GetBufferPointerv(int target, int pname, @FFMNullable MemorySegment params);

}
