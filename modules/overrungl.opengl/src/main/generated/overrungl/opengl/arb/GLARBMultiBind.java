// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_multi_bind`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBMultiBind {

    @FFMDefinition("void glBindBuffersBase(GLenum target, GLuint first, GLsizei count, const GLuint* buffers)")
    void BindBuffersBase(int target, int first, int count, @FFMNullable MemorySegment buffers);

    @FFMDefinition("void glBindBuffersRange(GLenum target, GLuint first, GLsizei count, const GLuint* buffers, const GLintptr* offsets, const GLsizeiptr* sizes)")
    void BindBuffersRange(int target, int first, int count, @FFMNullable MemorySegment buffers, @FFMNullable MemorySegment offsets, @FFMNullable MemorySegment sizes);

    @FFMDefinition("void glBindTextures(GLuint first, GLsizei count, const GLuint* textures)")
    void BindTextures(int first, int count, @FFMNullable MemorySegment textures);

    @FFMDefinition("void glBindSamplers(GLuint first, GLsizei count, const GLuint* samplers)")
    void BindSamplers(int first, int count, @FFMNullable MemorySegment samplers);

    @FFMDefinition("void glBindImageTextures(GLuint first, GLsizei count, const GLuint* textures)")
    void BindImageTextures(int first, int count, @FFMNullable MemorySegment textures);

    @FFMDefinition("void glBindVertexBuffers(GLuint first, GLsizei count, const GLuint* buffers, const GLintptr* offsets, const GLsizei* strides)")
    void BindVertexBuffers(int first, int count, @FFMNullable MemorySegment buffers, @FFMNullable MemorySegment offsets, @FFMNullable MemorySegment strides);

}
