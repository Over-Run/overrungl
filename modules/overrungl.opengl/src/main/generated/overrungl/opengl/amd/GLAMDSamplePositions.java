// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.amd;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_AMD_sample_positions`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLAMDSamplePositions {
    public static final int GL_SUBSAMPLE_DISTANCE_AMD = 0x883F;

    @FFMDefinition("void glSetMultisamplefvAMD(GLenum pname, GLuint index, const GLfloat* val)")
    void SetMultisamplefvAMD(int pname, int index, @FFMNullable MemorySegment val);

}
