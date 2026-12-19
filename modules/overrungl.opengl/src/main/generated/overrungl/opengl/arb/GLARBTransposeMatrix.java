// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_transpose_matrix`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBTransposeMatrix {
    public static final int GL_TRANSPOSE_MODELVIEW_MATRIX_ARB = 0x84E3;
    public static final int GL_TRANSPOSE_PROJECTION_MATRIX_ARB = 0x84E4;
    public static final int GL_TRANSPOSE_TEXTURE_MATRIX_ARB = 0x84E5;
    public static final int GL_TRANSPOSE_COLOR_MATRIX_ARB = 0x84E6;

    @FFMDefinition("void glLoadTransposeMatrixfARB(const GLfloat* m)")
    void LoadTransposeMatrixfARB(@FFMNullable MemorySegment m);

    @FFMDefinition("void glLoadTransposeMatrixdARB(const GLdouble* m)")
    void LoadTransposeMatrixdARB(@FFMNullable MemorySegment m);

    @FFMDefinition("void glMultTransposeMatrixfARB(const GLfloat* m)")
    void MultTransposeMatrixfARB(@FFMNullable MemorySegment m);

    @FFMDefinition("void glMultTransposeMatrixdARB(const GLdouble* m)")
    void MultTransposeMatrixdARB(@FFMNullable MemorySegment m);

}
