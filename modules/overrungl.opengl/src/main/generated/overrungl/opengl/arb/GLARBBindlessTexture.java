// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_bindless_texture`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBBindlessTexture {
    public static final int GL_UNSIGNED_INT64_ARB = 0x140F;

    @FFMDefinition("GLuint64 glGetTextureHandleARB(GLuint texture)")
    long GetTextureHandleARB(int texture);

    @FFMDefinition("GLuint64 glGetTextureSamplerHandleARB(GLuint texture, GLuint sampler)")
    long GetTextureSamplerHandleARB(int texture, int sampler);

    @FFMDefinition("void glMakeTextureHandleResidentARB(GLuint64 handle)")
    void MakeTextureHandleResidentARB(long handle);

    @FFMDefinition("void glMakeTextureHandleNonResidentARB(GLuint64 handle)")
    void MakeTextureHandleNonResidentARB(long handle);

    @FFMDefinition("GLuint64 glGetImageHandleARB(GLuint texture, GLint level, GLboolean layered, GLint layer, GLenum format)")
    long GetImageHandleARB(int texture, int level, boolean layered, int layer, int format);

    @FFMDefinition("void glMakeImageHandleResidentARB(GLuint64 handle, GLenum access)")
    void MakeImageHandleResidentARB(long handle, int access);

    @FFMDefinition("void glMakeImageHandleNonResidentARB(GLuint64 handle)")
    void MakeImageHandleNonResidentARB(long handle);

    @FFMDefinition("void glUniformHandleui64ARB(GLint location, GLuint64 value)")
    void UniformHandleui64ARB(int location, long value);

    @FFMDefinition("void glUniformHandleui64vARB(GLint location, GLsizei count, const GLuint64* value)")
    void UniformHandleui64vARB(int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformHandleui64ARB(GLuint program, GLint location, GLuint64 value)")
    void ProgramUniformHandleui64ARB(int program, int location, long value);

    @FFMDefinition("void glProgramUniformHandleui64vARB(GLuint program, GLint location, GLsizei count, const GLuint64* values)")
    void ProgramUniformHandleui64vARB(int program, int location, int count, @FFMNullable MemorySegment values);

    @FFMDefinition("GLboolean glIsTextureHandleResidentARB(GLuint64 handle)")
    boolean IsTextureHandleResidentARB(long handle);

    @FFMDefinition("GLboolean glIsImageHandleResidentARB(GLuint64 handle)")
    boolean IsImageHandleResidentARB(long handle);

    @FFMDefinition("void glVertexAttribL1ui64ARB(GLuint index, GLuint64EXT x)")
    void VertexAttribL1ui64ARB(int index, long x);

    @FFMDefinition("void glVertexAttribL1ui64vARB(GLuint index, const GLuint64EXT* v)")
    void VertexAttribL1ui64vARB(int index, @FFMNullable MemorySegment v);

    @FFMDefinition("void glGetVertexAttribLui64vARB(GLuint index, GLenum pname, GLuint64EXT* params)")
    void GetVertexAttribLui64vARB(int index, int pname, @FFMNullable MemorySegment params);

}
