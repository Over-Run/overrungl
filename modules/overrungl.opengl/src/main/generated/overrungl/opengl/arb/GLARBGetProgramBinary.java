// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_get_program_binary`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBGetProgramBinary {
    public static final int GL_PROGRAM_BINARY_RETRIEVABLE_HINT = 0x8257;
    public static final int GL_PROGRAM_BINARY_LENGTH = 0x8741;
    public static final int GL_NUM_PROGRAM_BINARY_FORMATS = 0x87FE;
    public static final int GL_PROGRAM_BINARY_FORMATS = 0x87FF;

    @FFMDefinition("void glGetProgramBinary(GLuint program, GLsizei bufSize, GLsizei* length, GLenum* binaryFormat, void* binary)")
    void GetProgramBinary(int program, int bufSize, @FFMNullable MemorySegment length, @FFMNullable MemorySegment binaryFormat, @FFMNullable MemorySegment binary);

    @FFMDefinition("void glProgramBinary(GLuint program, GLenum binaryFormat, const void* binary, GLsizei length)")
    void ProgramBinary(int program, int binaryFormat, @FFMNullable MemorySegment binary, int length);

    @FFMDefinition("void glProgramParameteri(GLuint program, GLenum pname, GLint value)")
    void ProgramParameteri(int program, int pname, int value);

}
