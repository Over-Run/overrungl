// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_texture_object`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTTextureObject {
    public static final int GL_TEXTURE_PRIORITY_EXT = 0x8066;
    public static final int GL_TEXTURE_RESIDENT_EXT = 0x8067;
    public static final int GL_TEXTURE_1D_BINDING_EXT = 0x8068;
    public static final int GL_TEXTURE_2D_BINDING_EXT = 0x8069;
    public static final int GL_TEXTURE_3D_BINDING_EXT = 0x806A;

    @FFMDefinition("GLboolean glAreTexturesResidentEXT(GLsizei n, const GLuint* textures, GLboolean* residences)")
    boolean AreTexturesResidentEXT(int n, @FFMNullable MemorySegment textures, @FFMNullable MemorySegment residences);

    @FFMDefinition("void glBindTextureEXT(GLenum target, GLuint texture)")
    void BindTextureEXT(int target, int texture);

    @FFMDefinition("void glDeleteTexturesEXT(GLsizei n, const GLuint* textures)")
    void DeleteTexturesEXT(int n, @FFMNullable MemorySegment textures);

    @FFMDefinition("void glGenTexturesEXT(GLsizei n, GLuint* textures)")
    void GenTexturesEXT(int n, @FFMNullable MemorySegment textures);

    @FFMDefinition("GLboolean glIsTextureEXT(GLuint texture)")
    boolean IsTextureEXT(int texture);

    @FFMDefinition("void glPrioritizeTexturesEXT(GLsizei n, const GLuint* textures, const GLclampf* priorities)")
    void PrioritizeTexturesEXT(int n, @FFMNullable MemorySegment textures, @FFMNullable MemorySegment priorities);

}
