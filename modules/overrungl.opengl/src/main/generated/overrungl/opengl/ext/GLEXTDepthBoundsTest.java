// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_depth_bounds_test`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTDepthBoundsTest {
    public static final int GL_DEPTH_BOUNDS_TEST_EXT = 0x8890;
    public static final int GL_DEPTH_BOUNDS_EXT = 0x8891;

    @FFMDefinition("void glDepthBoundsEXT(GLclampd zmin, GLclampd zmax)")
    void DepthBoundsEXT(double zmin, double zmax);

}
