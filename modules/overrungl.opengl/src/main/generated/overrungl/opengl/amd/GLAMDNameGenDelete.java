// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.amd;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_AMD_name_gen_delete`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLAMDNameGenDelete {
    public static final int GL_DATA_BUFFER_AMD = 0x9151;
    public static final int GL_PERFORMANCE_MONITOR_AMD = 0x9152;
    public static final int GL_QUERY_OBJECT_AMD = 0x9153;
    public static final int GL_VERTEX_ARRAY_OBJECT_AMD = 0x9154;
    public static final int GL_SAMPLER_OBJECT_AMD = 0x9155;

    @FFMDefinition("void glGenNamesAMD(GLenum identifier, GLuint num, GLuint* names)")
    void GenNamesAMD(int identifier, int num, @FFMNullable MemorySegment names);

    @FFMDefinition("void glDeleteNamesAMD(GLenum identifier, GLuint num, const GLuint* names)")
    void DeleteNamesAMD(int identifier, int num, @FFMNullable MemorySegment names);

    @FFMDefinition("GLboolean glIsNameAMD(GLenum identifier, GLuint name)")
    boolean IsNameAMD(int identifier, int name);

}
