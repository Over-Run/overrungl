// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_direct_state_access`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTDirectStateAccess {
    public static final int GL_PROGRAM_MATRIX_EXT = 0x8E2D;
    public static final int GL_TRANSPOSE_PROGRAM_MATRIX_EXT = 0x8E2E;
    public static final int GL_PROGRAM_MATRIX_STACK_DEPTH_EXT = 0x8E2F;

    @FFMDefinition("void glMatrixLoadfEXT(GLenum mode, const GLfloat* m)")
    void MatrixLoadfEXT(int mode, @FFMNullable MemorySegment m);

    @FFMDefinition("void glMatrixLoaddEXT(GLenum mode, const GLdouble* m)")
    void MatrixLoaddEXT(int mode, @FFMNullable MemorySegment m);

    @FFMDefinition("void glMatrixMultfEXT(GLenum mode, const GLfloat* m)")
    void MatrixMultfEXT(int mode, @FFMNullable MemorySegment m);

    @FFMDefinition("void glMatrixMultdEXT(GLenum mode, const GLdouble* m)")
    void MatrixMultdEXT(int mode, @FFMNullable MemorySegment m);

    @FFMDefinition("void glMatrixLoadIdentityEXT(GLenum mode)")
    void MatrixLoadIdentityEXT(int mode);

    @FFMDefinition("void glMatrixRotatefEXT(GLenum mode, GLfloat angle, GLfloat x, GLfloat y, GLfloat z)")
    void MatrixRotatefEXT(int mode, float angle, float x, float y, float z);

    @FFMDefinition("void glMatrixRotatedEXT(GLenum mode, GLdouble angle, GLdouble x, GLdouble y, GLdouble z)")
    void MatrixRotatedEXT(int mode, double angle, double x, double y, double z);

    @FFMDefinition("void glMatrixScalefEXT(GLenum mode, GLfloat x, GLfloat y, GLfloat z)")
    void MatrixScalefEXT(int mode, float x, float y, float z);

    @FFMDefinition("void glMatrixScaledEXT(GLenum mode, GLdouble x, GLdouble y, GLdouble z)")
    void MatrixScaledEXT(int mode, double x, double y, double z);

    @FFMDefinition("void glMatrixTranslatefEXT(GLenum mode, GLfloat x, GLfloat y, GLfloat z)")
    void MatrixTranslatefEXT(int mode, float x, float y, float z);

    @FFMDefinition("void glMatrixTranslatedEXT(GLenum mode, GLdouble x, GLdouble y, GLdouble z)")
    void MatrixTranslatedEXT(int mode, double x, double y, double z);

    @FFMDefinition("void glMatrixFrustumEXT(GLenum mode, GLdouble left, GLdouble right, GLdouble bottom, GLdouble top, GLdouble zNear, GLdouble zFar)")
    void MatrixFrustumEXT(int mode, double left, double right, double bottom, double top, double zNear, double zFar);

    @FFMDefinition("void glMatrixOrthoEXT(GLenum mode, GLdouble left, GLdouble right, GLdouble bottom, GLdouble top, GLdouble zNear, GLdouble zFar)")
    void MatrixOrthoEXT(int mode, double left, double right, double bottom, double top, double zNear, double zFar);

    @FFMDefinition("void glMatrixPopEXT(GLenum mode)")
    void MatrixPopEXT(int mode);

    @FFMDefinition("void glMatrixPushEXT(GLenum mode)")
    void MatrixPushEXT(int mode);

    @FFMDefinition("void glClientAttribDefaultEXT(GLbitfield mask)")
    void ClientAttribDefaultEXT(int mask);

    @FFMDefinition("void glPushClientAttribDefaultEXT(GLbitfield mask)")
    void PushClientAttribDefaultEXT(int mask);

    @FFMDefinition("void glTextureParameterfEXT(GLuint texture, GLenum target, GLenum pname, GLfloat param)")
    void TextureParameterfEXT(int texture, int target, int pname, float param);

    @FFMDefinition("void glTextureParameterfvEXT(GLuint texture, GLenum target, GLenum pname, const GLfloat* params)")
    void TextureParameterfvEXT(int texture, int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glTextureParameteriEXT(GLuint texture, GLenum target, GLenum pname, GLint param)")
    void TextureParameteriEXT(int texture, int target, int pname, int param);

    @FFMDefinition("void glTextureParameterivEXT(GLuint texture, GLenum target, GLenum pname, const GLint* params)")
    void TextureParameterivEXT(int texture, int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glTextureImage1DEXT(GLuint texture, GLenum target, GLint level, GLint internalformat, GLsizei width, GLint border, GLenum format, GLenum type, const void* pixels)")
    void TextureImage1DEXT(int texture, int target, int level, int internalformat, int width, int border, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glTextureImage2DEXT(GLuint texture, GLenum target, GLint level, GLint internalformat, GLsizei width, GLsizei height, GLint border, GLenum format, GLenum type, const void* pixels)")
    void TextureImage2DEXT(int texture, int target, int level, int internalformat, int width, int height, int border, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glTextureSubImage1DEXT(GLuint texture, GLenum target, GLint level, GLint xoffset, GLsizei width, GLenum format, GLenum type, const void* pixels)")
    void TextureSubImage1DEXT(int texture, int target, int level, int xoffset, int width, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glTextureSubImage2DEXT(GLuint texture, GLenum target, GLint level, GLint xoffset, GLint yoffset, GLsizei width, GLsizei height, GLenum format, GLenum type, const void* pixels)")
    void TextureSubImage2DEXT(int texture, int target, int level, int xoffset, int yoffset, int width, int height, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glCopyTextureImage1DEXT(GLuint texture, GLenum target, GLint level, GLenum internalformat, GLint x, GLint y, GLsizei width, GLint border)")
    void CopyTextureImage1DEXT(int texture, int target, int level, int internalformat, int x, int y, int width, int border);

    @FFMDefinition("void glCopyTextureImage2DEXT(GLuint texture, GLenum target, GLint level, GLenum internalformat, GLint x, GLint y, GLsizei width, GLsizei height, GLint border)")
    void CopyTextureImage2DEXT(int texture, int target, int level, int internalformat, int x, int y, int width, int height, int border);

    @FFMDefinition("void glCopyTextureSubImage1DEXT(GLuint texture, GLenum target, GLint level, GLint xoffset, GLint x, GLint y, GLsizei width)")
    void CopyTextureSubImage1DEXT(int texture, int target, int level, int xoffset, int x, int y, int width);

    @FFMDefinition("void glCopyTextureSubImage2DEXT(GLuint texture, GLenum target, GLint level, GLint xoffset, GLint yoffset, GLint x, GLint y, GLsizei width, GLsizei height)")
    void CopyTextureSubImage2DEXT(int texture, int target, int level, int xoffset, int yoffset, int x, int y, int width, int height);

    @FFMDefinition("void glGetTextureImageEXT(GLuint texture, GLenum target, GLint level, GLenum format, GLenum type, void* pixels)")
    void GetTextureImageEXT(int texture, int target, int level, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glGetTextureParameterfvEXT(GLuint texture, GLenum target, GLenum pname, GLfloat* params)")
    void GetTextureParameterfvEXT(int texture, int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetTextureParameterivEXT(GLuint texture, GLenum target, GLenum pname, GLint* params)")
    void GetTextureParameterivEXT(int texture, int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetTextureLevelParameterfvEXT(GLuint texture, GLenum target, GLint level, GLenum pname, GLfloat* params)")
    void GetTextureLevelParameterfvEXT(int texture, int target, int level, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetTextureLevelParameterivEXT(GLuint texture, GLenum target, GLint level, GLenum pname, GLint* params)")
    void GetTextureLevelParameterivEXT(int texture, int target, int level, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glTextureImage3DEXT(GLuint texture, GLenum target, GLint level, GLint internalformat, GLsizei width, GLsizei height, GLsizei depth, GLint border, GLenum format, GLenum type, const void* pixels)")
    void TextureImage3DEXT(int texture, int target, int level, int internalformat, int width, int height, int depth, int border, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glTextureSubImage3DEXT(GLuint texture, GLenum target, GLint level, GLint xoffset, GLint yoffset, GLint zoffset, GLsizei width, GLsizei height, GLsizei depth, GLenum format, GLenum type, const void* pixels)")
    void TextureSubImage3DEXT(int texture, int target, int level, int xoffset, int yoffset, int zoffset, int width, int height, int depth, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glCopyTextureSubImage3DEXT(GLuint texture, GLenum target, GLint level, GLint xoffset, GLint yoffset, GLint zoffset, GLint x, GLint y, GLsizei width, GLsizei height)")
    void CopyTextureSubImage3DEXT(int texture, int target, int level, int xoffset, int yoffset, int zoffset, int x, int y, int width, int height);

    @FFMDefinition("void glBindMultiTextureEXT(GLenum texunit, GLenum target, GLuint texture)")
    void BindMultiTextureEXT(int texunit, int target, int texture);

    @FFMDefinition("void glMultiTexCoordPointerEXT(GLenum texunit, GLint size, GLenum type, GLsizei stride, const void* pointer)")
    void MultiTexCoordPointerEXT(int texunit, int size, int type, int stride, @FFMNullable MemorySegment pointer);

    @FFMDefinition("void glMultiTexEnvfEXT(GLenum texunit, GLenum target, GLenum pname, GLfloat param)")
    void MultiTexEnvfEXT(int texunit, int target, int pname, float param);

    @FFMDefinition("void glMultiTexEnvfvEXT(GLenum texunit, GLenum target, GLenum pname, const GLfloat* params)")
    void MultiTexEnvfvEXT(int texunit, int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glMultiTexEnviEXT(GLenum texunit, GLenum target, GLenum pname, GLint param)")
    void MultiTexEnviEXT(int texunit, int target, int pname, int param);

    @FFMDefinition("void glMultiTexEnvivEXT(GLenum texunit, GLenum target, GLenum pname, const GLint* params)")
    void MultiTexEnvivEXT(int texunit, int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glMultiTexGendEXT(GLenum texunit, GLenum coord, GLenum pname, GLdouble param)")
    void MultiTexGendEXT(int texunit, int coord, int pname, double param);

    @FFMDefinition("void glMultiTexGendvEXT(GLenum texunit, GLenum coord, GLenum pname, const GLdouble* params)")
    void MultiTexGendvEXT(int texunit, int coord, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glMultiTexGenfEXT(GLenum texunit, GLenum coord, GLenum pname, GLfloat param)")
    void MultiTexGenfEXT(int texunit, int coord, int pname, float param);

    @FFMDefinition("void glMultiTexGenfvEXT(GLenum texunit, GLenum coord, GLenum pname, const GLfloat* params)")
    void MultiTexGenfvEXT(int texunit, int coord, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glMultiTexGeniEXT(GLenum texunit, GLenum coord, GLenum pname, GLint param)")
    void MultiTexGeniEXT(int texunit, int coord, int pname, int param);

    @FFMDefinition("void glMultiTexGenivEXT(GLenum texunit, GLenum coord, GLenum pname, const GLint* params)")
    void MultiTexGenivEXT(int texunit, int coord, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetMultiTexEnvfvEXT(GLenum texunit, GLenum target, GLenum pname, GLfloat* params)")
    void GetMultiTexEnvfvEXT(int texunit, int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetMultiTexEnvivEXT(GLenum texunit, GLenum target, GLenum pname, GLint* params)")
    void GetMultiTexEnvivEXT(int texunit, int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetMultiTexGendvEXT(GLenum texunit, GLenum coord, GLenum pname, GLdouble* params)")
    void GetMultiTexGendvEXT(int texunit, int coord, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetMultiTexGenfvEXT(GLenum texunit, GLenum coord, GLenum pname, GLfloat* params)")
    void GetMultiTexGenfvEXT(int texunit, int coord, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetMultiTexGenivEXT(GLenum texunit, GLenum coord, GLenum pname, GLint* params)")
    void GetMultiTexGenivEXT(int texunit, int coord, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glMultiTexParameteriEXT(GLenum texunit, GLenum target, GLenum pname, GLint param)")
    void MultiTexParameteriEXT(int texunit, int target, int pname, int param);

    @FFMDefinition("void glMultiTexParameterivEXT(GLenum texunit, GLenum target, GLenum pname, const GLint* params)")
    void MultiTexParameterivEXT(int texunit, int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glMultiTexParameterfEXT(GLenum texunit, GLenum target, GLenum pname, GLfloat param)")
    void MultiTexParameterfEXT(int texunit, int target, int pname, float param);

    @FFMDefinition("void glMultiTexParameterfvEXT(GLenum texunit, GLenum target, GLenum pname, const GLfloat* params)")
    void MultiTexParameterfvEXT(int texunit, int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glMultiTexImage1DEXT(GLenum texunit, GLenum target, GLint level, GLint internalformat, GLsizei width, GLint border, GLenum format, GLenum type, const void* pixels)")
    void MultiTexImage1DEXT(int texunit, int target, int level, int internalformat, int width, int border, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glMultiTexImage2DEXT(GLenum texunit, GLenum target, GLint level, GLint internalformat, GLsizei width, GLsizei height, GLint border, GLenum format, GLenum type, const void* pixels)")
    void MultiTexImage2DEXT(int texunit, int target, int level, int internalformat, int width, int height, int border, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glMultiTexSubImage1DEXT(GLenum texunit, GLenum target, GLint level, GLint xoffset, GLsizei width, GLenum format, GLenum type, const void* pixels)")
    void MultiTexSubImage1DEXT(int texunit, int target, int level, int xoffset, int width, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glMultiTexSubImage2DEXT(GLenum texunit, GLenum target, GLint level, GLint xoffset, GLint yoffset, GLsizei width, GLsizei height, GLenum format, GLenum type, const void* pixels)")
    void MultiTexSubImage2DEXT(int texunit, int target, int level, int xoffset, int yoffset, int width, int height, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glCopyMultiTexImage1DEXT(GLenum texunit, GLenum target, GLint level, GLenum internalformat, GLint x, GLint y, GLsizei width, GLint border)")
    void CopyMultiTexImage1DEXT(int texunit, int target, int level, int internalformat, int x, int y, int width, int border);

    @FFMDefinition("void glCopyMultiTexImage2DEXT(GLenum texunit, GLenum target, GLint level, GLenum internalformat, GLint x, GLint y, GLsizei width, GLsizei height, GLint border)")
    void CopyMultiTexImage2DEXT(int texunit, int target, int level, int internalformat, int x, int y, int width, int height, int border);

    @FFMDefinition("void glCopyMultiTexSubImage1DEXT(GLenum texunit, GLenum target, GLint level, GLint xoffset, GLint x, GLint y, GLsizei width)")
    void CopyMultiTexSubImage1DEXT(int texunit, int target, int level, int xoffset, int x, int y, int width);

    @FFMDefinition("void glCopyMultiTexSubImage2DEXT(GLenum texunit, GLenum target, GLint level, GLint xoffset, GLint yoffset, GLint x, GLint y, GLsizei width, GLsizei height)")
    void CopyMultiTexSubImage2DEXT(int texunit, int target, int level, int xoffset, int yoffset, int x, int y, int width, int height);

    @FFMDefinition("void glGetMultiTexImageEXT(GLenum texunit, GLenum target, GLint level, GLenum format, GLenum type, void* pixels)")
    void GetMultiTexImageEXT(int texunit, int target, int level, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glGetMultiTexParameterfvEXT(GLenum texunit, GLenum target, GLenum pname, GLfloat* params)")
    void GetMultiTexParameterfvEXT(int texunit, int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetMultiTexParameterivEXT(GLenum texunit, GLenum target, GLenum pname, GLint* params)")
    void GetMultiTexParameterivEXT(int texunit, int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetMultiTexLevelParameterfvEXT(GLenum texunit, GLenum target, GLint level, GLenum pname, GLfloat* params)")
    void GetMultiTexLevelParameterfvEXT(int texunit, int target, int level, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetMultiTexLevelParameterivEXT(GLenum texunit, GLenum target, GLint level, GLenum pname, GLint* params)")
    void GetMultiTexLevelParameterivEXT(int texunit, int target, int level, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glMultiTexImage3DEXT(GLenum texunit, GLenum target, GLint level, GLint internalformat, GLsizei width, GLsizei height, GLsizei depth, GLint border, GLenum format, GLenum type, const void* pixels)")
    void MultiTexImage3DEXT(int texunit, int target, int level, int internalformat, int width, int height, int depth, int border, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glMultiTexSubImage3DEXT(GLenum texunit, GLenum target, GLint level, GLint xoffset, GLint yoffset, GLint zoffset, GLsizei width, GLsizei height, GLsizei depth, GLenum format, GLenum type, const void* pixels)")
    void MultiTexSubImage3DEXT(int texunit, int target, int level, int xoffset, int yoffset, int zoffset, int width, int height, int depth, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glCopyMultiTexSubImage3DEXT(GLenum texunit, GLenum target, GLint level, GLint xoffset, GLint yoffset, GLint zoffset, GLint x, GLint y, GLsizei width, GLsizei height)")
    void CopyMultiTexSubImage3DEXT(int texunit, int target, int level, int xoffset, int yoffset, int zoffset, int x, int y, int width, int height);

    @FFMDefinition("void glEnableClientStateIndexedEXT(GLenum array, GLuint index)")
    void EnableClientStateIndexedEXT(int array, int index);

    @FFMDefinition("void glDisableClientStateIndexedEXT(GLenum array, GLuint index)")
    void DisableClientStateIndexedEXT(int array, int index);

    @FFMDefinition("void glGetFloatIndexedvEXT(GLenum target, GLuint index, GLfloat* data)")
    void GetFloatIndexedvEXT(int target, int index, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetDoubleIndexedvEXT(GLenum target, GLuint index, GLdouble* data)")
    void GetDoubleIndexedvEXT(int target, int index, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetPointerIndexedvEXT(GLenum target, GLuint index, void** data)")
    void GetPointerIndexedvEXT(int target, int index, @FFMNullable MemorySegment data);

    @FFMDefinition("void glEnableIndexedEXT(GLenum target, GLuint index)")
    void EnableIndexedEXT(int target, int index);

    @FFMDefinition("void glDisableIndexedEXT(GLenum target, GLuint index)")
    void DisableIndexedEXT(int target, int index);

    @FFMDefinition("GLboolean glIsEnabledIndexedEXT(GLenum target, GLuint index)")
    boolean IsEnabledIndexedEXT(int target, int index);

    @FFMDefinition("void glGetIntegerIndexedvEXT(GLenum target, GLuint index, GLint* data)")
    void GetIntegerIndexedvEXT(int target, int index, @FFMNullable MemorySegment data);

    @FFMDefinition("void glGetBooleanIndexedvEXT(GLenum target, GLuint index, GLboolean* data)")
    void GetBooleanIndexedvEXT(int target, int index, @FFMNullable MemorySegment data);

    @FFMDefinition("void glCompressedTextureImage3DEXT(GLuint texture, GLenum target, GLint level, GLenum internalformat, GLsizei width, GLsizei height, GLsizei depth, GLint border, GLsizei imageSize, const void* bits)")
    void CompressedTextureImage3DEXT(int texture, int target, int level, int internalformat, int width, int height, int depth, int border, int imageSize, @FFMNullable MemorySegment bits);

    @FFMDefinition("void glCompressedTextureImage2DEXT(GLuint texture, GLenum target, GLint level, GLenum internalformat, GLsizei width, GLsizei height, GLint border, GLsizei imageSize, const void* bits)")
    void CompressedTextureImage2DEXT(int texture, int target, int level, int internalformat, int width, int height, int border, int imageSize, @FFMNullable MemorySegment bits);

    @FFMDefinition("void glCompressedTextureImage1DEXT(GLuint texture, GLenum target, GLint level, GLenum internalformat, GLsizei width, GLint border, GLsizei imageSize, const void* bits)")
    void CompressedTextureImage1DEXT(int texture, int target, int level, int internalformat, int width, int border, int imageSize, @FFMNullable MemorySegment bits);

    @FFMDefinition("void glCompressedTextureSubImage3DEXT(GLuint texture, GLenum target, GLint level, GLint xoffset, GLint yoffset, GLint zoffset, GLsizei width, GLsizei height, GLsizei depth, GLenum format, GLsizei imageSize, const void* bits)")
    void CompressedTextureSubImage3DEXT(int texture, int target, int level, int xoffset, int yoffset, int zoffset, int width, int height, int depth, int format, int imageSize, @FFMNullable MemorySegment bits);

    @FFMDefinition("void glCompressedTextureSubImage2DEXT(GLuint texture, GLenum target, GLint level, GLint xoffset, GLint yoffset, GLsizei width, GLsizei height, GLenum format, GLsizei imageSize, const void* bits)")
    void CompressedTextureSubImage2DEXT(int texture, int target, int level, int xoffset, int yoffset, int width, int height, int format, int imageSize, @FFMNullable MemorySegment bits);

    @FFMDefinition("void glCompressedTextureSubImage1DEXT(GLuint texture, GLenum target, GLint level, GLint xoffset, GLsizei width, GLenum format, GLsizei imageSize, const void* bits)")
    void CompressedTextureSubImage1DEXT(int texture, int target, int level, int xoffset, int width, int format, int imageSize, @FFMNullable MemorySegment bits);

    @FFMDefinition("void glGetCompressedTextureImageEXT(GLuint texture, GLenum target, GLint lod, void* img)")
    void GetCompressedTextureImageEXT(int texture, int target, int lod, @FFMNullable MemorySegment img);

    @FFMDefinition("void glCompressedMultiTexImage3DEXT(GLenum texunit, GLenum target, GLint level, GLenum internalformat, GLsizei width, GLsizei height, GLsizei depth, GLint border, GLsizei imageSize, const void* bits)")
    void CompressedMultiTexImage3DEXT(int texunit, int target, int level, int internalformat, int width, int height, int depth, int border, int imageSize, @FFMNullable MemorySegment bits);

    @FFMDefinition("void glCompressedMultiTexImage2DEXT(GLenum texunit, GLenum target, GLint level, GLenum internalformat, GLsizei width, GLsizei height, GLint border, GLsizei imageSize, const void* bits)")
    void CompressedMultiTexImage2DEXT(int texunit, int target, int level, int internalformat, int width, int height, int border, int imageSize, @FFMNullable MemorySegment bits);

    @FFMDefinition("void glCompressedMultiTexImage1DEXT(GLenum texunit, GLenum target, GLint level, GLenum internalformat, GLsizei width, GLint border, GLsizei imageSize, const void* bits)")
    void CompressedMultiTexImage1DEXT(int texunit, int target, int level, int internalformat, int width, int border, int imageSize, @FFMNullable MemorySegment bits);

    @FFMDefinition("void glCompressedMultiTexSubImage3DEXT(GLenum texunit, GLenum target, GLint level, GLint xoffset, GLint yoffset, GLint zoffset, GLsizei width, GLsizei height, GLsizei depth, GLenum format, GLsizei imageSize, const void* bits)")
    void CompressedMultiTexSubImage3DEXT(int texunit, int target, int level, int xoffset, int yoffset, int zoffset, int width, int height, int depth, int format, int imageSize, @FFMNullable MemorySegment bits);

    @FFMDefinition("void glCompressedMultiTexSubImage2DEXT(GLenum texunit, GLenum target, GLint level, GLint xoffset, GLint yoffset, GLsizei width, GLsizei height, GLenum format, GLsizei imageSize, const void* bits)")
    void CompressedMultiTexSubImage2DEXT(int texunit, int target, int level, int xoffset, int yoffset, int width, int height, int format, int imageSize, @FFMNullable MemorySegment bits);

    @FFMDefinition("void glCompressedMultiTexSubImage1DEXT(GLenum texunit, GLenum target, GLint level, GLint xoffset, GLsizei width, GLenum format, GLsizei imageSize, const void* bits)")
    void CompressedMultiTexSubImage1DEXT(int texunit, int target, int level, int xoffset, int width, int format, int imageSize, @FFMNullable MemorySegment bits);

    @FFMDefinition("void glGetCompressedMultiTexImageEXT(GLenum texunit, GLenum target, GLint lod, void* img)")
    void GetCompressedMultiTexImageEXT(int texunit, int target, int lod, @FFMNullable MemorySegment img);

    @FFMDefinition("void glMatrixLoadTransposefEXT(GLenum mode, const GLfloat* m)")
    void MatrixLoadTransposefEXT(int mode, @FFMNullable MemorySegment m);

    @FFMDefinition("void glMatrixLoadTransposedEXT(GLenum mode, const GLdouble* m)")
    void MatrixLoadTransposedEXT(int mode, @FFMNullable MemorySegment m);

    @FFMDefinition("void glMatrixMultTransposefEXT(GLenum mode, const GLfloat* m)")
    void MatrixMultTransposefEXT(int mode, @FFMNullable MemorySegment m);

    @FFMDefinition("void glMatrixMultTransposedEXT(GLenum mode, const GLdouble* m)")
    void MatrixMultTransposedEXT(int mode, @FFMNullable MemorySegment m);

    @FFMDefinition("void glNamedBufferDataEXT(GLuint buffer, GLsizeiptr size, const void* data, GLenum usage)")
    void NamedBufferDataEXT(int buffer, long size, @FFMNullable MemorySegment data, int usage);

    @FFMDefinition("void glNamedBufferSubDataEXT(GLuint buffer, GLintptr offset, GLsizeiptr size, const void* data)")
    void NamedBufferSubDataEXT(int buffer, long offset, long size, @FFMNullable MemorySegment data);

    @FFMDefinition("void* glMapNamedBufferEXT(GLuint buffer, GLenum access)")
    MemorySegment MapNamedBufferEXT(int buffer, int access);

    @FFMDefinition("GLboolean glUnmapNamedBufferEXT(GLuint buffer)")
    boolean UnmapNamedBufferEXT(int buffer);

    @FFMDefinition("void glGetNamedBufferParameterivEXT(GLuint buffer, GLenum pname, GLint* params)")
    void GetNamedBufferParameterivEXT(int buffer, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetNamedBufferPointervEXT(GLuint buffer, GLenum pname, void** params)")
    void GetNamedBufferPointervEXT(int buffer, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetNamedBufferSubDataEXT(GLuint buffer, GLintptr offset, GLsizeiptr size, void* data)")
    void GetNamedBufferSubDataEXT(int buffer, long offset, long size, @FFMNullable MemorySegment data);

    @FFMDefinition("void glProgramUniform1fEXT(GLuint program, GLint location, GLfloat v0)")
    void ProgramUniform1fEXT(int program, int location, float v0);

    @FFMDefinition("void glProgramUniform2fEXT(GLuint program, GLint location, GLfloat v0, GLfloat v1)")
    void ProgramUniform2fEXT(int program, int location, float v0, float v1);

    @FFMDefinition("void glProgramUniform3fEXT(GLuint program, GLint location, GLfloat v0, GLfloat v1, GLfloat v2)")
    void ProgramUniform3fEXT(int program, int location, float v0, float v1, float v2);

    @FFMDefinition("void glProgramUniform4fEXT(GLuint program, GLint location, GLfloat v0, GLfloat v1, GLfloat v2, GLfloat v3)")
    void ProgramUniform4fEXT(int program, int location, float v0, float v1, float v2, float v3);

    @FFMDefinition("void glProgramUniform1iEXT(GLuint program, GLint location, GLint v0)")
    void ProgramUniform1iEXT(int program, int location, int v0);

    @FFMDefinition("void glProgramUniform2iEXT(GLuint program, GLint location, GLint v0, GLint v1)")
    void ProgramUniform2iEXT(int program, int location, int v0, int v1);

    @FFMDefinition("void glProgramUniform3iEXT(GLuint program, GLint location, GLint v0, GLint v1, GLint v2)")
    void ProgramUniform3iEXT(int program, int location, int v0, int v1, int v2);

    @FFMDefinition("void glProgramUniform4iEXT(GLuint program, GLint location, GLint v0, GLint v1, GLint v2, GLint v3)")
    void ProgramUniform4iEXT(int program, int location, int v0, int v1, int v2, int v3);

    @FFMDefinition("void glProgramUniform1fvEXT(GLuint program, GLint location, GLsizei count, const GLfloat* value)")
    void ProgramUniform1fvEXT(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform2fvEXT(GLuint program, GLint location, GLsizei count, const GLfloat* value)")
    void ProgramUniform2fvEXT(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform3fvEXT(GLuint program, GLint location, GLsizei count, const GLfloat* value)")
    void ProgramUniform3fvEXT(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform4fvEXT(GLuint program, GLint location, GLsizei count, const GLfloat* value)")
    void ProgramUniform4fvEXT(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform1ivEXT(GLuint program, GLint location, GLsizei count, const GLint* value)")
    void ProgramUniform1ivEXT(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform2ivEXT(GLuint program, GLint location, GLsizei count, const GLint* value)")
    void ProgramUniform2ivEXT(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform3ivEXT(GLuint program, GLint location, GLsizei count, const GLint* value)")
    void ProgramUniform3ivEXT(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform4ivEXT(GLuint program, GLint location, GLsizei count, const GLint* value)")
    void ProgramUniform4ivEXT(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix2fvEXT(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void ProgramUniformMatrix2fvEXT(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix3fvEXT(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void ProgramUniformMatrix3fvEXT(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix4fvEXT(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void ProgramUniformMatrix4fvEXT(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix2x3fvEXT(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void ProgramUniformMatrix2x3fvEXT(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix3x2fvEXT(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void ProgramUniformMatrix3x2fvEXT(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix2x4fvEXT(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void ProgramUniformMatrix2x4fvEXT(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix4x2fvEXT(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void ProgramUniformMatrix4x2fvEXT(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix3x4fvEXT(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void ProgramUniformMatrix3x4fvEXT(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix4x3fvEXT(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLfloat* value)")
    void ProgramUniformMatrix4x3fvEXT(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glTextureBufferEXT(GLuint texture, GLenum target, GLenum internalformat, GLuint buffer)")
    void TextureBufferEXT(int texture, int target, int internalformat, int buffer);

    @FFMDefinition("void glMultiTexBufferEXT(GLenum texunit, GLenum target, GLenum internalformat, GLuint buffer)")
    void MultiTexBufferEXT(int texunit, int target, int internalformat, int buffer);

    @FFMDefinition("void glTextureParameterIivEXT(GLuint texture, GLenum target, GLenum pname, const GLint* params)")
    void TextureParameterIivEXT(int texture, int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glTextureParameterIuivEXT(GLuint texture, GLenum target, GLenum pname, const GLuint* params)")
    void TextureParameterIuivEXT(int texture, int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetTextureParameterIivEXT(GLuint texture, GLenum target, GLenum pname, GLint* params)")
    void GetTextureParameterIivEXT(int texture, int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetTextureParameterIuivEXT(GLuint texture, GLenum target, GLenum pname, GLuint* params)")
    void GetTextureParameterIuivEXT(int texture, int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glMultiTexParameterIivEXT(GLenum texunit, GLenum target, GLenum pname, const GLint* params)")
    void MultiTexParameterIivEXT(int texunit, int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glMultiTexParameterIuivEXT(GLenum texunit, GLenum target, GLenum pname, const GLuint* params)")
    void MultiTexParameterIuivEXT(int texunit, int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetMultiTexParameterIivEXT(GLenum texunit, GLenum target, GLenum pname, GLint* params)")
    void GetMultiTexParameterIivEXT(int texunit, int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetMultiTexParameterIuivEXT(GLenum texunit, GLenum target, GLenum pname, GLuint* params)")
    void GetMultiTexParameterIuivEXT(int texunit, int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glProgramUniform1uiEXT(GLuint program, GLint location, GLuint v0)")
    void ProgramUniform1uiEXT(int program, int location, int v0);

    @FFMDefinition("void glProgramUniform2uiEXT(GLuint program, GLint location, GLuint v0, GLuint v1)")
    void ProgramUniform2uiEXT(int program, int location, int v0, int v1);

    @FFMDefinition("void glProgramUniform3uiEXT(GLuint program, GLint location, GLuint v0, GLuint v1, GLuint v2)")
    void ProgramUniform3uiEXT(int program, int location, int v0, int v1, int v2);

    @FFMDefinition("void glProgramUniform4uiEXT(GLuint program, GLint location, GLuint v0, GLuint v1, GLuint v2, GLuint v3)")
    void ProgramUniform4uiEXT(int program, int location, int v0, int v1, int v2, int v3);

    @FFMDefinition("void glProgramUniform1uivEXT(GLuint program, GLint location, GLsizei count, const GLuint* value)")
    void ProgramUniform1uivEXT(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform2uivEXT(GLuint program, GLint location, GLsizei count, const GLuint* value)")
    void ProgramUniform2uivEXT(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform3uivEXT(GLuint program, GLint location, GLsizei count, const GLuint* value)")
    void ProgramUniform3uivEXT(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform4uivEXT(GLuint program, GLint location, GLsizei count, const GLuint* value)")
    void ProgramUniform4uivEXT(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glNamedProgramLocalParameters4fvEXT(GLuint program, GLenum target, GLuint index, GLsizei count, const GLfloat* params)")
    void NamedProgramLocalParameters4fvEXT(int program, int target, int index, int count, @FFMNullable MemorySegment params);

    @FFMDefinition("void glNamedProgramLocalParameterI4iEXT(GLuint program, GLenum target, GLuint index, GLint x, GLint y, GLint z, GLint w)")
    void NamedProgramLocalParameterI4iEXT(int program, int target, int index, int x, int y, int z, int w);

    @FFMDefinition("void glNamedProgramLocalParameterI4ivEXT(GLuint program, GLenum target, GLuint index, const GLint* params)")
    void NamedProgramLocalParameterI4ivEXT(int program, int target, int index, @FFMNullable MemorySegment params);

    @FFMDefinition("void glNamedProgramLocalParametersI4ivEXT(GLuint program, GLenum target, GLuint index, GLsizei count, const GLint* params)")
    void NamedProgramLocalParametersI4ivEXT(int program, int target, int index, int count, @FFMNullable MemorySegment params);

    @FFMDefinition("void glNamedProgramLocalParameterI4uiEXT(GLuint program, GLenum target, GLuint index, GLuint x, GLuint y, GLuint z, GLuint w)")
    void NamedProgramLocalParameterI4uiEXT(int program, int target, int index, int x, int y, int z, int w);

    @FFMDefinition("void glNamedProgramLocalParameterI4uivEXT(GLuint program, GLenum target, GLuint index, const GLuint* params)")
    void NamedProgramLocalParameterI4uivEXT(int program, int target, int index, @FFMNullable MemorySegment params);

    @FFMDefinition("void glNamedProgramLocalParametersI4uivEXT(GLuint program, GLenum target, GLuint index, GLsizei count, const GLuint* params)")
    void NamedProgramLocalParametersI4uivEXT(int program, int target, int index, int count, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetNamedProgramLocalParameterIivEXT(GLuint program, GLenum target, GLuint index, GLint* params)")
    void GetNamedProgramLocalParameterIivEXT(int program, int target, int index, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetNamedProgramLocalParameterIuivEXT(GLuint program, GLenum target, GLuint index, GLuint* params)")
    void GetNamedProgramLocalParameterIuivEXT(int program, int target, int index, @FFMNullable MemorySegment params);

    @FFMDefinition("void glEnableClientStateiEXT(GLenum array, GLuint index)")
    void EnableClientStateiEXT(int array, int index);

    @FFMDefinition("void glDisableClientStateiEXT(GLenum array, GLuint index)")
    void DisableClientStateiEXT(int array, int index);

    @FFMDefinition("void glGetFloati_vEXT(GLenum pname, GLuint index, GLfloat* params)")
    void GetFloati_vEXT(int pname, int index, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetDoublei_vEXT(GLenum pname, GLuint index, GLdouble* params)")
    void GetDoublei_vEXT(int pname, int index, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetPointeri_vEXT(GLenum pname, GLuint index, void** params)")
    void GetPointeri_vEXT(int pname, int index, @FFMNullable MemorySegment params);

    @FFMDefinition("void glNamedProgramStringEXT(GLuint program, GLenum target, GLenum format, GLsizei len, const void* string)")
    void NamedProgramStringEXT(int program, int target, int format, int len, @FFMNullable MemorySegment string);

    @FFMDefinition("void glNamedProgramLocalParameter4dEXT(GLuint program, GLenum target, GLuint index, GLdouble x, GLdouble y, GLdouble z, GLdouble w)")
    void NamedProgramLocalParameter4dEXT(int program, int target, int index, double x, double y, double z, double w);

    @FFMDefinition("void glNamedProgramLocalParameter4dvEXT(GLuint program, GLenum target, GLuint index, const GLdouble* params)")
    void NamedProgramLocalParameter4dvEXT(int program, int target, int index, @FFMNullable MemorySegment params);

    @FFMDefinition("void glNamedProgramLocalParameter4fEXT(GLuint program, GLenum target, GLuint index, GLfloat x, GLfloat y, GLfloat z, GLfloat w)")
    void NamedProgramLocalParameter4fEXT(int program, int target, int index, float x, float y, float z, float w);

    @FFMDefinition("void glNamedProgramLocalParameter4fvEXT(GLuint program, GLenum target, GLuint index, const GLfloat* params)")
    void NamedProgramLocalParameter4fvEXT(int program, int target, int index, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetNamedProgramLocalParameterdvEXT(GLuint program, GLenum target, GLuint index, GLdouble* params)")
    void GetNamedProgramLocalParameterdvEXT(int program, int target, int index, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetNamedProgramLocalParameterfvEXT(GLuint program, GLenum target, GLuint index, GLfloat* params)")
    void GetNamedProgramLocalParameterfvEXT(int program, int target, int index, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetNamedProgramivEXT(GLuint program, GLenum target, GLenum pname, GLint* params)")
    void GetNamedProgramivEXT(int program, int target, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetNamedProgramStringEXT(GLuint program, GLenum target, GLenum pname, void* string)")
    void GetNamedProgramStringEXT(int program, int target, int pname, @FFMNullable MemorySegment string);

    @FFMDefinition("void glNamedRenderbufferStorageEXT(GLuint renderbuffer, GLenum internalformat, GLsizei width, GLsizei height)")
    void NamedRenderbufferStorageEXT(int renderbuffer, int internalformat, int width, int height);

    @FFMDefinition("void glGetNamedRenderbufferParameterivEXT(GLuint renderbuffer, GLenum pname, GLint* params)")
    void GetNamedRenderbufferParameterivEXT(int renderbuffer, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glNamedRenderbufferStorageMultisampleEXT(GLuint renderbuffer, GLsizei samples, GLenum internalformat, GLsizei width, GLsizei height)")
    void NamedRenderbufferStorageMultisampleEXT(int renderbuffer, int samples, int internalformat, int width, int height);

    @FFMDefinition("void glNamedRenderbufferStorageMultisampleCoverageEXT(GLuint renderbuffer, GLsizei coverageSamples, GLsizei colorSamples, GLenum internalformat, GLsizei width, GLsizei height)")
    void NamedRenderbufferStorageMultisampleCoverageEXT(int renderbuffer, int coverageSamples, int colorSamples, int internalformat, int width, int height);

    @FFMDefinition("GLenum glCheckNamedFramebufferStatusEXT(GLuint framebuffer, GLenum target)")
    int CheckNamedFramebufferStatusEXT(int framebuffer, int target);

    @FFMDefinition("void glNamedFramebufferTexture1DEXT(GLuint framebuffer, GLenum attachment, GLenum textarget, GLuint texture, GLint level)")
    void NamedFramebufferTexture1DEXT(int framebuffer, int attachment, int textarget, int texture, int level);

    @FFMDefinition("void glNamedFramebufferTexture2DEXT(GLuint framebuffer, GLenum attachment, GLenum textarget, GLuint texture, GLint level)")
    void NamedFramebufferTexture2DEXT(int framebuffer, int attachment, int textarget, int texture, int level);

    @FFMDefinition("void glNamedFramebufferTexture3DEXT(GLuint framebuffer, GLenum attachment, GLenum textarget, GLuint texture, GLint level, GLint zoffset)")
    void NamedFramebufferTexture3DEXT(int framebuffer, int attachment, int textarget, int texture, int level, int zoffset);

    @FFMDefinition("void glNamedFramebufferRenderbufferEXT(GLuint framebuffer, GLenum attachment, GLenum renderbuffertarget, GLuint renderbuffer)")
    void NamedFramebufferRenderbufferEXT(int framebuffer, int attachment, int renderbuffertarget, int renderbuffer);

    @FFMDefinition("void glGetNamedFramebufferAttachmentParameterivEXT(GLuint framebuffer, GLenum attachment, GLenum pname, GLint* params)")
    void GetNamedFramebufferAttachmentParameterivEXT(int framebuffer, int attachment, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGenerateTextureMipmapEXT(GLuint texture, GLenum target)")
    void GenerateTextureMipmapEXT(int texture, int target);

    @FFMDefinition("void glGenerateMultiTexMipmapEXT(GLenum texunit, GLenum target)")
    void GenerateMultiTexMipmapEXT(int texunit, int target);

    @FFMDefinition("void glFramebufferDrawBufferEXT(GLuint framebuffer, GLenum mode)")
    void FramebufferDrawBufferEXT(int framebuffer, int mode);

    @FFMDefinition("void glFramebufferDrawBuffersEXT(GLuint framebuffer, GLsizei n, const GLenum* bufs)")
    void FramebufferDrawBuffersEXT(int framebuffer, int n, @FFMNullable MemorySegment bufs);

    @FFMDefinition("void glFramebufferReadBufferEXT(GLuint framebuffer, GLenum mode)")
    void FramebufferReadBufferEXT(int framebuffer, int mode);

    @FFMDefinition("void glGetFramebufferParameterivEXT(GLuint framebuffer, GLenum pname, GLint* params)")
    void GetFramebufferParameterivEXT(int framebuffer, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glNamedCopyBufferSubDataEXT(GLuint readBuffer, GLuint writeBuffer, GLintptr readOffset, GLintptr writeOffset, GLsizeiptr size)")
    void NamedCopyBufferSubDataEXT(int readBuffer, int writeBuffer, long readOffset, long writeOffset, long size);

    @FFMDefinition("void glNamedFramebufferTextureEXT(GLuint framebuffer, GLenum attachment, GLuint texture, GLint level)")
    void NamedFramebufferTextureEXT(int framebuffer, int attachment, int texture, int level);

    @FFMDefinition("void glNamedFramebufferTextureLayerEXT(GLuint framebuffer, GLenum attachment, GLuint texture, GLint level, GLint layer)")
    void NamedFramebufferTextureLayerEXT(int framebuffer, int attachment, int texture, int level, int layer);

    @FFMDefinition("void glNamedFramebufferTextureFaceEXT(GLuint framebuffer, GLenum attachment, GLuint texture, GLint level, GLenum face)")
    void NamedFramebufferTextureFaceEXT(int framebuffer, int attachment, int texture, int level, int face);

    @FFMDefinition("void glTextureRenderbufferEXT(GLuint texture, GLenum target, GLuint renderbuffer)")
    void TextureRenderbufferEXT(int texture, int target, int renderbuffer);

    @FFMDefinition("void glMultiTexRenderbufferEXT(GLenum texunit, GLenum target, GLuint renderbuffer)")
    void MultiTexRenderbufferEXT(int texunit, int target, int renderbuffer);

    @FFMDefinition("void glVertexArrayVertexOffsetEXT(GLuint vaobj, GLuint buffer, GLint size, GLenum type, GLsizei stride, GLintptr offset)")
    void VertexArrayVertexOffsetEXT(int vaobj, int buffer, int size, int type, int stride, long offset);

    @FFMDefinition("void glVertexArrayColorOffsetEXT(GLuint vaobj, GLuint buffer, GLint size, GLenum type, GLsizei stride, GLintptr offset)")
    void VertexArrayColorOffsetEXT(int vaobj, int buffer, int size, int type, int stride, long offset);

    @FFMDefinition("void glVertexArrayEdgeFlagOffsetEXT(GLuint vaobj, GLuint buffer, GLsizei stride, GLintptr offset)")
    void VertexArrayEdgeFlagOffsetEXT(int vaobj, int buffer, int stride, long offset);

    @FFMDefinition("void glVertexArrayIndexOffsetEXT(GLuint vaobj, GLuint buffer, GLenum type, GLsizei stride, GLintptr offset)")
    void VertexArrayIndexOffsetEXT(int vaobj, int buffer, int type, int stride, long offset);

    @FFMDefinition("void glVertexArrayNormalOffsetEXT(GLuint vaobj, GLuint buffer, GLenum type, GLsizei stride, GLintptr offset)")
    void VertexArrayNormalOffsetEXT(int vaobj, int buffer, int type, int stride, long offset);

    @FFMDefinition("void glVertexArrayTexCoordOffsetEXT(GLuint vaobj, GLuint buffer, GLint size, GLenum type, GLsizei stride, GLintptr offset)")
    void VertexArrayTexCoordOffsetEXT(int vaobj, int buffer, int size, int type, int stride, long offset);

    @FFMDefinition("void glVertexArrayMultiTexCoordOffsetEXT(GLuint vaobj, GLuint buffer, GLenum texunit, GLint size, GLenum type, GLsizei stride, GLintptr offset)")
    void VertexArrayMultiTexCoordOffsetEXT(int vaobj, int buffer, int texunit, int size, int type, int stride, long offset);

    @FFMDefinition("void glVertexArrayFogCoordOffsetEXT(GLuint vaobj, GLuint buffer, GLenum type, GLsizei stride, GLintptr offset)")
    void VertexArrayFogCoordOffsetEXT(int vaobj, int buffer, int type, int stride, long offset);

    @FFMDefinition("void glVertexArraySecondaryColorOffsetEXT(GLuint vaobj, GLuint buffer, GLint size, GLenum type, GLsizei stride, GLintptr offset)")
    void VertexArraySecondaryColorOffsetEXT(int vaobj, int buffer, int size, int type, int stride, long offset);

    @FFMDefinition("void glVertexArrayVertexAttribOffsetEXT(GLuint vaobj, GLuint buffer, GLuint index, GLint size, GLenum type, GLboolean normalized, GLsizei stride, GLintptr offset)")
    void VertexArrayVertexAttribOffsetEXT(int vaobj, int buffer, int index, int size, int type, boolean normalized, int stride, long offset);

    @FFMDefinition("void glVertexArrayVertexAttribIOffsetEXT(GLuint vaobj, GLuint buffer, GLuint index, GLint size, GLenum type, GLsizei stride, GLintptr offset)")
    void VertexArrayVertexAttribIOffsetEXT(int vaobj, int buffer, int index, int size, int type, int stride, long offset);

    @FFMDefinition("void glEnableVertexArrayEXT(GLuint vaobj, GLenum array)")
    void EnableVertexArrayEXT(int vaobj, int array);

    @FFMDefinition("void glDisableVertexArrayEXT(GLuint vaobj, GLenum array)")
    void DisableVertexArrayEXT(int vaobj, int array);

    @FFMDefinition("void glEnableVertexArrayAttribEXT(GLuint vaobj, GLuint index)")
    void EnableVertexArrayAttribEXT(int vaobj, int index);

    @FFMDefinition("void glDisableVertexArrayAttribEXT(GLuint vaobj, GLuint index)")
    void DisableVertexArrayAttribEXT(int vaobj, int index);

    @FFMDefinition("void glGetVertexArrayIntegervEXT(GLuint vaobj, GLenum pname, GLint* param)")
    void GetVertexArrayIntegervEXT(int vaobj, int pname, @FFMNullable MemorySegment param);

    @FFMDefinition("void glGetVertexArrayPointervEXT(GLuint vaobj, GLenum pname, void** param)")
    void GetVertexArrayPointervEXT(int vaobj, int pname, @FFMNullable MemorySegment param);

    @FFMDefinition("void glGetVertexArrayIntegeri_vEXT(GLuint vaobj, GLuint index, GLenum pname, GLint* param)")
    void GetVertexArrayIntegeri_vEXT(int vaobj, int index, int pname, @FFMNullable MemorySegment param);

    @FFMDefinition("void glGetVertexArrayPointeri_vEXT(GLuint vaobj, GLuint index, GLenum pname, void** param)")
    void GetVertexArrayPointeri_vEXT(int vaobj, int index, int pname, @FFMNullable MemorySegment param);

    @FFMDefinition("void* glMapNamedBufferRangeEXT(GLuint buffer, GLintptr offset, GLsizeiptr length, GLbitfield access)")
    MemorySegment MapNamedBufferRangeEXT(int buffer, long offset, long length, int access);

    @FFMDefinition("void glFlushMappedNamedBufferRangeEXT(GLuint buffer, GLintptr offset, GLsizeiptr length)")
    void FlushMappedNamedBufferRangeEXT(int buffer, long offset, long length);

    @FFMDefinition("void glNamedBufferStorageEXT(GLuint buffer, GLsizeiptr size, const void* data, GLbitfield flags)")
    void NamedBufferStorageEXT(int buffer, long size, @FFMNullable MemorySegment data, int flags);

    @FFMDefinition("void glClearNamedBufferDataEXT(GLuint buffer, GLenum internalformat, GLenum format, GLenum type, const void* data)")
    void ClearNamedBufferDataEXT(int buffer, int internalformat, int format, int type, @FFMNullable MemorySegment data);

    @FFMDefinition("void glClearNamedBufferSubDataEXT(GLuint buffer, GLenum internalformat, GLsizeiptr offset, GLsizeiptr size, GLenum format, GLenum type, const void* data)")
    void ClearNamedBufferSubDataEXT(int buffer, int internalformat, long offset, long size, int format, int type, @FFMNullable MemorySegment data);

    @FFMDefinition("void glNamedFramebufferParameteriEXT(GLuint framebuffer, GLenum pname, GLint param)")
    void NamedFramebufferParameteriEXT(int framebuffer, int pname, int param);

    @FFMDefinition("void glGetNamedFramebufferParameterivEXT(GLuint framebuffer, GLenum pname, GLint* params)")
    void GetNamedFramebufferParameterivEXT(int framebuffer, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glProgramUniform1dEXT(GLuint program, GLint location, GLdouble x)")
    void ProgramUniform1dEXT(int program, int location, double x);

    @FFMDefinition("void glProgramUniform2dEXT(GLuint program, GLint location, GLdouble x, GLdouble y)")
    void ProgramUniform2dEXT(int program, int location, double x, double y);

    @FFMDefinition("void glProgramUniform3dEXT(GLuint program, GLint location, GLdouble x, GLdouble y, GLdouble z)")
    void ProgramUniform3dEXT(int program, int location, double x, double y, double z);

    @FFMDefinition("void glProgramUniform4dEXT(GLuint program, GLint location, GLdouble x, GLdouble y, GLdouble z, GLdouble w)")
    void ProgramUniform4dEXT(int program, int location, double x, double y, double z, double w);

    @FFMDefinition("void glProgramUniform1dvEXT(GLuint program, GLint location, GLsizei count, const GLdouble* value)")
    void ProgramUniform1dvEXT(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform2dvEXT(GLuint program, GLint location, GLsizei count, const GLdouble* value)")
    void ProgramUniform2dvEXT(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform3dvEXT(GLuint program, GLint location, GLsizei count, const GLdouble* value)")
    void ProgramUniform3dvEXT(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniform4dvEXT(GLuint program, GLint location, GLsizei count, const GLdouble* value)")
    void ProgramUniform4dvEXT(int program, int location, int count, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix2dvEXT(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void ProgramUniformMatrix2dvEXT(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix3dvEXT(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void ProgramUniformMatrix3dvEXT(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix4dvEXT(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void ProgramUniformMatrix4dvEXT(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix2x3dvEXT(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void ProgramUniformMatrix2x3dvEXT(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix2x4dvEXT(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void ProgramUniformMatrix2x4dvEXT(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix3x2dvEXT(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void ProgramUniformMatrix3x2dvEXT(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix3x4dvEXT(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void ProgramUniformMatrix3x4dvEXT(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix4x2dvEXT(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void ProgramUniformMatrix4x2dvEXT(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glProgramUniformMatrix4x3dvEXT(GLuint program, GLint location, GLsizei count, GLboolean transpose, const GLdouble* value)")
    void ProgramUniformMatrix4x3dvEXT(int program, int location, int count, boolean transpose, @FFMNullable MemorySegment value);

    @FFMDefinition("void glTextureBufferRangeEXT(GLuint texture, GLenum target, GLenum internalformat, GLuint buffer, GLintptr offset, GLsizeiptr size)")
    void TextureBufferRangeEXT(int texture, int target, int internalformat, int buffer, long offset, long size);

    @FFMDefinition("void glTextureStorage1DEXT(GLuint texture, GLenum target, GLsizei levels, GLenum internalformat, GLsizei width)")
    void TextureStorage1DEXT(int texture, int target, int levels, int internalformat, int width);

    @FFMDefinition("void glTextureStorage2DEXT(GLuint texture, GLenum target, GLsizei levels, GLenum internalformat, GLsizei width, GLsizei height)")
    void TextureStorage2DEXT(int texture, int target, int levels, int internalformat, int width, int height);

    @FFMDefinition("void glTextureStorage3DEXT(GLuint texture, GLenum target, GLsizei levels, GLenum internalformat, GLsizei width, GLsizei height, GLsizei depth)")
    void TextureStorage3DEXT(int texture, int target, int levels, int internalformat, int width, int height, int depth);

    @FFMDefinition("void glTextureStorage2DMultisampleEXT(GLuint texture, GLenum target, GLsizei samples, GLenum internalformat, GLsizei width, GLsizei height, GLboolean fixedsamplelocations)")
    void TextureStorage2DMultisampleEXT(int texture, int target, int samples, int internalformat, int width, int height, boolean fixedsamplelocations);

    @FFMDefinition("void glTextureStorage3DMultisampleEXT(GLuint texture, GLenum target, GLsizei samples, GLenum internalformat, GLsizei width, GLsizei height, GLsizei depth, GLboolean fixedsamplelocations)")
    void TextureStorage3DMultisampleEXT(int texture, int target, int samples, int internalformat, int width, int height, int depth, boolean fixedsamplelocations);

    @FFMDefinition("void glVertexArrayBindVertexBufferEXT(GLuint vaobj, GLuint bindingindex, GLuint buffer, GLintptr offset, GLsizei stride)")
    void VertexArrayBindVertexBufferEXT(int vaobj, int bindingindex, int buffer, long offset, int stride);

    @FFMDefinition("void glVertexArrayVertexAttribFormatEXT(GLuint vaobj, GLuint attribindex, GLint size, GLenum type, GLboolean normalized, GLuint relativeoffset)")
    void VertexArrayVertexAttribFormatEXT(int vaobj, int attribindex, int size, int type, boolean normalized, int relativeoffset);

    @FFMDefinition("void glVertexArrayVertexAttribIFormatEXT(GLuint vaobj, GLuint attribindex, GLint size, GLenum type, GLuint relativeoffset)")
    void VertexArrayVertexAttribIFormatEXT(int vaobj, int attribindex, int size, int type, int relativeoffset);

    @FFMDefinition("void glVertexArrayVertexAttribLFormatEXT(GLuint vaobj, GLuint attribindex, GLint size, GLenum type, GLuint relativeoffset)")
    void VertexArrayVertexAttribLFormatEXT(int vaobj, int attribindex, int size, int type, int relativeoffset);

    @FFMDefinition("void glVertexArrayVertexAttribBindingEXT(GLuint vaobj, GLuint attribindex, GLuint bindingindex)")
    void VertexArrayVertexAttribBindingEXT(int vaobj, int attribindex, int bindingindex);

    @FFMDefinition("void glVertexArrayVertexBindingDivisorEXT(GLuint vaobj, GLuint bindingindex, GLuint divisor)")
    void VertexArrayVertexBindingDivisorEXT(int vaobj, int bindingindex, int divisor);

    @FFMDefinition("void glVertexArrayVertexAttribLOffsetEXT(GLuint vaobj, GLuint buffer, GLuint index, GLint size, GLenum type, GLsizei stride, GLintptr offset)")
    void VertexArrayVertexAttribLOffsetEXT(int vaobj, int buffer, int index, int size, int type, int stride, long offset);

    @FFMDefinition("void glTexturePageCommitmentEXT(GLuint texture, GLint level, GLint xoffset, GLint yoffset, GLint zoffset, GLsizei width, GLsizei height, GLsizei depth, GLboolean commit)")
    void TexturePageCommitmentEXT(int texture, int level, int xoffset, int yoffset, int zoffset, int width, int height, int depth, boolean commit);

    @FFMDefinition("void glVertexArrayVertexAttribDivisorEXT(GLuint vaobj, GLuint index, GLuint divisor)")
    void VertexArrayVertexAttribDivisorEXT(int vaobj, int index, int divisor);

}
