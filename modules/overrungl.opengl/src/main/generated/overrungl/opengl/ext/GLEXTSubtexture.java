// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_subtexture`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTSubtexture {

    @FFMDefinition("void glTexSubImage1DEXT(GLenum target, GLint level, GLint xoffset, GLsizei width, GLenum format, GLenum type, const void* pixels)")
    void TexSubImage1DEXT(int target, int level, int xoffset, int width, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glTexSubImage2DEXT(GLenum target, GLint level, GLint xoffset, GLint yoffset, GLsizei width, GLsizei height, GLenum format, GLenum type, const void* pixels)")
    void TexSubImage2DEXT(int target, int level, int xoffset, int yoffset, int width, int height, int format, int type, @FFMNullable MemorySegment pixels);

}
