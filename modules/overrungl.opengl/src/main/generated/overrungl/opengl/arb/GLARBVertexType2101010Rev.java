// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.arb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_ARB_vertex_type_2_10_10_10_rev`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLARBVertexType2101010Rev {
    public static final int GL_UNSIGNED_INT_2_10_10_10_REV = 0x8368;
    public static final int GL_INT_2_10_10_10_REV = 0x8D9F;

    @FFMDefinition("void glVertexAttribP1ui(GLuint index, GLenum type, GLboolean normalized, GLuint value)")
    void VertexAttribP1ui(int index, int type, boolean normalized, int value);

    @FFMDefinition("void glVertexAttribP1uiv(GLuint index, GLenum type, GLboolean normalized, const GLuint* value)")
    void VertexAttribP1uiv(int index, int type, boolean normalized, @FFMNullable MemorySegment value);

    @FFMDefinition("void glVertexAttribP2ui(GLuint index, GLenum type, GLboolean normalized, GLuint value)")
    void VertexAttribP2ui(int index, int type, boolean normalized, int value);

    @FFMDefinition("void glVertexAttribP2uiv(GLuint index, GLenum type, GLboolean normalized, const GLuint* value)")
    void VertexAttribP2uiv(int index, int type, boolean normalized, @FFMNullable MemorySegment value);

    @FFMDefinition("void glVertexAttribP3ui(GLuint index, GLenum type, GLboolean normalized, GLuint value)")
    void VertexAttribP3ui(int index, int type, boolean normalized, int value);

    @FFMDefinition("void glVertexAttribP3uiv(GLuint index, GLenum type, GLboolean normalized, const GLuint* value)")
    void VertexAttribP3uiv(int index, int type, boolean normalized, @FFMNullable MemorySegment value);

    @FFMDefinition("void glVertexAttribP4ui(GLuint index, GLenum type, GLboolean normalized, GLuint value)")
    void VertexAttribP4ui(int index, int type, boolean normalized, int value);

    @FFMDefinition("void glVertexAttribP4uiv(GLuint index, GLenum type, GLboolean normalized, const GLuint* value)")
    void VertexAttribP4uiv(int index, int type, boolean normalized, @FFMNullable MemorySegment value);

    @FFMDefinition("void glVertexP2ui(GLenum type, GLuint value)")
    void VertexP2ui(int type, int value);

    @FFMDefinition("void glVertexP2uiv(GLenum type, const GLuint* value)")
    void VertexP2uiv(int type, @FFMNullable MemorySegment value);

    @FFMDefinition("void glVertexP3ui(GLenum type, GLuint value)")
    void VertexP3ui(int type, int value);

    @FFMDefinition("void glVertexP3uiv(GLenum type, const GLuint* value)")
    void VertexP3uiv(int type, @FFMNullable MemorySegment value);

    @FFMDefinition("void glVertexP4ui(GLenum type, GLuint value)")
    void VertexP4ui(int type, int value);

    @FFMDefinition("void glVertexP4uiv(GLenum type, const GLuint* value)")
    void VertexP4uiv(int type, @FFMNullable MemorySegment value);

    @FFMDefinition("void glTexCoordP1ui(GLenum type, GLuint coords)")
    void TexCoordP1ui(int type, int coords);

    @FFMDefinition("void glTexCoordP1uiv(GLenum type, const GLuint* coords)")
    void TexCoordP1uiv(int type, @FFMNullable MemorySegment coords);

    @FFMDefinition("void glTexCoordP2ui(GLenum type, GLuint coords)")
    void TexCoordP2ui(int type, int coords);

    @FFMDefinition("void glTexCoordP2uiv(GLenum type, const GLuint* coords)")
    void TexCoordP2uiv(int type, @FFMNullable MemorySegment coords);

    @FFMDefinition("void glTexCoordP3ui(GLenum type, GLuint coords)")
    void TexCoordP3ui(int type, int coords);

    @FFMDefinition("void glTexCoordP3uiv(GLenum type, const GLuint* coords)")
    void TexCoordP3uiv(int type, @FFMNullable MemorySegment coords);

    @FFMDefinition("void glTexCoordP4ui(GLenum type, GLuint coords)")
    void TexCoordP4ui(int type, int coords);

    @FFMDefinition("void glTexCoordP4uiv(GLenum type, const GLuint* coords)")
    void TexCoordP4uiv(int type, @FFMNullable MemorySegment coords);

    @FFMDefinition("void glMultiTexCoordP1ui(GLenum texture, GLenum type, GLuint coords)")
    void MultiTexCoordP1ui(int texture, int type, int coords);

    @FFMDefinition("void glMultiTexCoordP1uiv(GLenum texture, GLenum type, const GLuint* coords)")
    void MultiTexCoordP1uiv(int texture, int type, @FFMNullable MemorySegment coords);

    @FFMDefinition("void glMultiTexCoordP2ui(GLenum texture, GLenum type, GLuint coords)")
    void MultiTexCoordP2ui(int texture, int type, int coords);

    @FFMDefinition("void glMultiTexCoordP2uiv(GLenum texture, GLenum type, const GLuint* coords)")
    void MultiTexCoordP2uiv(int texture, int type, @FFMNullable MemorySegment coords);

    @FFMDefinition("void glMultiTexCoordP3ui(GLenum texture, GLenum type, GLuint coords)")
    void MultiTexCoordP3ui(int texture, int type, int coords);

    @FFMDefinition("void glMultiTexCoordP3uiv(GLenum texture, GLenum type, const GLuint* coords)")
    void MultiTexCoordP3uiv(int texture, int type, @FFMNullable MemorySegment coords);

    @FFMDefinition("void glMultiTexCoordP4ui(GLenum texture, GLenum type, GLuint coords)")
    void MultiTexCoordP4ui(int texture, int type, int coords);

    @FFMDefinition("void glMultiTexCoordP4uiv(GLenum texture, GLenum type, const GLuint* coords)")
    void MultiTexCoordP4uiv(int texture, int type, @FFMNullable MemorySegment coords);

    @FFMDefinition("void glNormalP3ui(GLenum type, GLuint coords)")
    void NormalP3ui(int type, int coords);

    @FFMDefinition("void glNormalP3uiv(GLenum type, const GLuint* coords)")
    void NormalP3uiv(int type, @FFMNullable MemorySegment coords);

    @FFMDefinition("void glColorP3ui(GLenum type, GLuint color)")
    void ColorP3ui(int type, int color);

    @FFMDefinition("void glColorP3uiv(GLenum type, const GLuint* color)")
    void ColorP3uiv(int type, @FFMNullable MemorySegment color);

    @FFMDefinition("void glColorP4ui(GLenum type, GLuint color)")
    void ColorP4ui(int type, int color);

    @FFMDefinition("void glColorP4uiv(GLenum type, const GLuint* color)")
    void ColorP4uiv(int type, @FFMNullable MemorySegment color);

    @FFMDefinition("void glSecondaryColorP3ui(GLenum type, GLuint color)")
    void SecondaryColorP3ui(int type, int color);

    @FFMDefinition("void glSecondaryColorP3uiv(GLenum type, const GLuint* color)")
    void SecondaryColorP3uiv(int type, @FFMNullable MemorySegment color);

}
