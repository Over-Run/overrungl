// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_coordinate_frame`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTCoordinateFrame {
    public static final int GL_TANGENT_ARRAY_EXT = 0x8439;
    public static final int GL_BINORMAL_ARRAY_EXT = 0x843A;
    public static final int GL_CURRENT_TANGENT_EXT = 0x843B;
    public static final int GL_CURRENT_BINORMAL_EXT = 0x843C;
    public static final int GL_TANGENT_ARRAY_TYPE_EXT = 0x843E;
    public static final int GL_TANGENT_ARRAY_STRIDE_EXT = 0x843F;
    public static final int GL_BINORMAL_ARRAY_TYPE_EXT = 0x8440;
    public static final int GL_BINORMAL_ARRAY_STRIDE_EXT = 0x8441;
    public static final int GL_TANGENT_ARRAY_POINTER_EXT = 0x8442;
    public static final int GL_BINORMAL_ARRAY_POINTER_EXT = 0x8443;
    public static final int GL_MAP1_TANGENT_EXT = 0x8444;
    public static final int GL_MAP2_TANGENT_EXT = 0x8445;
    public static final int GL_MAP1_BINORMAL_EXT = 0x8446;
    public static final int GL_MAP2_BINORMAL_EXT = 0x8447;

    @FFMDefinition("void glTangent3bEXT(GLbyte tx, GLbyte ty, GLbyte tz)")
    void Tangent3bEXT(byte tx, byte ty, byte tz);

    @FFMDefinition("void glTangent3bvEXT(const GLbyte* v)")
    void Tangent3bvEXT(@FFMNullable MemorySegment v);

    @FFMDefinition("void glTangent3dEXT(GLdouble tx, GLdouble ty, GLdouble tz)")
    void Tangent3dEXT(double tx, double ty, double tz);

    @FFMDefinition("void glTangent3dvEXT(const GLdouble* v)")
    void Tangent3dvEXT(@FFMNullable MemorySegment v);

    @FFMDefinition("void glTangent3fEXT(GLfloat tx, GLfloat ty, GLfloat tz)")
    void Tangent3fEXT(float tx, float ty, float tz);

    @FFMDefinition("void glTangent3fvEXT(const GLfloat* v)")
    void Tangent3fvEXT(@FFMNullable MemorySegment v);

    @FFMDefinition("void glTangent3iEXT(GLint tx, GLint ty, GLint tz)")
    void Tangent3iEXT(int tx, int ty, int tz);

    @FFMDefinition("void glTangent3ivEXT(const GLint* v)")
    void Tangent3ivEXT(@FFMNullable MemorySegment v);

    @FFMDefinition("void glTangent3sEXT(GLshort tx, GLshort ty, GLshort tz)")
    void Tangent3sEXT(short tx, short ty, short tz);

    @FFMDefinition("void glTangent3svEXT(const GLshort* v)")
    void Tangent3svEXT(@FFMNullable MemorySegment v);

    @FFMDefinition("void glBinormal3bEXT(GLbyte bx, GLbyte by, GLbyte bz)")
    void Binormal3bEXT(byte bx, byte by, byte bz);

    @FFMDefinition("void glBinormal3bvEXT(const GLbyte* v)")
    void Binormal3bvEXT(@FFMNullable MemorySegment v);

    @FFMDefinition("void glBinormal3dEXT(GLdouble bx, GLdouble by, GLdouble bz)")
    void Binormal3dEXT(double bx, double by, double bz);

    @FFMDefinition("void glBinormal3dvEXT(const GLdouble* v)")
    void Binormal3dvEXT(@FFMNullable MemorySegment v);

    @FFMDefinition("void glBinormal3fEXT(GLfloat bx, GLfloat by, GLfloat bz)")
    void Binormal3fEXT(float bx, float by, float bz);

    @FFMDefinition("void glBinormal3fvEXT(const GLfloat* v)")
    void Binormal3fvEXT(@FFMNullable MemorySegment v);

    @FFMDefinition("void glBinormal3iEXT(GLint bx, GLint by, GLint bz)")
    void Binormal3iEXT(int bx, int by, int bz);

    @FFMDefinition("void glBinormal3ivEXT(const GLint* v)")
    void Binormal3ivEXT(@FFMNullable MemorySegment v);

    @FFMDefinition("void glBinormal3sEXT(GLshort bx, GLshort by, GLshort bz)")
    void Binormal3sEXT(short bx, short by, short bz);

    @FFMDefinition("void glBinormal3svEXT(const GLshort* v)")
    void Binormal3svEXT(@FFMNullable MemorySegment v);

    @FFMDefinition("void glTangentPointerEXT(GLenum type, GLsizei stride, const void* pointer)")
    void TangentPointerEXT(int type, int stride, @FFMNullable MemorySegment pointer);

    @FFMDefinition("void glBinormalPointerEXT(GLenum type, GLsizei stride, const void* pointer)")
    void BinormalPointerEXT(int type, int stride, @FFMNullable MemorySegment pointer);

}
