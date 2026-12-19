// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_separate_shader_objects`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTSeparateShaderObjects {
    public static final int GL_ACTIVE_PROGRAM_EXT = 0x8B8D;

    @FFMDefinition("void glUseShaderProgramEXT(GLenum type, GLuint program)")
    void UseShaderProgramEXT(int type, int program);

    @FFMDefinition("void glActiveProgramEXT(GLuint program)")
    void ActiveProgramEXT(int program);

    @FFMDefinition("GLuint glCreateShaderProgramEXT(GLenum type, const GLchar* string)")
    int CreateShaderProgramEXT(int type, @FFMNullable MemorySegment string);

}
