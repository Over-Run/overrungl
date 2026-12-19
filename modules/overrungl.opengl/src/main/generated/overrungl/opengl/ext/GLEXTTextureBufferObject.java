// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_texture_buffer_object`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTTextureBufferObject {
    public static final int GL_TEXTURE_BUFFER_EXT = 0x8C2A;
    public static final int GL_MAX_TEXTURE_BUFFER_SIZE_EXT = 0x8C2B;
    public static final int GL_TEXTURE_BINDING_BUFFER_EXT = 0x8C2C;
    public static final int GL_TEXTURE_BUFFER_DATA_STORE_BINDING_EXT = 0x8C2D;
    public static final int GL_TEXTURE_BUFFER_FORMAT_EXT = 0x8C2E;

    @FFMDefinition("void glTexBufferEXT(GLenum target, GLenum internalformat, GLuint buffer)")
    void TexBufferEXT(int target, int internalformat, int buffer);

}
