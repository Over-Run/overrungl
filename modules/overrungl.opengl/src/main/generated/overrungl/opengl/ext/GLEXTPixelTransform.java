// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_pixel_transform`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTPixelTransform {
    public static final int GL_PIXEL_TRANSFORM_2D_EXT = 0x8330;
    public static final int GL_PIXEL_MAG_FILTER_EXT = 0x8331;
    public static final int GL_PIXEL_MIN_FILTER_EXT = 0x8332;
    public static final int GL_PIXEL_CUBIC_WEIGHT_EXT = 0x8333;
    public static final int GL_CUBIC_EXT = 0x8334;
    public static final int GL_AVERAGE_EXT = 0x8335;
    public static final int GL_PIXEL_TRANSFORM_2D_STACK_DEPTH_EXT = 0x8336;
    public static final int GL_MAX_PIXEL_TRANSFORM_2D_STACK_DEPTH_EXT = 0x8337;
    public static final int GL_PIXEL_TRANSFORM_2D_MATRIX_EXT = 0x8338;

    @FFMDefinition("void glPixelTransformParameteriEXT(GLenum target, GLenum pname, GLint param)")
    void PixelTransformParameteriEXT(int target, int pname, int param);

    @FFMDefinition("void glPixelTransformParameterfEXT(GLenum target, GLenum pname, GLfloat param)")
    void PixelTransformParameterfEXT(int target, int pname, float param);

    @FFMDefinition("void glPixelTransformParameterivEXT(GLenum target, GLenum pname, const GLint* params)")
    void PixelTransformParameterivEXT(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glPixelTransformParameterfvEXT(GLenum target, GLenum pname, const GLfloat* params)")
    void PixelTransformParameterfvEXT(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetPixelTransformParameterivEXT(GLenum target, GLenum pname, GLint* params)")
    void GetPixelTransformParameterivEXT(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetPixelTransformParameterfvEXT(GLenum target, GLenum pname, GLfloat* params)")
    void GetPixelTransformParameterfvEXT(int target, int pname, @FFMNullable MemorySegment params);

}
