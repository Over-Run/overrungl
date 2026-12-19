// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_occlusion_query`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBOcclusionQuery {
    public static final int GL_QUERY_COUNTER_BITS_ARB = 0x8864;
    public static final int GL_CURRENT_QUERY_ARB = 0x8865;
    public static final int GL_QUERY_RESULT_ARB = 0x8866;
    public static final int GL_QUERY_RESULT_AVAILABLE_ARB = 0x8867;
    public static final int GL_SAMPLES_PASSED_ARB = 0x8914;

    @FFMDefinition("void glGenQueriesARB(GLsizei n, GLuint* ids)")
    void GenQueriesARB(int n, @FFMNullable MemorySegment ids);

    @FFMDefinition("void glDeleteQueriesARB(GLsizei n, const GLuint* ids)")
    void DeleteQueriesARB(int n, @FFMNullable MemorySegment ids);

    @FFMDefinition("GLboolean glIsQueryARB(GLuint id)")
    boolean IsQueryARB(int id);

    @FFMDefinition("void glBeginQueryARB(GLenum target, GLuint id)")
    void BeginQueryARB(int target, int id);

    @FFMDefinition("void glEndQueryARB(GLenum target)")
    void EndQueryARB(int target);

    @FFMDefinition("void glGetQueryivARB(GLenum target, GLenum pname, GLint* params)")
    void GetQueryivARB(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetQueryObjectivARB(GLuint id, GLenum pname, GLint* params)")
    void GetQueryObjectivARB(int id, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetQueryObjectuivARB(GLuint id, GLenum pname, GLuint* params)")
    void GetQueryObjectuivARB(int id, int pname, @FFMNullable MemorySegment params);

}
