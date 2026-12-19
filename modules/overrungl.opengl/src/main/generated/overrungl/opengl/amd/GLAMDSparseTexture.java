// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.amd;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_AMD_sparse_texture`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLAMDSparseTexture {
    public static final int GL_VIRTUAL_PAGE_SIZE_X_AMD = 0x9195;
    public static final int GL_VIRTUAL_PAGE_SIZE_Y_AMD = 0x9196;
    public static final int GL_VIRTUAL_PAGE_SIZE_Z_AMD = 0x9197;
    public static final int GL_MAX_SPARSE_TEXTURE_SIZE_AMD = 0x9198;
    public static final int GL_MAX_SPARSE_3D_TEXTURE_SIZE_AMD = 0x9199;
    public static final int GL_MAX_SPARSE_ARRAY_TEXTURE_LAYERS = 0x919A;
    public static final int GL_MIN_SPARSE_LEVEL_AMD = 0x919B;
    public static final int GL_MIN_LOD_WARNING_AMD = 0x919C;
    public static final int GL_TEXTURE_STORAGE_SPARSE_BIT_AMD = 0x00000001;

    @FFMDefinition("void glTexStorageSparseAMD(GLenum target, GLenum internalFormat, GLsizei width, GLsizei height, GLsizei depth, GLsizei layers, GLbitfield flags)")
    void TexStorageSparseAMD(int target, int internalFormat, int width, int height, int depth, int layers, int flags);

    @FFMDefinition("void glTextureStorageSparseAMD(GLuint texture, GLenum target, GLenum internalFormat, GLsizei width, GLsizei height, GLsizei depth, GLsizei layers, GLbitfield flags)")
    void TextureStorageSparseAMD(int texture, int target, int internalFormat, int width, int height, int depth, int layers, int flags);

}
