// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;
import java.lang.foreign.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.function.*;
import static org.lwjgl.system.ffm.FFM.*;

/// Accessor of symbol lookup of module `glfw`.
public final class GLFWLibrary {
    private static SymbolLookup customLookup;
    private GLFWLibrary() {}

    static {
        var cfg = ffmConfigBuilder(MethodHandles.lookup()).build();
        ffmConfig(overrungl.glfw.GLFWAllocateFun.class, cfg);
        ffmConfig(overrungl.glfw.GLFWReallocateFun.class, cfg);
        ffmConfig(overrungl.glfw.GLFWDeallocateFun.class, cfg);
        ffmConfig(overrungl.glfw.GLFWErrorFun.class, cfg);
        ffmConfig(overrungl.glfw.GLFWWindowPosFun.class, cfg);
        ffmConfig(overrungl.glfw.GLFWWindowSizeFun.class, cfg);
        ffmConfig(overrungl.glfw.GLFWWindowCloseFun.class, cfg);
        ffmConfig(overrungl.glfw.GLFWWindowRefreshFun.class, cfg);
        ffmConfig(overrungl.glfw.GLFWWindowFocusFun.class, cfg);
        ffmConfig(overrungl.glfw.GLFWWindowIconifyFun.class, cfg);
        ffmConfig(overrungl.glfw.GLFWWindowMaximizeFun.class, cfg);
        ffmConfig(overrungl.glfw.GLFWFramebufferSizeFun.class, cfg);
        ffmConfig(overrungl.glfw.GLFWWindowContentScaleFun.class, cfg);
        ffmConfig(overrungl.glfw.GLFWMouseButtonFun.class, cfg);
        ffmConfig(overrungl.glfw.GLFWCursorPosFun.class, cfg);
        ffmConfig(overrungl.glfw.GLFWCursorEnterFun.class, cfg);
        ffmConfig(overrungl.glfw.GLFWScrollFun.class, cfg);
        ffmConfig(overrungl.glfw.GLFWKeyFun.class, cfg);
        ffmConfig(overrungl.glfw.GLFWCharFun.class, cfg);
        ffmConfig(overrungl.glfw.GLFWDropFun.class, cfg);
        ffmConfig(overrungl.glfw.GLFWMonitorFun.class, cfg);
        ffmConfig(overrungl.glfw.GLFWJoystickFun.class, cfg);
        ffmConfig(overrungl.glfw.GLFWVidMode.class, cfg);
        ffmConfig(overrungl.glfw.GLFWGammaRamp.class, cfg);
        ffmConfig(overrungl.glfw.GLFWImage.class, cfg);
        ffmConfig(overrungl.glfw.GLFWGamepadState.class, cfg);
        ffmConfig(overrungl.glfw.GLFWAllocator.class, cfg);
    }

    /// Initializes this class.
    public static void init() {}

    /// {@return a supplier of the default symbol lookup which tries loading from local and classpath}
    ///
    /// The returned supplier tries loading each time when invoking `get`.
    public static Supplier<SymbolLookup> defaultLookupSupplier() {
        return () -> name -> {
            long address = org.lwjgl.glfw.GLFW.getLibrary().getFunctionAddress(name);
            return address == 0L ? Optional.empty() : Optional.of(MemorySegment.ofAddress(address));
        };
    }

    /// Sets a custom symbol lookup for module `glfw`.
    ///
    /// This doesn't take effect if `GLFWLibrary::lookup()` had been invoked.
    /// @param lookup the custom symbol lookup
    public static void useLookup(SymbolLookup lookup) { customLookup = lookup; }

    /// {@return the symbol lookup to be used for module `glfw`}
    public static SymbolLookup lookup() {
        final class Holder {
            static final SymbolLookup lookup = customLookup != null ? customLookup : defaultLookupSupplier().get();
        }
        return Holder.lookup;
    }
}
