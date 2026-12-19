// This file is auto-generated. DO NOT EDIT!
package overrungl.openal;
import java.lang.foreign.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.function.*;
import static org.lwjgl.system.ffm.FFM.*;

/// Accessor of symbol lookup of module `openal`.
public final class OpenALLibrary {
    private static SymbolLookup customLookup;
    private OpenALLibrary() {}

    static {
        var cfg = ffmConfigBuilder(MethodHandles.lookup()).build();
        ffmConfig(overrungl.openal.ALFoldbackCallback.class, cfg);
        ffmConfig(overrungl.openal.ALEventProcSOFT.class, cfg);
        ffmConfig(overrungl.openal.ALBufferCallbackTypeSOFT.class, cfg);
        ffmConfig(overrungl.openal.ALDebugProcEXT.class, cfg);
        ffmConfig(overrungl.openal.ALCEventProcTypeSOFT.class, cfg);
    }

    /// Initializes this class.
    public static void init() {}

    /// {@return a supplier of the default symbol lookup which tries loading from local and classpath}
    ///
    /// The returned supplier tries loading each time when invoking `get`.
    public static Supplier<SymbolLookup> defaultLookupSupplier() {
        return () -> name -> {
            long address = org.lwjgl.openal.ALC.getFunctionProvider().getFunctionAddress(name);
            return address == 0L ? Optional.empty() : Optional.of(MemorySegment.ofAddress(address));
        };
    }

    /// Sets a custom symbol lookup for module `openal`.
    ///
    /// This doesn't take effect if `OpenALLibrary::lookup()` had been invoked.
    /// @param lookup the custom symbol lookup
    public static void useLookup(SymbolLookup lookup) { customLookup = lookup; }

    /// {@return the symbol lookup to be used for module `openal`}
    public static SymbolLookup lookup() {
        final class Holder {
            static final SymbolLookup lookup = customLookup != null ? customLookup : defaultLookupSupplier().get();
        }
        return Holder.lookup;
    }
}
