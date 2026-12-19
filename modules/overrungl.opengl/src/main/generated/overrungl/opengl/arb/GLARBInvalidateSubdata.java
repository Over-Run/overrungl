// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_invalidate_subdata`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBInvalidateSubdata {

    @FFMDefinition("void glInvalidateTexSubImage(GLuint texture, GLint level, GLint xoffset, GLint yoffset, GLint zoffset, GLsizei width, GLsizei height, GLsizei depth)")
    void InvalidateTexSubImage(int texture, int level, int xoffset, int yoffset, int zoffset, int width, int height, int depth);

    @FFMDefinition("void glInvalidateTexImage(GLuint texture, GLint level)")
    void InvalidateTexImage(int texture, int level);

    @FFMDefinition("void glInvalidateBufferSubData(GLuint buffer, GLintptr offset, GLsizeiptr length)")
    void InvalidateBufferSubData(int buffer, long offset, long length);

    @FFMDefinition("void glInvalidateBufferData(GLuint buffer)")
    void InvalidateBufferData(int buffer);

    @FFMDefinition("void glInvalidateFramebuffer(GLenum target, GLsizei numAttachments, const GLenum* attachments)")
    void InvalidateFramebuffer(int target, int numAttachments, @FFMNullable MemorySegment attachments);

    @FFMDefinition("void glInvalidateSubFramebuffer(GLenum target, GLsizei numAttachments, const GLenum* attachments, GLint x, GLint y, GLsizei width, GLsizei height)")
    void InvalidateSubFramebuffer(int target, int numAttachments, @FFMNullable MemorySegment attachments, int x, int y, int width, int height);

}
