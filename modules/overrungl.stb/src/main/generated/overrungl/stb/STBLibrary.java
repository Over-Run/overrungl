// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;
import overrungl.OverrunGL;
import overrungl.internal.RuntimeHelper;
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
        ffmConfig(STBLibrary.class.getClassLoader().getDefinedPackage("overrungl.stb"), cfg);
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
