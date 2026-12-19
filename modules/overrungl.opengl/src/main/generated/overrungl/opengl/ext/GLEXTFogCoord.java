// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_fog_coord`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTFogCoord {
    public static final int GL_FOG_COORDINATE_SOURCE_EXT = 0x8450;
    public static final int GL_FOG_COORDINATE_EXT = 0x8451;
    public static final int GL_FRAGMENT_DEPTH_EXT = 0x8452;
    public static final int GL_CURRENT_FOG_COORDINATE_EXT = 0x8453;
    public static final int GL_FOG_COORDINATE_ARRAY_TYPE_EXT = 0x8454;
    public static final int GL_FOG_COORDINATE_ARRAY_STRIDE_EXT = 0x8455;
    public static final int GL_FOG_COORDINATE_ARRAY_POINTER_EXT = 0x8456;
    public static final int GL_FOG_COORDINATE_ARRAY_EXT = 0x8457;

    @FFMDefinition("void glFogCoordfEXT(GLfloat coord)")
    void FogCoordfEXT(float coord);

    @FFMDefinition("void glFogCoordfvEXT(const GLfloat* coord)")
    void FogCoordfvEXT(@FFMNullable MemorySegment coord);

    @FFMDefinition("void glFogCoorddEXT(GLdouble coord)")
    void FogCoorddEXT(double coord);

    @FFMDefinition("void glFogCoorddvEXT(const GLdouble* coord)")
    void FogCoorddvEXT(@FFMNullable MemorySegment coord);

    @FFMDefinition("void glFogCoordPointerEXT(GLenum type, GLsizei stride, const void* pointer)")
    void FogCoordPointerEXT(int type, int stride, @FFMNullable MemorySegment pointer);

}
