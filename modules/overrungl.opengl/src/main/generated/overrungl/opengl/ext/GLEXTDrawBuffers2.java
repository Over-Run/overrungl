// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_draw_buffers2`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTDrawBuffers2 {

    @FFMDefinition("void glColorMaskIndexedEXT(GLuint index, GLboolean r, GLboolean g, GLboolean b, GLboolean a)")
    void ColorMaskIndexedEXT(int index, boolean r, boolean g, boolean b, boolean a);

    @FFMDefinition("void glGetBooleanIndexedvEXT(GLenum target, GLuint index, GLboolean* data)")
    void GetBooleanIndexedvEXT(int target, int index, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetIntegerIndexedvEXT(GLenum target, GLuint index, GLint* data)")
    void GetIntegerIndexedvEXT(int target, int index, @FFMNullable MemorySegment data);

    @FFMDefinition("void glEnableIndexedEXT(GLenum target, GLuint index)")
    void EnableIndexedEXT(int target, int index);

    @FFMDefinition("void glDisableIndexedEXT(GLenum target, GLuint index)")
    void DisableIndexedEXT(int target, int index);

    @FFMDefinition("GLboolean glIsEnabledIndexedEXT(GLenum target, GLuint index)")
    boolean IsEnabledIndexedEXT(int target, int index);

}
