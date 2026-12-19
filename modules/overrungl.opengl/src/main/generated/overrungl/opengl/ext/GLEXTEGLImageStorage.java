// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_EGL_image_storage`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTEGLImageStorage {

    @FFMDefinition("void glEGLImageTargetTexStorageEXT(GLenum target, GLeglImageOES image, const GLint* attrib_list)")
    void EGLImageTargetTexStorageEXT(int target, @FFMNullable MemorySegment image, @FFMNullable MemorySegment attrib_list);

    @FFMDefinition("void glEGLImageTargetTextureStorageEXT(GLuint texture, GLeglImageOES image, const GLint* attrib_list)")
    void EGLImageTargetTextureStorageEXT(int texture, @FFMNullable MemorySegment image, @FFMNullable MemorySegment attrib_list);

}
