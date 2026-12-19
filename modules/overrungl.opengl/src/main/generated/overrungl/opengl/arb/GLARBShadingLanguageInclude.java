// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_shading_language_include`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBShadingLanguageInclude {
    public static final int GL_SHADER_INCLUDE_ARB = 0x8DAE;
    public static final int GL_NAMED_STRING_LENGTH_ARB = 0x8DE9;
    public static final int GL_NAMED_STRING_TYPE_ARB = 0x8DEA;

    @FFMDefinition("void glNamedStringARB(GLenum type, GLint namelen, const GLchar* name, GLint stringlen, const GLchar* string)")
    void NamedStringARB(int type, int namelen, @FFMNullable MemorySegment name, int stringlen, @FFMNullable MemorySegment string);

    @FFMDefinition("void glDeleteNamedStringARB(GLint namelen, const GLchar* name)")
    void DeleteNamedStringARB(int namelen, @FFMNullable MemorySegment name);

    @FFMDefinition("void glCompileShaderIncludeARB(GLuint shader, GLsizei count, const GLchar* const * path, const GLint* length)")
    void CompileShaderIncludeARB(int shader, int count, @FFMNullable MemorySegment path, @FFMNullable MemorySegment length);

    @FFMDefinition("GLboolean glIsNamedStringARB(GLint namelen, const GLchar* name)")
    boolean IsNamedStringARB(int namelen, @FFMNullable MemorySegment name);

    @FFMDefinition("void glGetNamedStringARB(GLint namelen, const GLchar* name, GLsizei bufSize, GLint* stringlen, GLchar* string)")
    void GetNamedStringARB(int namelen, @FFMNullable MemorySegment name, int bufSize, @FFMNullable MemorySegment stringlen, @FFMNullable MemorySegment string);

    @FFMDefinition("void glGetNamedStringivARB(GLint namelen, const GLchar* name, GLenum pname, GLint* params)")
    void GetNamedStringivARB(int namelen, @FFMNullable MemorySegment name, int pname, @FFMNullable MemorySegment params);

}
