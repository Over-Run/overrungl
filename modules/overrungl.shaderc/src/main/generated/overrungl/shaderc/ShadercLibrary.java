// This file is auto-generated. DO NOT EDIT!
package overrungl.shaderc;
import java.lang.foreign.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.function.*;
import static org.lwjgl.system.ffm.FFM.*;

/// Accessor of symbol lookup of module `shaderc`.
public final class ShadercLibrary {
    private static SymbolLookup customLookup;
    private ShadercLibrary() {}

    static {
        var cfg = ffmConfigBuilder(MethodHandles.lookup()).build();
        ffmConfig(overrungl.shaderc.ShadercIncludeResolveFn.class, cfg);
        ffmConfig(overrungl.shaderc.ShadercIncludeResultReleaseFn.class, cfg);
        ffmConfig(overrungl.shaderc.ShadercIncludeResult.class, cfg);
    }

    /// Initializes this class.
    public static void init() {}

    /// {@return a supplier of the default symbol lookup which tries loading from local and classpath}
    ///
    /// The returned supplier tries loading each time when invoking `get`.
    public static Supplier<SymbolLookup> defaultLookupSupplier() {
        return () -> name -> {
            long address = org.lwjgl.util.shaderc.Shaderc.getLibrary().getFunctionAddress(name);
            return address == 0L ? Optional.empty() : Optional.of(MemorySegment.ofAddress(address));
        };
    }

    /// Sets a custom symbol lookup for module `shaderc`.
    ///
    /// This doesn't take effect if `ShadercLibrary::lookup()` had been invoked.
    /// @param lookup the custom symbol lookup
    public static void useLookup(SymbolLookup lookup) { customLookup = lookup; }

    /// {@return the symbol lookup to be used for module `shaderc`}
    public static SymbolLookup lookup() {
        final class Holder {
            static final SymbolLookup lookup = customLookup != null ? customLookup : defaultLookupSupplier().get();
        }
        return Holder.lookup;
    }
}
