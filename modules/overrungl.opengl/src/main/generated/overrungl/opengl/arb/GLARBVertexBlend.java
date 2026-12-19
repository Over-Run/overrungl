// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_vertex_blend`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBVertexBlend {
    public static final int GL_MAX_VERTEX_UNITS_ARB = 0x86A4;
    public static final int GL_ACTIVE_VERTEX_UNITS_ARB = 0x86A5;
    public static final int GL_WEIGHT_SUM_UNITY_ARB = 0x86A6;
    public static final int GL_VERTEX_BLEND_ARB = 0x86A7;
    public static final int GL_CURRENT_WEIGHT_ARB = 0x86A8;
    public static final int GL_WEIGHT_ARRAY_TYPE_ARB = 0x86A9;
    public static final int GL_WEIGHT_ARRAY_STRIDE_ARB = 0x86AA;
    public static final int GL_WEIGHT_ARRAY_SIZE_ARB = 0x86AB;
    public static final int GL_WEIGHT_ARRAY_POINTER_ARB = 0x86AC;
    public static final int GL_WEIGHT_ARRAY_ARB = 0x86AD;
    public static final int GL_MODELVIEW0_ARB = 0x1700;
    public static final int GL_MODELVIEW1_ARB = 0x850A;
    public static final int GL_MODELVIEW2_ARB = 0x8722;
    public static final int GL_MODELVIEW3_ARB = 0x8723;
    public static final int GL_MODELVIEW4_ARB = 0x8724;
    public static final int GL_MODELVIEW5_ARB = 0x8725;
    public static final int GL_MODELVIEW6_ARB = 0x8726;
    public static final int GL_MODELVIEW7_ARB = 0x8727;
    public static final int GL_MODELVIEW8_ARB = 0x8728;
    public static final int GL_MODELVIEW9_ARB = 0x8729;
    public static final int GL_MODELVIEW10_ARB = 0x872A;
    public static final int GL_MODELVIEW11_ARB = 0x872B;
    public static final int GL_MODELVIEW12_ARB = 0x872C;
    public static final int GL_MODELVIEW13_ARB = 0x872D;
    public static final int GL_MODELVIEW14_ARB = 0x872E;
    public static final int GL_MODELVIEW15_ARB = 0x872F;
    public static final int GL_MODELVIEW16_ARB = 0x8730;
    public static final int GL_MODELVIEW17_ARB = 0x8731;
    public static final int GL_MODELVIEW18_ARB = 0x8732;
    public static final int GL_MODELVIEW19_ARB = 0x8733;
    public static final int GL_MODELVIEW20_ARB = 0x8734;
    public static final int GL_MODELVIEW21_ARB = 0x8735;
    public static final int GL_MODELVIEW22_ARB = 0x8736;
    public static final int GL_MODELVIEW23_ARB = 0x8737;
    public static final int GL_MODELVIEW24_ARB = 0x8738;
    public static final int GL_MODELVIEW25_ARB = 0x8739;
    public static final int GL_MODELVIEW26_ARB = 0x873A;
    public static final int GL_MODELVIEW27_ARB = 0x873B;
    public static final int GL_MODELVIEW28_ARB = 0x873C;
    public static final int GL_MODELVIEW29_ARB = 0x873D;
    public static final int GL_MODELVIEW30_ARB = 0x873E;
    public static final int GL_MODELVIEW31_ARB = 0x873F;

    @FFMDefinition("void glWeightbvARB(GLint size, const GLbyte* weights)")
    void WeightbvARB(int size, @FFMNullable MemorySegment weights);

    @FFMDefinition("void glWeightsvARB(GLint size, const GLshort* weights)")
    void WeightsvARB(int size, @FFMNullable MemorySegment weights);

    @FFMDefinition("void glWeightivARB(GLint size, const GLint* weights)")
    void WeightivARB(int size, @FFMNullable MemorySegment weights);

    @FFMDefinition("void glWeightfvARB(GLint size, const GLfloat* weights)")
    void WeightfvARB(int size, @FFMNullable MemorySegment weights);

    @FFMDefinition("void glWeightdvARB(GLint size, const GLdouble* weights)")
    void WeightdvARB(int size, @FFMNullable MemorySegment weights);

    @FFMDefinition("void glWeightubvARB(GLint size, const GLubyte* weights)")
    void WeightubvARB(int size, @FFMNullable MemorySegment weights);

    @FFMDefinition("void glWeightusvARB(GLint size, const GLushort* weights)")
    void WeightusvARB(int size, @FFMNullable MemorySegment weights);

    @FFMDefinition("void glWeightuivARB(GLint size, const GLuint* weights)")
    void WeightuivARB(int size, @FFMNullable MemorySegment weights);

    @FFMDefinition("void glWeightPointerARB(GLint size, GLenum type, GLsizei stride, const void* pointer)")
    void WeightPointerARB(int size, int type, int stride, @FFMNullable MemorySegment pointer);

    @FFMDefinition("void glVertexBlendARB(GLint count)")
    void VertexBlendARB(int count);

}
