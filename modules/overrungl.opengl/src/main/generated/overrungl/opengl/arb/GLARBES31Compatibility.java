// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_ES3_1_compatibility`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBES31Compatibility {
    public static final int GL_BACK = 0x0405;

    @FFMDefinition("void glMemoryBarrierByRegion(GLbitfield barriers)")
    void MemoryBarrierByRegion(int barriers);

}
