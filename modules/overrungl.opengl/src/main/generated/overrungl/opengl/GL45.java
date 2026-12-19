// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import static overrungl.internal.RuntimeHelper.*;
/// Constants and functions of OpenGL 4.5.
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GL45 extends GL44 {
    public static final int GL_CONTEXT_LOST = 0x0507;
    public static final int GL_NEGATIVE_ONE_TO_ONE = 0x935E;
    public static final int GL_ZERO_TO_ONE = 0x935F;
    public static final int GL_CLIP_ORIGIN = 0x935C;
    public static final int GL_CLIP_DEPTH_MODE = 0x935D;
    public static final int GL_QUERY_WAIT_INVERTED = 0x8E17;
    public static final int GL_QUERY_NO_WAIT_INVERTED = 0x8E18;
    public static final int GL_QUERY_BY_REGION_WAIT_INVERTED = 0x8E19;
    public static final int GL_QUERY_BY_REGION_NO_WAIT_INVERTED = 0x8E1A;
    public static final int GL_MAX_CULL_DISTANCES = 0x82F9;
    public static final int GL_MAX_COMBINED_CLIP_AND_CULL_DISTANCES = 0x82FA;
    public static final int GL_TEXTURE_TARGET = 0x1006;
    public static final int GL_QUERY_TARGET = 0x82EA;
    public static final int GL_GUILTY_CONTEXT_RESET = 0x8253;
    public static final int GL_INNOCENT_CONTEXT_RESET = 0x8254;
    public static final int GL_UNKNOWN_CONTEXT_RESET = 0x8255;
    public static final int GL_RESET_NOTIFICATION_STRATEGY = 0x8256;
    public static final int GL_LOSE_CONTEXT_ON_RESET = 0x8252;
    public static final int GL_NO_RESET_NOTIFICATION = 0x8261;
    public static final int GL_CONTEXT_FLAG_ROBUST_ACCESS_BIT = 0x00000004;
    public static final int GL_CONTEXT_RELEASE_BEHAVIOR = 0x82FB;
    public static final int GL_CONTEXT_RELEASE_BEHAVIOR_FLUSH = 0x82FC;

    @FFMDefinition("void glClipControl(GLenum origin, GLenum depth)")
    void ClipControl(int origin, int depth);

    @FFMDefinition("void glCreateTransformFeedbacks(GLsizei n, GLuint* ids)")
    void CreateTransformFeedbacks(int n, @FFMNullable MemorySegment ids);

    @FFMDefinition("void glTransformFeedbackBufferBase(GLuint xfb, GLuint index, GLuint buffer)")
    void TransformFeedbackBufferBase(int xfb, int index, int buffer);

    @FFMDefinition("void glTransformFeedbackBufferRange(GLuint xfb, GLuint index, GLuint buffer, GLintptr offset, GLsizeiptr size)")
    void TransformFeedbackBufferRange(int xfb, int index, int buffer, long offset, long size);

    @FFMDefinition("void glGetTransformFeedbackiv(GLuint xfb, GLenum pname, GLint* param)")
    void GetTransformFeedbackiv(int xfb, int pname, @FFMNullable MemorySegment param);

    @FFMDefinition("void glGetTransformFeedbacki_v(GLuint xfb, GLenum pname, GLuint index, GLint* param)")
    void GetTransformFeedbacki_v(int xfb, int pname, int index, @FFMNullable MemorySegment param);

    @FFMDefinition("void glGetTransformFeedbacki64_v(GLuint xfb, GLenum pname, GLuint index, GLint64* param)")
    void GetTransformFeedbacki64_v(int xfb, int pname, int index, @FFMNullable MemorySegment param);

    @FFMDefinition("void glCreateBuffers(GLsizei n, GLuint* buffers)")
    void CreateBuffers(int n, @FFMNullable MemorySegment buffers);

    @FFMDefinition("void glNamedBufferStorage(GLuint buffer, GLsizeiptr size, const void* data, GLbitfield flags)")
    void NamedBufferStorage(int buffer, long size, @FFMNullable MemorySegment data, int flags);

    @FFMDefinition("void glNamedBufferData(GLuint buffer, GLsizeiptr size, const void* data, GLenum usage)")
    void NamedBufferData(int buffer, long size, @FFMNullable MemorySegment data, int usage);

    @FFMDefinition("void glNamedBufferSubData(GLuint buffer, GLintptr offset, GLsizeiptr size, const void* data)")
    void NamedBufferSubData(int buffer, long offset, long size, @FFMNullable MemorySegment data);

    @FFMDefinition("void glCopyNamedBufferSubData(GLuint readBuffer, GLuint writeBuffer, GLintptr readOffset, GLintptr writeOffset, GLsizeiptr size)")
    void CopyNamedBufferSubData(int readBuffer, int writeBuffer, long readOffset, long writeOffset, long size);

    @FFMDefinition("void glClearNamedBufferData(GLuint buffer, GLenum internalformat, GLenum format, GLenum type, const void* data)")
    void ClearNamedBufferData(int buffer, int internalformat, int format, int type, @FFMNullable MemorySegment data);

    @FFMDefinition("void glClearNamedBufferSubData(GLuint buffer, GLenum internalformat, GLintptr offset, GLsizeiptr size, GLenum format, GLenum type, const void* data)")
    void ClearNamedBufferSubData(int buffer, int internalformat, long offset, long size, int format, int type, @FFMNullable MemorySegment data);

    @FFMDefinition("void* glMapNamedBuffer(GLuint buffer, GLenum access)")
    MemorySegment MapNamedBuffer(int buffer, int access);

    @FFMDefinition("void* glMapNamedBufferRange(GLuint buffer, GLintptr offset, GLsizeiptr length, GLbitfield access)")
    MemorySegment MapNamedBufferRange(int buffer, long offset, long length, int access);

    @FFMDefinition("GLboolean glUnmapNamedBuffer(GLuint buffer)")
    boolean UnmapNamedBuffer(int buffer);

    @FFMDefinition("void glFlushMappedNamedBufferRange(GLuint buffer, GLintptr offset, GLsizeiptr length)")
    void FlushMappedNamedBufferRange(int buffer, long offset, long length);

    @FFMDefinition("void glGetNamedBufferParameteriv(GLuint buffer, GLenum pname, GLint* params)")
    void GetNamedBufferParameteriv(int buffer, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetNamedBufferParameteri64v(GLuint buffer, GLenum pname, GLint64* params)")
    void GetNamedBufferParameteri64v(int buffer, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetNamedBufferPointerv(GLuint buffer, GLenum pname, void** params)")
    void GetNamedBufferPointerv(int buffer, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetNamedBufferSubData(GLuint buffer, GLintptr offset, GLsizeiptr size, void* data)")
    void GetNamedBufferSubData(int buffer, long offset, long size, @FFMNullable MemorySegment data);

    @FFMDefinition("void glCreateFramebuffers(GLsizei n, GLuint* framebuffers)")
    void CreateFramebuffers(int n, @FFMNullable MemorySegment framebuffers);

    @FFMDefinition("void glNamedFramebufferRenderbuffer(GLuint framebuffer, GLenum attachment, GLenum renderbuffertarget, GLuint renderbuffer)")
    void NamedFramebufferRenderbuffer(int framebuffer, int attachment, int renderbuffertarget, int renderbuffer);

    @FFMDefinition("void glNamedFramebufferParameteri(GLuint framebuffer, GLenum pname, GLint param)")
    void NamedFramebufferParameteri(int framebuffer, int pname, int param);

    @FFMDefinition("void glNamedFramebufferTexture(GLuint framebuffer, GLenum attachment, GLuint texture, GLint level)")
    void NamedFramebufferTexture(int framebuffer, int attachment, int texture, int level);

    @FFMDefinition("void glNamedFramebufferTextureLayer(GLuint framebuffer, GLenum attachment, GLuint texture, GLint level, GLint layer)")
    void NamedFramebufferTextureLayer(int framebuffer, int attachment, int texture, int level, int layer);

    @FFMDefinition("void glNamedFramebufferDrawBuffer(GLuint framebuffer, GLenum buf)")
    void NamedFramebufferDrawBuffer(int framebuffer, int buf);

    @FFMDefinition("void glNamedFramebufferDrawBuffers(GLuint framebuffer, GLsizei n, const GLenum* bufs)")
    void NamedFramebufferDrawBuffers(int framebuffer, int n, @FFMNullable MemorySegment bufs);

    @FFMDefinition("void glNamedFramebufferReadBuffer(GLuint framebuffer, GLenum src)")
    void NamedFramebufferReadBuffer(int framebuffer, int src);

    @FFMDefinition("void glInvalidateNamedFramebufferData(GLuint framebuffer, GLsizei numAttachments, const GLenum* attachments)")
    void InvalidateNamedFramebufferData(int framebuffer, int numAttachments, @FFMNullable MemorySegment attachments);

    @FFMDefinition("void glInvalidateNamedFramebufferSubData(GLuint framebuffer, GLsizei numAttachments, const GLenum* attachments, GLint x, GLint y, GLsizei width, GLsizei height)")
    void InvalidateNamedFramebufferSubData(int framebuffer, int numAttachments, @FFMNullable MemorySegment attachments, int x, int y, int width, int height);

    @FFMDefinition("void glClearNamedFramebufferiv(GLuint framebuffer, GLenum buffer, GLint drawbuffer, const GLint* value)")
    void ClearNamedFramebufferiv(int framebuffer, int buffer, int drawbuffer, @FFMNullable MemorySegment value);

    @FFMDefinition("void glClearNamedFramebufferuiv(GLuint framebuffer, GLenum buffer, GLint drawbuffer, const GLuint* value)")
    void ClearNamedFramebufferuiv(int framebuffer, int buffer, int drawbuffer, @FFMNullable MemorySegment value);

    @FFMDefinition("void glClearNamedFramebufferfv(GLuint framebuffer, GLenum buffer, GLint drawbuffer, const GLfloat* value)")
    void ClearNamedFramebufferfv(int framebuffer, int buffer, int drawbuffer, @FFMNullable MemorySegment value);

    @FFMDefinition("void glClearNamedFramebufferfi(GLuint framebuffer, GLenum buffer, GLint drawbuffer, GLfloat depth, GLint stencil)")
    void ClearNamedFramebufferfi(int framebuffer, int buffer, int drawbuffer, float depth, int stencil);

    @FFMDefinition("void glBlitNamedFramebuffer(GLuint readFramebuffer, GLuint drawFramebuffer, GLint srcX0, GLint srcY0, GLint srcX1, GLint srcY1, GLint dstX0, GLint dstY0, GLint dstX1, GLint dstY1, GLbitfield mask, GLenum filter)")
    void BlitNamedFramebuffer(int readFramebuffer, int drawFramebuffer, int srcX0, int srcY0, int srcX1, int srcY1, int dstX0, int dstY0, int dstX1, int dstY1, int mask, int filter);

    @FFMDefinition("GLenum glCheckNamedFramebufferStatus(GLuint framebuffer, GLenum target)")
    int CheckNamedFramebufferStatus(int framebuffer, int target);

    @FFMDefinition("void glGetNamedFramebufferParameteriv(GLuint framebuffer, GLenum pname, GLint* param)")
    void GetNamedFramebufferParameteriv(int framebuffer, int pname, @FFMNullable MemorySegment param);

    @FFMDefinition("void glGetNamedFramebufferAttachmentParameteriv(GLuint framebuffer, GLenum attachment, GLenum pname, GLint* params)")
    void GetNamedFramebufferAttachmentParameteriv(int framebuffer, int attachment, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glCreateRenderbuffers(GLsizei n, GLuint* renderbuffers)")
    void CreateRenderbuffers(int n, @FFMNullable MemorySegment renderbuffers);

    @FFMDefinition("void glNamedRenderbufferStorage(GLuint renderbuffer, GLenum internalformat, GLsizei width, GLsizei height)")
    void NamedRenderbufferStorage(int renderbuffer, int internalformat, int width, int height);

    @FFMDefinition("void glNamedRenderbufferStorageMultisample(GLuint renderbuffer, GLsizei samples, GLenum internalformat, GLsizei width, GLsizei height)")
    void NamedRenderbufferStorageMultisample(int renderbuffer, int samples, int internalformat, int width, int height);

    @FFMDefinition("void glGetNamedRenderbufferParameteriv(GLuint renderbuffer, GLenum pname, GLint* params)")
    void GetNamedRenderbufferParameteriv(int renderbuffer, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glCreateTextures(GLenum target, GLsizei n, GLuint* textures)")
    void CreateTextures(int target, int n, @FFMNullable MemorySegment textures);

    @FFMDefinition("void glTextureBuffer(GLuint texture, GLenum internalformat, GLuint buffer)")
    void TextureBuffer(int texture, int internalformat, int buffer);

    @FFMDefinition("void glTextureBufferRange(GLuint texture, GLenum internalformat, GLuint buffer, GLintptr offset, GLsizeiptr size)")
    void TextureBufferRange(int texture, int internalformat, int buffer, long offset, long size);

    @FFMDefinition("void glTextureStorage1D(GLuint texture, GLsizei levels, GLenum internalformat, GLsizei width)")
    void TextureStorage1D(int texture, int levels, int internalformat, int width);

    @FFMDefinition("void glTextureStorage2D(GLuint texture, GLsizei levels, GLenum internalformat, GLsizei width, GLsizei height)")
    void TextureStorage2D(int texture, int levels, int internalformat, int width, int height);

    @FFMDefinition("void glTextureStorage3D(GLuint texture, GLsizei levels, GLenum internalformat, GLsizei width, GLsizei height, GLsizei depth)")
    void TextureStorage3D(int texture, int levels, int internalformat, int width, int height, int depth);

    @FFMDefinition("void glTextureStorage2DMultisample(GLuint texture, GLsizei samples, GLenum internalformat, GLsizei width, GLsizei height, GLboolean fixedsamplelocations)")
    void TextureStorage2DMultisample(int texture, int samples, int internalformat, int width, int height, boolean fixedsamplelocations);

    @FFMDefinition("void glTextureStorage3DMultisample(GLuint texture, GLsizei samples, GLenum internalformat, GLsizei width, GLsizei height, GLsizei depth, GLboolean fixedsamplelocations)")
    void TextureStorage3DMultisample(int texture, int samples, int internalformat, int width, int height, int depth, boolean fixedsamplelocations);

    @FFMDefinition("void glTextureSubImage1D(GLuint texture, GLint level, GLint xoffset, GLsizei width, GLenum format, GLenum type, const void* pixels)")
    void TextureSubImage1D(int texture, int level, int xoffset, int width, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glTextureSubImage2D(GLuint texture, GLint level, GLint xoffset, GLint yoffset, GLsizei width, GLsizei height, GLenum format, GLenum type, const void* pixels)")
    void TextureSubImage2D(int texture, int level, int xoffset, int yoffset, int width, int height, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glTextureSubImage3D(GLuint texture, GLint level, GLint xoffset, GLint yoffset, GLint zoffset, GLsizei width, GLsizei height, GLsizei depth, GLenum format, GLenum type, const void* pixels)")
    void TextureSubImage3D(int texture, int level, int xoffset, int yoffset, int zoffset, int width, int height, int depth, int format, int type, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glCompressedTextureSubImage1D(GLuint texture, GLint level, GLint xoffset, GLsizei width, GLenum format, GLsizei imageSize, const void* data)")
    void CompressedTextureSubImage1D(int texture, int level, int xoffset, int width, int format, int imageSize, @FFMNullable MemorySegment data);

    @FFMDefinition("void glCompressedTextureSubImage2D(GLuint texture, GLint level, GLint xoffset, GLint yoffset, GLsizei width, GLsizei height, GLenum format, GLsizei imageSize, const void* data)")
    void CompressedTextureSubImage2D(int texture, int level, int xoffset, int yoffset, int width, int height, int format, int imageSize, @FFMNullable MemorySegment data);

    @FFMDefinition("void glCompressedTextureSubImage3D(GLuint texture, GLint level, GLint xoffset, GLint yoffset, GLint zoffset, GLsizei width, GLsizei height, GLsizei depth, GLenum format, GLsizei imageSize, const void* data)")
    void CompressedTextureSubImage3D(int texture, int level, int xoffset, int yoffset, int zoffset, int width, int height, int depth, int format, int imageSize, @FFMNullable MemorySegment data);

    @FFMDefinition("void glCopyTextureSubImage1D(GLuint texture, GLint level, GLint xoffset, GLint x, GLint y, GLsizei width)")
    void CopyTextureSubImage1D(int texture, int level, int xoffset, int x, int y, int width);

    @FFMDefinition("void glCopyTextureSubImage2D(GLuint texture, GLint level, GLint xoffset, GLint yoffset, GLint x, GLint y, GLsizei width, GLsizei height)")
    void CopyTextureSubImage2D(int texture, int level, int xoffset, int yoffset, int x, int y, int width, int height);

    @FFMDefinition("void glCopyTextureSubImage3D(GLuint texture, GLint level, GLint xoffset, GLint yoffset, GLint zoffset, GLint x, GLint y, GLsizei width, GLsizei height)")
    void CopyTextureSubImage3D(int texture, int level, int xoffset, int yoffset, int zoffset, int x, int y, int width, int height);

    @FFMDefinition("void glTextureParameterf(GLuint texture, GLenum pname, GLfloat param)")
    void TextureParameterf(int texture, int pname, float param);

    @FFMDefinition("void glTextureParameterfv(GLuint texture, GLenum pname, const GLfloat* param)")
    void TextureParameterfv(int texture, int pname, @FFMNullable MemorySegment param);

    @FFMDefinition("void glTextureParameteri(GLuint texture, GLenum pname, GLint param)")
    void TextureParameteri(int texture, int pname, int param);

    @FFMDefinition("void glTextureParameterIiv(GLuint texture, GLenum pname, const GLint* params)")
    void TextureParameterIiv(int texture, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glTextureParameterIuiv(GLuint texture, GLenum pname, const GLuint* params)")
    void TextureParameterIuiv(int texture, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glTextureParameteriv(GLuint texture, GLenum pname, const GLint* param)")
    void TextureParameteriv(int texture, int pname, @FFMNullable MemorySegment param);

    @FFMDefinition("void glGenerateTextureMipmap(GLuint texture)")
    void GenerateTextureMipmap(int texture);

    @FFMDefinition("void glBindTextureUnit(GLuint unit, GLuint texture)")
    void BindTextureUnit(int unit, int texture);

    @FFMDefinition("void glGetTextureImage(GLuint texture, GLint level, GLenum format, GLenum type, GLsizei bufSize, void* pixels)")
    void GetTextureImage(int texture, int level, int format, int type, int bufSize, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glGetCompressedTextureImage(GLuint texture, GLint level, GLsizei bufSize, void* pixels)")
    void GetCompressedTextureImage(int texture, int level, int bufSize, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glGetTextureLevelParameterfv(GLuint texture, GLint level, GLenum pname, GLfloat* params)")
    void GetTextureLevelParameterfv(int texture, int level, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetTextureLevelParameteriv(GLuint texture, GLint level, GLenum pname, GLint* params)")
    void GetTextureLevelParameteriv(int texture, int level, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetTextureParameterfv(GLuint texture, GLenum pname, GLfloat* params)")
    void GetTextureParameterfv(int texture, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetTextureParameterIiv(GLuint texture, GLenum pname, GLint* params)")
    void GetTextureParameterIiv(int texture, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetTextureParameterIuiv(GLuint texture, GLenum pname, GLuint* params)")
    void GetTextureParameterIuiv(int texture, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetTextureParameteriv(GLuint texture, GLenum pname, GLint* params)")
    void GetTextureParameteriv(int texture, int pname, @FFMNullable MemorySegment params);

    @FFMDefinition("void glCreateVertexArrays(GLsizei n, GLuint* arrays)")
    void CreateVertexArrays(int n, @FFMNullable MemorySegment arrays);

    @FFMDefinition("void glDisableVertexArrayAttrib(GLuint vaobj, GLuint index)")
    void DisableVertexArrayAttrib(int vaobj, int index);

    @FFMDefinition("void glEnableVertexArrayAttrib(GLuint vaobj, GLuint index)")
    void EnableVertexArrayAttrib(int vaobj, int index);

    @FFMDefinition("void glVertexArrayElementBuffer(GLuint vaobj, GLuint buffer)")
    void VertexArrayElementBuffer(int vaobj, int buffer);

    @FFMDefinition("void glVertexArrayVertexBuffer(GLuint vaobj, GLuint bindingindex, GLuint buffer, GLintptr offset, GLsizei stride)")
    void VertexArrayVertexBuffer(int vaobj, int bindingindex, int buffer, long offset, int stride);

    @FFMDefinition("void glVertexArrayVertexBuffers(GLuint vaobj, GLuint first, GLsizei count, const GLuint* buffers, const GLintptr* offsets, const GLsizei* strides)")
    void VertexArrayVertexBuffers(int vaobj, int first, int count, @FFMNullable MemorySegment buffers, @FFMNullable MemorySegment offsets, @FFMNullable MemorySegment strides);

    @FFMDefinition("void glVertexArrayAttribBinding(GLuint vaobj, GLuint attribindex, GLuint bindingindex)")
    void VertexArrayAttribBinding(int vaobj, int attribindex, int bindingindex);

    @FFMDefinition("void glVertexArrayAttribFormat(GLuint vaobj, GLuint attribindex, GLint size, GLenum type, GLboolean normalized, GLuint relativeoffset)")
    void VertexArrayAttribFormat(int vaobj, int attribindex, int size, int type, boolean normalized, int relativeoffset);

    @FFMDefinition("void glVertexArrayAttribIFormat(GLuint vaobj, GLuint attribindex, GLint size, GLenum type, GLuint relativeoffset)")
    void VertexArrayAttribIFormat(int vaobj, int attribindex, int size, int type, int relativeoffset);

    @FFMDefinition("void glVertexArrayAttribLFormat(GLuint vaobj, GLuint attribindex, GLint size, GLenum type, GLuint relativeoffset)")
    void VertexArrayAttribLFormat(int vaobj, int attribindex, int size, int type, int relativeoffset);

    @FFMDefinition("void glVertexArrayBindingDivisor(GLuint vaobj, GLuint bindingindex, GLuint divisor)")
    void VertexArrayBindingDivisor(int vaobj, int bindingindex, int divisor);

    @FFMDefinition("void glGetVertexArrayiv(GLuint vaobj, GLenum pname, GLint* param)")
    void GetVertexArrayiv(int vaobj, int pname, @FFMNullable MemorySegment param);

    @FFMDefinition("void glGetVertexArrayIndexediv(GLuint vaobj, GLuint index, GLenum pname, GLint* param)")
    void GetVertexArrayIndexediv(int vaobj, int index, int pname, @FFMNullable MemorySegment param);

    @FFMDefinition("void glGetVertexArrayIndexed64iv(GLuint vaobj, GLuint index, GLenum pname, GLint64* param)")
    void GetVertexArrayIndexed64iv(int vaobj, int index, int pname, @FFMNullable MemorySegment param);

    @FFMDefinition("void glCreateSamplers(GLsizei n, GLuint* samplers)")
    void CreateSamplers(int n, @FFMNullable MemorySegment samplers);

    @FFMDefinition("void glCreateProgramPipelines(GLsizei n, GLuint* pipelines)")
    void CreateProgramPipelines(int n, @FFMNullable MemorySegment pipelines);

    @FFMDefinition("void glCreateQueries(GLenum target, GLsizei n, GLuint* ids)")
    void CreateQueries(int target, int n, @FFMNullable MemorySegment ids);

    @FFMDefinition("void glGetQueryBufferObjecti64v(GLuint id, GLuint buffer, GLenum pname, GLintptr offset)")
    void GetQueryBufferObjecti64v(int id, int buffer, int pname, long offset);

    @FFMDefinition("void glGetQueryBufferObjectiv(GLuint id, GLuint buffer, GLenum pname, GLintptr offset)")
    void GetQueryBufferObjectiv(int id, int buffer, int pname, long offset);

    @FFMDefinition("void glGetQueryBufferObjectui64v(GLuint id, GLuint buffer, GLenum pname, GLintptr offset)")
    void GetQueryBufferObjectui64v(int id, int buffer, int pname, long offset);

    @FFMDefinition("void glGetQueryBufferObjectuiv(GLuint id, GLuint buffer, GLenum pname, GLintptr offset)")
    void GetQueryBufferObjectuiv(int id, int buffer, int pname, long offset);

    @FFMDefinition("void glMemoryBarrierByRegion(GLbitfield barriers)")
    void MemoryBarrierByRegion(int barriers);

    @FFMDefinition("void glGetTextureSubImage(GLuint texture, GLint level, GLint xoffset, GLint yoffset, GLint zoffset, GLsizei width, GLsizei height, GLsizei depth, GLenum format, GLenum type, GLsizei bufSize, void* pixels)")
    void GetTextureSubImage(int texture, int level, int xoffset, int yoffset, int zoffset, int width, int height, int depth, int format, int type, int bufSize, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glGetCompressedTextureSubImage(GLuint texture, GLint level, GLint xoffset, GLint yoffset, GLint zoffset, GLsizei width, GLsizei height, GLsizei depth, GLsizei bufSize, void* pixels)")
    void GetCompressedTextureSubImage(int texture, int level, int xoffset, int yoffset, int zoffset, int width, int height, int depth, int bufSize, @FFMNullable MemorySegment pixels);

    @FFMDefinition("GLenum glGetGraphicsResetStatus()")
    int GetGraphicsResetStatus();

    @FFMDefinition("void glGetnCompressedTexImage(GLenum target, GLint lod, GLsizei bufSize, void* pixels)")
    void GetnCompressedTexImage(int target, int lod, int bufSize, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glGetnTexImage(GLenum target, GLint level, GLenum format, GLenum type, GLsizei bufSize, void* pixels)")
    void GetnTexImage(int target, int level, int format, int type, int bufSize, @FFMNullable MemorySegment pixels);

    @FFMDefinition("void glGetnUniformdv(GLuint program, GLint location, GLsizei bufSize, GLdouble* params)")
    void GetnUniformdv(int program, int location, int bufSize, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetnUniformfv(GLuint program, GLint location, GLsizei bufSize, GLfloat* params)")
    void GetnUniformfv(int program, int location, int bufSize, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetnUniformiv(GLuint program, GLint location, GLsizei bufSize, GLint* params)")
    void GetnUniformiv(int program, int location, int bufSize, @FFMNullable MemorySegment params);

    @FFMDefinition("void glGetnUniformuiv(GLuint program, GLint location, GLsizei bufSize, GLuint* params)")
    void GetnUniformuiv(int program, int location, int bufSize, @FFMNullable MemorySegment params);

    @FFMDefinition("void glReadnPixels(GLint x, GLint y, GLsizei width, GLsizei height, GLenum format, GLenum type, GLsizei bufSize, void* data)")
    void ReadnPixels(int x, int y, int width, int height, int format, int type, int bufSize, @FFMNullable MemorySegment data);

    @FFMDefinition("void glTextureBarrier()")
    void TextureBarrier();

}
