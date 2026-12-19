// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_multitexture`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBMultitexture {
    public static final int GL_TEXTURE0_ARB = 0x84C0;
    public static final int GL_TEXTURE1_ARB = 0x84C1;
    public static final int GL_TEXTURE2_ARB = 0x84C2;
    public static final int GL_TEXTURE3_ARB = 0x84C3;
    public static final int GL_TEXTURE4_ARB = 0x84C4;
    public static final int GL_TEXTURE5_ARB = 0x84C5;
    public static final int GL_TEXTURE6_ARB = 0x84C6;
    public static final int GL_TEXTURE7_ARB = 0x84C7;
    public static final int GL_TEXTURE8_ARB = 0x84C8;
    public static final int GL_TEXTURE9_ARB = 0x84C9;
    public static final int GL_TEXTURE10_ARB = 0x84CA;
    public static final int GL_TEXTURE11_ARB = 0x84CB;
    public static final int GL_TEXTURE12_ARB = 0x84CC;
    public static final int GL_TEXTURE13_ARB = 0x84CD;
    public static final int GL_TEXTURE14_ARB = 0x84CE;
    public static final int GL_TEXTURE15_ARB = 0x84CF;
    public static final int GL_TEXTURE16_ARB = 0x84D0;
    public static final int GL_TEXTURE17_ARB = 0x84D1;
    public static final int GL_TEXTURE18_ARB = 0x84D2;
    public static final int GL_TEXTURE19_ARB = 0x84D3;
    public static final int GL_TEXTURE20_ARB = 0x84D4;
    public static final int GL_TEXTURE21_ARB = 0x84D5;
    public static final int GL_TEXTURE22_ARB = 0x84D6;
    public static final int GL_TEXTURE23_ARB = 0x84D7;
    public static final int GL_TEXTURE24_ARB = 0x84D8;
    public static final int GL_TEXTURE25_ARB = 0x84D9;
    public static final int GL_TEXTURE26_ARB = 0x84DA;
    public static final int GL_TEXTURE27_ARB = 0x84DB;
    public static final int GL_TEXTURE28_ARB = 0x84DC;
    public static final int GL_TEXTURE29_ARB = 0x84DD;
    public static final int GL_TEXTURE30_ARB = 0x84DE;
    public static final int GL_TEXTURE31_ARB = 0x84DF;
    public static final int GL_ACTIVE_TEXTURE_ARB = 0x84E0;
    public static final int GL_CLIENT_ACTIVE_TEXTURE_ARB = 0x84E1;
    public static final int GL_MAX_TEXTURE_UNITS_ARB = 0x84E2;

    @FFMDefinition("void glActiveTextureARB(GLenum texture)")
    void ActiveTextureARB(int texture);

    @FFMDefinition("void glClientActiveTextureARB(GLenum texture)")
    void ClientActiveTextureARB(int texture);

    @FFMDefinition("void glMultiTexCoord1dARB(GLenum target, GLdouble s)")
    void MultiTexCoord1dARB(int target, double s);

    @FFMDefinition("void glMultiTexCoord1dvARB(GLenum target, const GLdouble* v)")
    void MultiTexCoord1dvARB(int target, @FFMNullable MemorySegment v);

    @FFMDefinition("void glMultiTexCoord1fARB(GLenum target, GLfloat s)")
    void MultiTexCoord1fARB(int target, float s);

    @FFMDefinition("void glMultiTexCoord1fvARB(GLenum target, const GLfloat* v)")
    void MultiTexCoord1fvARB(int target, @FFMNullable MemorySegment v);

    @FFMDefinition("void glMultiTexCoord1iARB(GLenum target, GLint s)")
    void MultiTexCoord1iARB(int target, int s);

    @FFMDefinition("void glMultiTexCoord1ivARB(GLenum target, const GLint* v)")
    void MultiTexCoord1ivARB(int target, @FFMNullable MemorySegment v);

    @FFMDefinition("void glMultiTexCoord1sARB(GLenum target, GLshort s)")
    void MultiTexCoord1sARB(int target, short s);

    @FFMDefinition("void glMultiTexCoord1svARB(GLenum target, const GLshort* v)")
    void MultiTexCoord1svARB(int target, @FFMNullable MemorySegment v);

    @FFMDefinition("void glMultiTexCoord2dARB(GLenum target, GLdouble s, GLdouble t)")
    void MultiTexCoord2dARB(int target, double s, double t);

    @FFMDefinition("void glMultiTexCoord2dvARB(GLenum target, const GLdouble* v)")
    void MultiTexCoord2dvARB(int target, @FFMNullable MemorySegment v);

    @FFMDefinition("void glMultiTexCoord2fARB(GLenum target, GLfloat s, GLfloat t)")
    void MultiTexCoord2fARB(int target, float s, float t);

    @FFMDefinition("void glMultiTexCoord2fvARB(GLenum target, const GLfloat* v)")
    void MultiTexCoord2fvARB(int target, @FFMNullable MemorySegment v);

    @FFMDefinition("void glMultiTexCoord2iARB(GLenum target, GLint s, GLint t)")
    void MultiTexCoord2iARB(int target, int s, int t);

    @FFMDefinition("void glMultiTexCoord2ivARB(GLenum target, const GLint* v)")
    void MultiTexCoord2ivARB(int target, @FFMNullable MemorySegment v);

    @FFMDefinition("void glMultiTexCoord2sARB(GLenum target, GLshort s, GLshort t)")
    void MultiTexCoord2sARB(int target, short s, short t);

    @FFMDefinition("void glMultiTexCoord2svARB(GLenum target, const GLshort* v)")
    void MultiTexCoord2svARB(int target, @FFMNullable MemorySegment v);

    @FFMDefinition("void glMultiTexCoord3dARB(GLenum target, GLdouble s, GLdouble t, GLdouble r)")
    void MultiTexCoord3dARB(int target, double s, double t, double r);

    @FFMDefinition("void glMultiTexCoord3dvARB(GLenum target, const GLdouble* v)")
    void MultiTexCoord3dvARB(int target, @FFMNullable MemorySegment v);

    @FFMDefinition("void glMultiTexCoord3fARB(GLenum target, GLfloat s, GLfloat t, GLfloat r)")
    void MultiTexCoord3fARB(int target, float s, float t, float r);

    @FFMDefinition("void glMultiTexCoord3fvARB(GLenum target, const GLfloat* v)")
    void MultiTexCoord3fvARB(int target, @FFMNullable MemorySegment v);

    @FFMDefinition("void glMultiTexCoord3iARB(GLenum target, GLint s, GLint t, GLint r)")
    void MultiTexCoord3iARB(int target, int s, int t, int r);

    @FFMDefinition("void glMultiTexCoord3ivARB(GLenum target, const GLint* v)")
    void MultiTexCoord3ivARB(int target, @FFMNullable MemorySegment v);

    @FFMDefinition("void glMultiTexCoord3sARB(GLenum target, GLshort s, GLshort t, GLshort r)")
    void MultiTexCoord3sARB(int target, short s, short t, short r);

    @FFMDefinition("void glMultiTexCoord3svARB(GLenum target, const GLshort* v)")
    void MultiTexCoord3svARB(int target, @FFMNullable MemorySegment v);

    @FFMDefinition("void glMultiTexCoord4dARB(GLenum target, GLdouble s, GLdouble t, GLdouble r, GLdouble q)")
    void MultiTexCoord4dARB(int target, double s, double t, double r, double q);

    @FFMDefinition("void glMultiTexCoord4dvARB(GLenum target, const GLdouble* v)")
    void MultiTexCoord4dvARB(int target, @FFMNullable MemorySegment v);

    @FFMDefinition("void glMultiTexCoord4fARB(GLenum target, GLfloat s, GLfloat t, GLfloat r, GLfloat q)")
    void MultiTexCoord4fARB(int target, float s, float t, float r, float q);

    @FFMDefinition("void glMultiTexCoord4fvARB(GLenum target, const GLfloat* v)")
    void MultiTexCoord4fvARB(int target, @FFMNullable MemorySegment v);

    @FFMDefinition("void glMultiTexCoord4iARB(GLenum target, GLint s, GLint t, GLint r, GLint q)")
    void MultiTexCoord4iARB(int target, int s, int t, int r, int q);

    @FFMDefinition("void glMultiTexCoord4ivARB(GLenum target, const GLint* v)")
    void MultiTexCoord4ivARB(int target, @FFMNullable MemorySegment v);

    @FFMDefinition("void glMultiTexCoord4sARB(GLenum target, GLshort s, GLshort t, GLshort r, GLshort q)")
    void MultiTexCoord4sARB(int target, short s, short t, short r, short q);

    @FFMDefinition("void glMultiTexCoord4svARB(GLenum target, const GLshort* v)")
    void MultiTexCoord4svARB(int target, @FFMNullable MemorySegment v);

}
