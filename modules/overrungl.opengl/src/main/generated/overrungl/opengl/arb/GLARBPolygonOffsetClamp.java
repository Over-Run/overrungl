// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_polygon_offset_clamp`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBPolygonOffsetClamp {
    public static final int GL_POLYGON_OFFSET_CLAMP = 0x8E1B;

    @FFMDefinition("void glPolygonOffsetClamp(GLfloat factor, GLfloat units, GLfloat clamp)")
    void PolygonOffsetClamp(float factor, float units, float clamp);

}
