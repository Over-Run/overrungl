// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_clear_texture`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBClearTexture {
    public static final int GL_CLEAR_TEXTURE = 0x9365;

    @FFMDefinition("void glClearTexImage(GLuint texture, GLint level, GLenum format, GLenum type, const void* data)")
    void ClearTexImage(int texture, int level, int format, int type, @FFMNullable MemorySegment data);

    @FFMDefinition("void glClearTexSubImage(GLuint texture, GLint level, GLint xoffset, GLint yoffset, GLint zoffset, GLsizei width, GLsizei height, GLsizei depth, GLenum format, GLenum type, const void* data)")
    void ClearTexSubImage(int texture, int level, int xoffset, int yoffset, int zoffset, int width, int height, int depth, int format, int type, @FFMNullable MemorySegment data);

}
