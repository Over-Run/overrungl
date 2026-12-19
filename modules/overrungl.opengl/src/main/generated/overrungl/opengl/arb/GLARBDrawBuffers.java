// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_draw_buffers`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBDrawBuffers {
    public static final int GL_MAX_DRAW_BUFFERS_ARB = 0x8824;
    public static final int GL_DRAW_BUFFER0_ARB = 0x8825;
    public static final int GL_DRAW_BUFFER1_ARB = 0x8826;
    public static final int GL_DRAW_BUFFER2_ARB = 0x8827;
    public static final int GL_DRAW_BUFFER3_ARB = 0x8828;
    public static final int GL_DRAW_BUFFER4_ARB = 0x8829;
    public static final int GL_DRAW_BUFFER5_ARB = 0x882A;
    public static final int GL_DRAW_BUFFER6_ARB = 0x882B;
    public static final int GL_DRAW_BUFFER7_ARB = 0x882C;
    public static final int GL_DRAW_BUFFER8_ARB = 0x882D;
    public static final int GL_DRAW_BUFFER9_ARB = 0x882E;
    public static final int GL_DRAW_BUFFER10_ARB = 0x882F;
    public static final int GL_DRAW_BUFFER11_ARB = 0x8830;
    public static final int GL_DRAW_BUFFER12_ARB = 0x8831;
    public static final int GL_DRAW_BUFFER13_ARB = 0x8832;
    public static final int GL_DRAW_BUFFER14_ARB = 0x8833;
    public static final int GL_DRAW_BUFFER15_ARB = 0x8834;

    @FFMDefinition("void glDrawBuffersARB(GLsizei n, const GLenum* bufs)")
    void DrawBuffersARB(int n, @FFMNullable MemorySegment bufs);

}
