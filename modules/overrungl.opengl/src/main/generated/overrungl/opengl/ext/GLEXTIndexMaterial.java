// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_index_material`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTIndexMaterial {
    public static final int GL_INDEX_MATERIAL_EXT = 0x81B8;
    public static final int GL_INDEX_MATERIAL_PARAMETER_EXT = 0x81B9;
    public static final int GL_INDEX_MATERIAL_FACE_EXT = 0x81BA;

    @FFMDefinition("void glIndexMaterialEXT(GLenum face, GLenum mode)")
    void IndexMaterialEXT(int face, int mode);

}
