// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_cull_vertex`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTCullVertex {
    public static final int GL_CULL_VERTEX_EXT = 0x81AA;
    public static final int GL_CULL_VERTEX_EYE_POSITION_EXT = 0x81AB;
    public static final int GL_CULL_VERTEX_OBJECT_POSITION_EXT = 0x81AC;

    @FFMDefinition("void glCullParameterdvEXT(GLenum pname, GLdouble* params)")
    void CullParameterdvEXT(int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glCullParameterfvEXT(GLenum pname, GLfloat* params)")
    void CullParameterfvEXT(int pname, @FFMNullable MemorySegment params);

}
