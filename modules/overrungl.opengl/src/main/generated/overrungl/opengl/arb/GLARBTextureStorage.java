// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_texture_storage`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBTextureStorage {
    public static final int GL_TEXTURE_IMMUTABLE_FORMAT = 0x912F;

    @FFMDefinition("void glTexStorage1D(GLenum target, GLsizei levels, GLenum internalformat, GLsizei width)")
    void TexStorage1D(int target, int levels, int internalformat, int width);

    @FFMDefinition("void glTexStorage2D(GLenum target, GLsizei levels, GLenum internalformat, GLsizei width, GLsizei height)")
    void TexStorage2D(int target, int levels, int internalformat, int width, int height);

    @FFMDefinition("void glTexStorage3D(GLenum target, GLsizei levels, GLenum internalformat, GLsizei width, GLsizei height, GLsizei depth)")
    void TexStorage3D(int target, int levels, int internalformat, int width, int height, int depth);

}
