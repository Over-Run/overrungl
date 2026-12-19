// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.amd;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_AMD_stencil_operation_extended`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLAMDStencilOperationExtended {
    public static final int GL_SET_AMD = 0x874A;
    public static final int GL_REPLACE_VALUE_AMD = 0x874B;
    public static final int GL_STENCIL_OP_VALUE_AMD = 0x874C;
    public static final int GL_STENCIL_BACK_OP_VALUE_AMD = 0x874D;

    @FFMDefinition("void glStencilOpValueAMD(GLenum face, GLuint value)")
    void StencilOpValueAMD(int face, int value);

}
