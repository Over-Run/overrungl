// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_secondary_color`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTSecondaryColor {
    public static final int GL_COLOR_SUM_EXT = 0x8458;
    public static final int GL_CURRENT_SECONDARY_COLOR_EXT = 0x8459;
    public static final int GL_SECONDARY_COLOR_ARRAY_SIZE_EXT = 0x845A;
    public static final int GL_SECONDARY_COLOR_ARRAY_TYPE_EXT = 0x845B;
    public static final int GL_SECONDARY_COLOR_ARRAY_STRIDE_EXT = 0x845C;
    public static final int GL_SECONDARY_COLOR_ARRAY_POINTER_EXT = 0x845D;
    public static final int GL_SECONDARY_COLOR_ARRAY_EXT = 0x845E;

    @FFMDefinition("void glSecondaryColor3bEXT(GLbyte red, GLbyte green, GLbyte blue)")
    void SecondaryColor3bEXT(byte red, byte green, byte blue);

    @FFMDefinition("void glSecondaryColor3bvEXT(const GLbyte* v)")
    void SecondaryColor3bvEXT(@FFMNullable MemorySegment v);

    @FFMDefinition("void glSecondaryColor3dEXT(GLdouble red, GLdouble green, GLdouble blue)")
    void SecondaryColor3dEXT(double red, double green, double blue);

    @FFMDefinition("void glSecondaryColor3dvEXT(const GLdouble* v)")
    void SecondaryColor3dvEXT(@FFMNullable MemorySegment v);

    @FFMDefinition("void glSecondaryColor3fEXT(GLfloat red, GLfloat green, GLfloat blue)")
    void SecondaryColor3fEXT(float red, float green, float blue);

    @FFMDefinition("void glSecondaryColor3fvEXT(const GLfloat* v)")
    void SecondaryColor3fvEXT(@FFMNullable MemorySegment v);

    @FFMDefinition("void glSecondaryColor3iEXT(GLint red, GLint green, GLint blue)")
    void SecondaryColor3iEXT(int red, int green, int blue);

    @FFMDefinition("void glSecondaryColor3ivEXT(const GLint* v)")
    void SecondaryColor3ivEXT(@FFMNullable MemorySegment v);

    @FFMDefinition("void glSecondaryColor3sEXT(GLshort red, GLshort green, GLshort blue)")
    void SecondaryColor3sEXT(short red, short green, short blue);

    @FFMDefinition("void glSecondaryColor3svEXT(const GLshort* v)")
    void SecondaryColor3svEXT(@FFMNullable MemorySegment v);

    @FFMDefinition("void glSecondaryColor3ubEXT(GLubyte red, GLubyte green, GLubyte blue)")
    void SecondaryColor3ubEXT(byte red, byte green, byte blue);

    @FFMDefinition("void glSecondaryColor3ubvEXT(const GLubyte* v)")
    void SecondaryColor3ubvEXT(@FFMNullable MemorySegment v);

    @FFMDefinition("void glSecondaryColor3uiEXT(GLuint red, GLuint green, GLuint blue)")
    void SecondaryColor3uiEXT(int red, int green, int blue);

    @FFMDefinition("void glSecondaryColor3uivEXT(const GLuint* v)")
    void SecondaryColor3uivEXT(@FFMNullable MemorySegment v);

    @FFMDefinition("void glSecondaryColor3usEXT(GLushort red, GLushort green, GLushort blue)")
    void SecondaryColor3usEXT(short red, short green, short blue);

    @FFMDefinition("void glSecondaryColor3usvEXT(const GLushort* v)")
    void SecondaryColor3usvEXT(@FFMNullable MemorySegment v);

    @FFMDefinition("void glSecondaryColorPointerEXT(GLint size, GLenum type, GLsizei stride, const void* pointer)")
    void SecondaryColorPointerEXT(int size, int type, int stride, @FFMNullable MemorySegment pointer);

}
