// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;
import java.lang.foreign.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.function.*;
import static org.lwjgl.system.ffm.FFM.*;

/// Accessor of symbol lookup of module `stb`.
public final class STBLibrary {
    private static SymbolLookup customLookup;
    private STBLibrary() {}

    static {
        var cfg = ffmConfigBuilder(MethodHandles.lookup()).build();
        ffmConfig(overrungl.stb.STBIIORead.class, cfg);
        ffmConfig(overrungl.stb.STBIIOSkip.class, cfg);
        ffmConfig(overrungl.stb.STBIIOEof.class, cfg);
        ffmConfig(overrungl.stb.STBIIOCallbacks.class, cfg);
        ffmConfig(overrungl.stb.STBIRInputCallback.class, cfg);
        ffmConfig(overrungl.stb.STBIROutputCallback.class, cfg);
        ffmConfig(overrungl.stb.STBIRKernelCallback.class, cfg);
        ffmConfig(overrungl.stb.STBIRSupportCallback.class, cfg);
        ffmConfig(overrungl.stb.STBIR_RESIZE.class, cfg);
        ffmConfig(overrungl.stb.STBIWriteFunc.class, cfg);
        ffmConfig(overrungl.stb.STBRPRect.class, cfg);
        ffmConfig(overrungl.stb.STBRPNode.class, cfg);
        ffmConfig(overrungl.stb.STBRPContext.class, cfg);
        ffmConfig(overrungl.stb.STBTT__buf.class, cfg);
        ffmConfig(overrungl.stb.STBTTBakedChar.class, cfg);
        ffmConfig(overrungl.stb.STBTTAlignedQuad.class, cfg);
        ffmConfig(overrungl.stb.STBTTPackedChar.class, cfg);
        ffmConfig(overrungl.stb.STBTTPackRange.class, cfg);
        ffmConfig(overrungl.stb.STBTTFontInfo.class, cfg);
        ffmConfig(overrungl.stb.STBTTKerningEntry.class, cfg);
        ffmConfig(overrungl.stb.STBTTVertex.class, cfg);
        ffmConfig(overrungl.stb.STBTT__bitmap.class, cfg);
        ffmConfig(overrungl.stb.STBVorbisAlloc.class, cfg);
        ffmConfig(overrungl.stb.STBVorbisInfo.class, cfg);
        ffmConfig(overrungl.stb.STBVorbisComment.class, cfg);
    }

    /// Initializes this class.
    public static void init() {}

    /// {@return a supplier of the default symbol lookup which tries loading from local and classpath}
    ///
    /// The returned supplier tries loading each time when invoking `get`.
    public static Supplier<SymbolLookup> defaultLookupSupplier() {
        return () -> {
            org.lwjgl.stb.STBPerlin.stb_perlin_noise3(0, 0, 0, 0, 0, 0);
            return SymbolLookup.loaderLookup();
        };
    }

    /// Sets a custom symbol lookup for module `stb`.
    ///
    /// This doesn't take effect if `STBLibrary::lookup()` had been invoked.
    /// @param lookup the custom symbol lookup
    public static void useLookup(SymbolLookup lookup) { customLookup = lookup; }

    /// {@return the symbol lookup to be used for module `stb`}
    public static SymbolLookup lookup() {
        final class Holder {
            static final SymbolLookup lookup = customLookup != null ? customLookup : defaultLookupSupplier().get();
        }
        return Holder.lookup;
    }
}
