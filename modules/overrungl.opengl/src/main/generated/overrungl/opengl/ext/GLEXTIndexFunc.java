// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_index_func`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTIndexFunc {
    public static final int GL_INDEX_TEST_EXT = 0x81B5;
    public static final int GL_INDEX_TEST_FUNC_EXT = 0x81B6;
    public static final int GL_INDEX_TEST_REF_EXT = 0x81B7;

    @FFMDefinition("void glIndexFuncEXT(GLenum func, GLclampf ref)")
    void IndexFuncEXT(int func, float ref);

}
