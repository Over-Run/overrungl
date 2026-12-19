// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_fragment_shading_rate`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTFragmentShadingRate {
    public static final int GL_SHADING_RATE_1X1_PIXELS_EXT = 0x96A6;
    public static final int GL_SHADING_RATE_1X2_PIXELS_EXT = 0x96A7;
    public static final int GL_SHADING_RATE_2X1_PIXELS_EXT = 0x96A8;
    public static final int GL_SHADING_RATE_2X2_PIXELS_EXT = 0x96A9;
    public static final int GL_SHADING_RATE_1X4_PIXELS_EXT = 0x96AA;
    public static final int GL_SHADING_RATE_4X1_PIXELS_EXT = 0x96AB;
    public static final int GL_SHADING_RATE_4X2_PIXELS_EXT = 0x96AC;
    public static final int GL_SHADING_RATE_2X4_PIXELS_EXT = 0x96AD;
    public static final int GL_SHADING_RATE_4X4_PIXELS_EXT = 0x96AE;
    public static final int GL_SHADING_RATE_EXT = 0x96D0;
    public static final int GL_SHADING_RATE_ATTACHMENT_EXT = 0x96D1;
    public static final int GL_FRAGMENT_SHADING_RATE_COMBINER_OP_KEEP_EXT = 0x96D2;
    public static final int GL_FRAGMENT_SHADING_RATE_COMBINER_OP_REPLACE_EXT = 0x96D3;
    public static final int GL_FRAGMENT_SHADING_RATE_COMBINER_OP_MIN_EXT = 0x96D4;
    public static final int GL_FRAGMENT_SHADING_RATE_COMBINER_OP_MAX_EXT = 0x96D5;
    public static final int GL_FRAGMENT_SHADING_RATE_COMBINER_OP_MUL_EXT = 0x96D6;
    public static final int GL_MIN_FRAGMENT_SHADING_RATE_ATTACHMENT_TEXEL_WIDTH_EXT = 0x96D7;
    public static final int GL_MAX_FRAGMENT_SHADING_RATE_ATTACHMENT_TEXEL_WIDTH_EXT = 0x96D8;
    public static final int GL_MIN_FRAGMENT_SHADING_RATE_ATTACHMENT_TEXEL_HEIGHT_EXT = 0x96D9;
    public static final int GL_MAX_FRAGMENT_SHADING_RATE_ATTACHMENT_TEXEL_HEIGHT_EXT = 0x96DA;
    public static final int GL_MAX_FRAGMENT_SHADING_RATE_ATTACHMENT_TEXEL_ASPECT_RATIO_EXT = 0x96DB;
    public static final int GL_MAX_FRAGMENT_SHADING_RATE_ATTACHMENT_LAYERS_EXT = 0x96DC;
    public static final int GL_FRAGMENT_SHADING_RATE_WITH_SHADER_DEPTH_STENCIL_WRITES_SUPPORTED_EXT = 0x96DD;
    public static final int GL_FRAGMENT_SHADING_RATE_WITH_SAMPLE_MASK_SUPPORTED_EXT = 0x96DE;
    public static final int GL_FRAGMENT_SHADING_RATE_ATTACHMENT_WITH_DEFAULT_FRAMEBUFFER_SUPPORTED_EXT = 0x96DF;
    public static final int GL_FRAGMENT_SHADING_RATE_NON_TRIVIAL_COMBINERS_SUPPORTED_EXT = 0x8F6F;
    public static final int GL_FRAGMENT_SHADING_RATE_PRIMITIVE_RATE_WITH_MULTI_VIEWPORT_SUPPORTED_EXT = 0x9780;

    @FFMDefinition("void glGetFragmentShadingRatesEXT(GLsizei samples, GLsizei maxCount, GLsizei* count, GLenum* shadingRates)")
    void GetFragmentShadingRatesEXT(int samples, int maxCount, @FFMNullable MemorySegment count, @FFMNullable MemorySegment shadingRates);

    @FFMDefinition("void glShadingRateEXT(GLenum rate)")
    void ShadingRateEXT(int rate);

    @FFMDefinition("void glShadingRateCombinerOpsEXT(GLenum combinerOp0, GLenum combinerOp1)")
    void ShadingRateCombinerOpsEXT(int combinerOp0, int combinerOp1);

    @FFMDefinition("void glFramebufferShadingRateEXT(GLenum target, GLenum attachment, GLuint texture, GLint baseLayer, GLsizei numLayers, GLsizei texelWidth, GLsizei texelHeight)")
    void FramebufferShadingRateEXT(int target, int attachment, int texture, int baseLayer, int numLayers, int texelWidth, int texelHeight);

}
