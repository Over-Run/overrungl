// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_polygon_offset`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTPolygonOffset {
    public static final int GL_POLYGON_OFFSET_EXT = 0x8037;
    public static final int GL_POLYGON_OFFSET_FACTOR_EXT = 0x8038;
    public static final int GL_POLYGON_OFFSET_BIAS_EXT = 0x8039;

    @FFMDefinition("void glPolygonOffsetEXT(GLfloat factor, GLfloat bias)")
    void PolygonOffsetEXT(float factor, float bias);

}
