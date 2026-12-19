// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_matrix_palette`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBMatrixPalette {
    public static final int GL_MATRIX_PALETTE_ARB = 0x8840;
    public static final int GL_MAX_MATRIX_PALETTE_STACK_DEPTH_ARB = 0x8841;
    public static final int GL_MAX_PALETTE_MATRICES_ARB = 0x8842;
    public static final int GL_CURRENT_PALETTE_MATRIX_ARB = 0x8843;
    public static final int GL_MATRIX_INDEX_ARRAY_ARB = 0x8844;
    public static final int GL_CURRENT_MATRIX_INDEX_ARB = 0x8845;
    public static final int GL_MATRIX_INDEX_ARRAY_SIZE_ARB = 0x8846;
    public static final int GL_MATRIX_INDEX_ARRAY_TYPE_ARB = 0x8847;
    public static final int GL_MATRIX_INDEX_ARRAY_STRIDE_ARB = 0x8848;
    public static final int GL_MATRIX_INDEX_ARRAY_POINTER_ARB = 0x8849;

    @FFMDefinition("void glCurrentPaletteMatrixARB(GLint index)")
    void CurrentPaletteMatrixARB(int index);

    @FFMDefinition("void glMatrixIndexubvARB(GLint size, const GLubyte* indices)")
    void MatrixIndexubvARB(int size, @FFMNullable MemorySegment indices);

    @FFMDefinition("void glMatrixIndexusvARB(GLint size, const GLushort* indices)")
    void MatrixIndexusvARB(int size, @FFMNullable MemorySegment indices);

    @FFMDefinition("void glMatrixIndexuivARB(GLint size, const GLuint* indices)")
    void MatrixIndexuivARB(int size, @FFMNullable MemorySegment indices);

    @FFMDefinition("void glMatrixIndexPointerARB(GLint size, GLenum type, GLsizei stride, const void* pointer)")
    void MatrixIndexPointerARB(int size, int type, int stride, @FFMNullable MemorySegment pointer);

}
