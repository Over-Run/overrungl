// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_framebuffer_object`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTFramebufferObject {
    public static final int GL_INVALID_FRAMEBUFFER_OPERATION_EXT = 0x0506;
    public static final int GL_MAX_RENDERBUFFER_SIZE_EXT = 0x84E8;
    public static final int GL_FRAMEBUFFER_BINDING_EXT = 0x8CA6;
    public static final int GL_RENDERBUFFER_BINDING_EXT = 0x8CA7;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_OBJECT_TYPE_EXT = 0x8CD0;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_OBJECT_NAME_EXT = 0x8CD1;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_TEXTURE_LEVEL_EXT = 0x8CD2;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_TEXTURE_CUBE_MAP_FACE_EXT = 0x8CD3;
    public static final int GL_FRAMEBUFFER_ATTACHMENT_TEXTURE_3D_ZOFFSET_EXT = 0x8CD4;
    public static final int GL_FRAMEBUFFER_COMPLETE_EXT = 0x8CD5;
    public static final int GL_FRAMEBUFFER_INCOMPLETE_ATTACHMENT_EXT = 0x8CD6;
    public static final int GL_FRAMEBUFFER_INCOMPLETE_MISSING_ATTACHMENT_EXT = 0x8CD7;
    public static final int GL_FRAMEBUFFER_INCOMPLETE_DIMENSIONS_EXT = 0x8CD9;
    public static final int GL_FRAMEBUFFER_INCOMPLETE_FORMATS_EXT = 0x8CDA;
    public static final int GL_FRAMEBUFFER_INCOMPLETE_DRAW_BUFFER_EXT = 0x8CDB;
    public static final int GL_FRAMEBUFFER_INCOMPLETE_READ_BUFFER_EXT = 0x8CDC;
    public static final int GL_FRAMEBUFFER_UNSUPPORTED_EXT = 0x8CDD;
    public static final int GL_MAX_COLOR_ATTACHMENTS_EXT = 0x8CDF;
    public static final int GL_COLOR_ATTACHMENT0_EXT = 0x8CE0;
    public static final int GL_COLOR_ATTACHMENT1_EXT = 0x8CE1;
    public static final int GL_COLOR_ATTACHMENT2_EXT = 0x8CE2;
    public static final int GL_COLOR_ATTACHMENT3_EXT = 0x8CE3;
    public static final int GL_COLOR_ATTACHMENT4_EXT = 0x8CE4;
    public static final int GL_COLOR_ATTACHMENT5_EXT = 0x8CE5;
    public static final int GL_COLOR_ATTACHMENT6_EXT = 0x8CE6;
    public static final int GL_COLOR_ATTACHMENT7_EXT = 0x8CE7;
    public static final int GL_COLOR_ATTACHMENT8_EXT = 0x8CE8;
    public static final int GL_COLOR_ATTACHMENT9_EXT = 0x8CE9;
    public static final int GL_COLOR_ATTACHMENT10_EXT = 0x8CEA;
    public static final int GL_COLOR_ATTACHMENT11_EXT = 0x8CEB;
    public static final int GL_COLOR_ATTACHMENT12_EXT = 0x8CEC;
    public static final int GL_COLOR_ATTACHMENT13_EXT = 0x8CED;
    public static final int GL_COLOR_ATTACHMENT14_EXT = 0x8CEE;
    public static final int GL_COLOR_ATTACHMENT15_EXT = 0x8CEF;
    public static final int GL_DEPTH_ATTACHMENT_EXT = 0x8D00;
    public static final int GL_STENCIL_ATTACHMENT_EXT = 0x8D20;
    public static final int GL_FRAMEBUFFER_EXT = 0x8D40;
    public static final int GL_RENDERBUFFER_EXT = 0x8D41;
    public static final int GL_RENDERBUFFER_WIDTH_EXT = 0x8D42;
    public static final int GL_RENDERBUFFER_HEIGHT_EXT = 0x8D43;
    public static final int GL_RENDERBUFFER_INTERNAL_FORMAT_EXT = 0x8D44;
    public static final int GL_STENCIL_INDEX1_EXT = 0x8D46;
    public static final int GL_STENCIL_INDEX4_EXT = 0x8D47;
    public static final int GL_STENCIL_INDEX8_EXT = 0x8D48;
    public static final int GL_STENCIL_INDEX16_EXT = 0x8D49;
    public static final int GL_RENDERBUFFER_RED_SIZE_EXT = 0x8D50;
    public static final int GL_RENDERBUFFER_GREEN_SIZE_EXT = 0x8D51;
    public static final int GL_RENDERBUFFER_BLUE_SIZE_EXT = 0x8D52;
    public static final int GL_RENDERBUFFER_ALPHA_SIZE_EXT = 0x8D53;
    public static final int GL_RENDERBUFFER_DEPTH_SIZE_EXT = 0x8D54;
    public static final int GL_RENDERBUFFER_STENCIL_SIZE_EXT = 0x8D55;

    @FFMDefinition("GLboolean glIsRenderbufferEXT(GLuint renderbuffer)")
    boolean IsRenderbufferEXT(int renderbuffer);

    @FFMDefinition("void glBindRenderbufferEXT(GLenum target, GLuint renderbuffer)")
    void BindRenderbufferEXT(int target, int renderbuffer);

    @FFMDefinition("void glDeleteRenderbuffersEXT(GLsizei n, const GLuint* renderbuffers)")
    void DeleteRenderbuffersEXT(int n, @FFMNullable MemorySegment renderbuffers);

    @FFMDefinition("void glGenRenderbuffersEXT(GLsizei n, GLuint* renderbuffers)")
    void GenRenderbuffersEXT(int n, @FFMNullable MemorySegment renderbuffers);

    @FFMDefinition("void glRenderbufferStorageEXT(GLenum target, GLenum internalformat, GLsizei width, GLsizei height)")
    void RenderbufferStorageEXT(int target, int internalformat, int width, int height);

    @FFMDefinition("void glGetRenderbufferParameterivEXT(GLenum target, GLenum pname, GLint* params)")
    void GetRenderbufferParameterivEXT(int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("GLboolean glIsFramebufferEXT(GLuint framebuffer)")
    boolean IsFramebufferEXT(int framebuffer);

    @FFMDefinition("void glBindFramebufferEXT(GLenum target, GLuint framebuffer)")
    void BindFramebufferEXT(int target, int framebuffer);

    @FFMDefinition("void glDeleteFramebuffersEXT(GLsizei n, const GLuint* framebuffers)")
    void DeleteFramebuffersEXT(int n, @FFMNullable MemorySegment framebuffers);

    @FFMDefinition("void glGenFramebuffersEXT(GLsizei n, GLuint* framebuffers)")
    void GenFramebuffersEXT(int n, @FFMNullable MemorySegment framebuffers);

    @FFMDefinition("GLenum glCheckFramebufferStatusEXT(GLenum target)")
    int CheckFramebufferStatusEXT(int target);

    @FFMDefinition("void glFramebufferTexture1DEXT(GLenum target, GLenum attachment, GLenum textarget, GLuint texture, GLint level)")
    void FramebufferTexture1DEXT(int target, int attachment, int textarget, int texture, int level);

    @FFMDefinition("void glFramebufferTexture2DEXT(GLenum target, GLenum attachment, GLenum textarget, GLuint texture, GLint level)")
    void FramebufferTexture2DEXT(int target, int attachment, int textarget, int texture, int level);

    @FFMDefinition("void glFramebufferTexture3DEXT(GLenum target, GLenum attachment, GLenum textarget, GLuint texture, GLint level, GLint zoffset)")
    void FramebufferTexture3DEXT(int target, int attachment, int textarget, int texture, int level, int zoffset);

    @FFMDefinition("void glFramebufferRenderbufferEXT(GLenum target, GLenum attachment, GLenum renderbuffertarget, GLuint renderbuffer)")
    void FramebufferRenderbufferEXT(int target, int attachment, int renderbuffertarget, int renderbuffer);

    @FFMDefinition("void glGetFramebufferAttachmentParameterivEXT(GLenum target, GLenum attachment, GLenum pname, GLint* params)")
    void GetFramebufferAttachmentParameterivEXT(int target, int attachment, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGenerateMipmapEXT(GLenum target)")
    void GenerateMipmapEXT(int target);

}
