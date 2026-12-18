/*
 * MIT License
 *
 * Copyright (c) 2025-2026 Overrun Organization
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

package overrungl.gen

import overrungl.gen.file.ffmPackages
import java.nio.file.Path
import kotlin.io.path.Path

fun generateLookupAccessor(
    packageName: String,
    className: String,
    moduleName: String,
    lwjglLib: String,
    targetPath: Path = Path("."),
    jni: String? = null
) {
    writeString(targetPath.resolve("src/main/generated/${packageName.replace('.', '/')}/$className.java"), buildString {
        appendLine(commentedFileHeader)
        appendLine(
            """
                package $packageName;
                import overrungl.OverrunGL;
                import overrungl.internal.RuntimeHelper;
                import java.lang.foreign.*;
                import java.lang.invoke.*;
                import java.util.*;
                import java.util.function.*;
                import static org.lwjgl.system.ffm.FFM.*;

                /// Accessor of symbol lookup of module `$moduleName`.
                public final class $className {
                    private static SymbolLookup customLookup;
                    private $className() {}

                    static {
                        var cfg = ffmConfigBuilder(MethodHandles.lookup()).build();
            """.trimIndent()
        )
        ffmPackages.forEach {
            appendLine("        ffmConfig($className.class.getClassLoader().getDefinedPackage(\"$it\"), cfg);")
        }
        appendLine("    }")
        appendLine()

        appendLine("    /// Initializes this class.")
        appendLine("    public static void init() {}")
        appendLine()

        appendLine(
            """
                |    /// {@return a supplier of the default symbol lookup which tries loading from local and classpath}
                |    ///
                |    /// The returned supplier tries loading each time when invoking `get`.
                |    public static Supplier<SymbolLookup> defaultLookupSupplier() {
            """.trimMargin()
        )
        if (jni == null) {
            appendLine(
                """
            |        return () -> name -> {
            |            long address = $lwjglLib.getFunctionAddress(name);
            |            return address == 0L ? Optional.empty() : Optional.of(MemorySegment.ofAddress(address));
            |        };
        """.trimMargin()
            )
        } else {
            appendLine(
                """
                    |        return () -> {
                    |            $jni
                    |            return SymbolLookup.loaderLookup();
                    |        };
                """.trimMargin()
            )
        }
        appendLine(
            """
            |    }
            |
            |    /// Sets a custom symbol lookup for module `$moduleName`.
            |    ///
            |    /// This doesn't take effect if `$className::lookup()` had been invoked.
            |    /// @param lookup the custom symbol lookup
            |    public static void useLookup(SymbolLookup lookup) { customLookup = lookup; }
            |
            |    /// {@return the symbol lookup to be used for module `$moduleName`}
            |    public static SymbolLookup lookup() {
            |        final class Holder {
            |            static final SymbolLookup lookup = customLookup != null ? customLookup : defaultLookupSupplier().get();
            |        }
            |        return Holder.lookup;
            |    }
            |}
        """.trimMargin()
        )
    })
    ffmPackages.clear()
}
