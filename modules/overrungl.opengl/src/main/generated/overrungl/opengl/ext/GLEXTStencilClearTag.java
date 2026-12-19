// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_stencil_clear_tag`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTStencilClearTag {
    public static final int GL_STENCIL_TAG_BITS_EXT = 0x88F2;
    public static final int GL_STENCIL_CLEAR_TAG_VALUE_EXT = 0x88F3;

    @FFMDefinition("void glStencilClearTagEXT(GLsizei stencilTagBits, GLuint stencilClearTag)")
    void StencilClearTagEXT(int stencilTagBits, int stencilClearTag);

}
