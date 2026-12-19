// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_gpu_shader4`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTGpuShader4 {
    public static final int GL_SAMPLER_1D_ARRAY_EXT = 0x8DC0;
    public static final int GL_SAMPLER_2D_ARRAY_EXT = 0x8DC1;
    public static final int GL_SAMPLER_BUFFER_EXT = 0x8DC2;
    public static final int GL_SAMPLER_1D_ARRAY_SHADOW_EXT = 0x8DC3;
    public static final int GL_SAMPLER_2D_ARRAY_SHADOW_EXT = 0x8DC4;
    public static final int GL_SAMPLER_CUBE_SHADOW_EXT = 0x8DC5;
    public static final int GL_UNSIGNED_INT_VEC2_EXT = 0x8DC6;
    public static final int GL_UNSIGNED_INT_VEC3_EXT = 0x8DC7;
    public static final int GL_UNSIGNED_INT_VEC4_EXT = 0x8DC8;
    public static final int GL_INT_SAMPLER_1D_EXT = 0x8DC9;
    public static final int GL_INT_SAMPLER_2D_EXT = 0x8DCA;
    public static final int GL_INT_SAMPLER_3D_EXT = 0x8DCB;
    public static final int GL_INT_SAMPLER_CUBE_EXT = 0x8DCC;
    public static final int GL_INT_SAMPLER_2D_RECT_EXT = 0x8DCD;
    public static final int GL_INT_SAMPLER_1D_ARRAY_EXT = 0x8DCE;
    public static final int GL_INT_SAMPLER_2D_ARRAY_EXT = 0x8DCF;
    public static final int GL_INT_SAMPLER_BUFFER_EXT = 0x8DD0;
    public static final int GL_UNSIGNED_INT_SAMPLER_1D_EXT = 0x8DD1;
    public static final int GL_UNSIGNED_INT_SAMPLER_2D_EXT = 0x8DD2;
    public static final int GL_UNSIGNED_INT_SAMPLER_3D_EXT = 0x8DD3;
    public static final int GL_UNSIGNED_INT_SAMPLER_CUBE_EXT = 0x8DD4;
    public static final int GL_UNSIGNED_INT_SAMPLER_2D_RECT_EXT = 0x8DD5;
    public static final int GL_UNSIGNED_INT_SAMPLER_1D_ARRAY_EXT = 0x8DD6;
    public static final int GL_UNSIGNED_INT_SAMPLER_2D_ARRAY_EXT = 0x8DD7;
    public static final int GL_UNSIGNED_INT_SAMPLER_BUFFER_EXT = 0x8DD8;
    public static final int GL_MIN_PROGRAM_TEXEL_OFFSET_EXT = 0x8904;
    public static final int GL_MAX_PROGRAM_TEXEL_OFFSET_EXT = 0x8905;
    public static final int GL_VERTEX_ATTRIB_ARRAY_INTEGER_EXT = 0x88FD;

    @FFMDefinition("void glGetUniformuivEXT(GLuint program, GLint location, GLuint* params)")
    void GetUniformuivEXT(int program, int location, @FFMNullable MemorySegment params);

    @FFMDefinition("void glBindFragDataLocationEXT(GLuint program, GLuint color, const GLchar* name)")
    void BindFragDataLocationEXT(int program, int color, @FFMNullable MemorySegment name);

    @FFMDefinition("GLint glGetFragDataLocationEXT(GLuint program, const GLchar* name)")
    int GetFragDataLocationEXT(int program, @FFMNullable MemorySegment name);

    @FFMDefinition("void glUniform1uiEXT(GLint location, GLuint v0)")
    void Uniform1uiEXT(int location, int v0);

    @FFMDefinition("void glUniform2uiEXT(GLint location, GLuint v0, GLuint v1)")
    void Uniform2uiEXT(int location, int v0, int v1);

    @FFMDefinition("void glUniform3uiEXT(GLint location, GLuint v0, GLuint v1, GLuint v2)")
    void Uniform3uiEXT(int location, int v0, int v1, int v2);

    @FFMDefinition("void glUniform4uiEXT(GLint location, GLuint v0, GLuint v1, GLuint v2, GLuint v3)")
    void Uniform4uiEXT(int location, int v0, int v1, int v2, int v3);

    @FFMDefinition("void glUniform1uivEXT(GLint location, GLsizei count, const GLuint* value)")
    void Uniform1uivEXT(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform2uivEXT(GLint location, GLsizei count, const GLuint* value)")
    void Uniform2uivEXT(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform3uivEXT(GLint location, GLsizei count, const GLuint* value)")
    void Uniform3uivEXT(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glUniform4uivEXT(GLint location, GLsizei count, const GLuint* value)")
    void Uniform4uivEXT(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glVertexAttribI1iEXT(GLuint index, GLint x)")
    void VertexAttribI1iEXT(int index, int x);

    @FFMDefinition("void glVertexAttribI2iEXT(GLuint index, GLint x, GLint y)")
    void VertexAttribI2iEXT(int index, int x, int y);

    @FFMDefinition("void glVertexAttribI3iEXT(GLuint index, GLint x, GLint y, GLint z)")
    void VertexAttribI3iEXT(int index, int x, int y, int z);

    @FFMDefinition("void glVertexAttribI4iEXT(GLuint index, GLint x, GLint y, GLint z, GLint w)")
    void VertexAttribI4iEXT(int index, int x, int y, int z, int w);

    @FFMDefinition("void glVertexAttribI1uiEXT(GLuint index, GLuint x)")
    void VertexAttribI1uiEXT(int index, int x);

    @FFMDefinition("void glVertexAttribI2uiEXT(GLuint index, GLuint x, GLuint y)")
    void VertexAttribI2uiEXT(int index, int x, int y);

    @FFMDefinition("void glVertexAttribI3uiEXT(GLuint index, GLuint x, GLuint y, GLuint z)")
    void VertexAttribI3uiEXT(int index, int x, int y, int z);

    @FFMDefinition("void glVertexAttribI4uiEXT(GLuint index, GLuint x, GLuint y, GLuint z, GLuint w)")
    void VertexAttribI4uiEXT(int index, int x, int y, int z, int w);

    @FFMDefinition("void glVertexAttribI1ivEXT(GLuint index, const GLint* v)")
    void VertexAttribI1ivEXT(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribI2ivEXT(GLuint index, const GLint* v)")
    void VertexAttribI2ivEXT(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribI3ivEXT(GLuint index, const GLint* v)")
    void VertexAttribI3ivEXT(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribI4ivEXT(GLuint index, const GLint* v)")
    void VertexAttribI4ivEXT(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribI1uivEXT(GLuint index, const GLuint* v)")
    void VertexAttribI1uivEXT(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribI2uivEXT(GLuint index, const GLuint* v)")
    void VertexAttribI2uivEXT(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribI3uivEXT(GLuint index, const GLuint* v)")
    void VertexAttribI3uivEXT(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribI4uivEXT(GLuint index, const GLuint* v)")
    void VertexAttribI4uivEXT(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribI4bvEXT(GLuint index, const GLbyte* v)")
    void VertexAttribI4bvEXT(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribI4svEXT(GLuint index, const GLshort* v)")
    void VertexAttribI4svEXT(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribI4ubvEXT(GLuint index, const GLubyte* v)")
    void VertexAttribI4ubvEXT(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribI4usvEXT(GLuint index, const GLushort* v)")
    void VertexAttribI4usvEXT(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glVertexAttribIPointerEXT(GLuint index, GLint size, GLenum type, GLsizei stride, const void* pointer)")
    void VertexAttribIPointerEXT(int index, int size, int type, int stride, @FFMNullable MemorySegment pointer);

    @FFMDefinition("void glGetVertexAttribIivEXT(GLuint index, GLenum pname, GLint* params)")
    void GetVertexAttribIivEXT(int index, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetVertexAttribIuivEXT(GLuint index, GLenum pname, GLuint* params)")
    void GetVertexAttribIuivEXT(int index, int pname, @FFMNullable MemorySegment params);

}
