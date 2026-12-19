// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_bindable_uniform`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTBindableUniform {
    public static final int GL_MAX_VERTEX_BINDABLE_UNIFORMS_EXT = 0x8DE2;
    public static final int GL_MAX_FRAGMENT_BINDABLE_UNIFORMS_EXT = 0x8DE3;
    public static final int GL_MAX_GEOMETRY_BINDABLE_UNIFORMS_EXT = 0x8DE4;
    public static final int GL_MAX_BINDABLE_UNIFORM_SIZE_EXT = 0x8DED;
    public static final int GL_UNIFORM_BUFFER_EXT = 0x8DEE;
    public static final int GL_UNIFORM_BUFFER_BINDING_EXT = 0x8DEF;

    @FFMDefinition("void glUniformBufferEXT(GLuint program, GLint location, GLuint buffer)")
    void UniformBufferEXT(int program, int location, int buffer);

    @FFMDefinition("GLint glGetUniformBufferSizeEXT(GLuint program, GLint location)")
    int GetUniformBufferSizeEXT(int program, int location);

    @FFMDefinition("GLintptr glGetUniformOffsetEXT(GLuint program, GLint location)")
    long GetUniformOffsetEXT(int program, int location);

}
