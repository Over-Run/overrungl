// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_blend_func_extended`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBBlendFuncExtended {
    public static final int GL_SRC1_COLOR = 0x88F9;
    public static final int GL_SRC1_ALPHA = 0x8589;
    public static final int GL_ONE_MINUS_SRC1_COLOR = 0x88FA;
    public static final int GL_ONE_MINUS_SRC1_ALPHA = 0x88FB;
    public static final int GL_MAX_DUAL_SOURCE_DRAW_BUFFERS = 0x88FC;

    @FFMDefinition("void glBindFragDataLocationIndexed(GLuint program, GLuint colorNumber, GLuint index, const GLchar* name)")
    void BindFragDataLocationIndexed(int program, int colorNumber, int index, @FFMNullable MemorySegment name);

    @FFMDefinition("GLint glGetFragDataIndex(GLuint program, const GLchar* name)")
    int GetFragDataIndex(int program, @FFMNullable MemorySegment name);

}
