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

import overrungl.gen.file.DefinitionFile
import overrungl.gen.file.char_boolean
import overrungl.gen.file.registerDefType
import java.nio.file.Path

const val alPackage = "overrungl.openal"

fun generateAl(path: Path) {
    registerDefType("ALboolean", char_boolean.copy(originalName = "ALboolean"))
    registerDefType("ALCboolean", char_boolean.copy(originalName = "ALCboolean"))

    val al = DefinitionFile("al.gen")
    val alc = DefinitionFile("alc.gen")
    val alext = DefinitionFile("alext.gen")
    al.compile(
        alPackage,
        "AL",
        libraryClass = "OpenALLibrary",
        targetPath = path,
        prefix = "al",
        isNew = true,
        customCode =
            """
    default int GenSources() {
        try (var stack = org.lwjgl.system.SegmentStack.stackPush()) {
            var p = stack.allocate(ValueLayout.JAVA_INT);
            GenSources(1, p);
            return p.get(ValueLayout.JAVA_INT, 0);
        }
    }

    default void DeleteSources(int source) {
        try (var stack = org.lwjgl.system.SegmentStack.stackPush()) {
            DeleteSources(1, stack.allocateFrom(ValueLayout.JAVA_INT, source));
        }
    }

    default int GenBuffers() {
        try (var stack = org.lwjgl.system.SegmentStack.stackPush()) {
            var p = stack.allocate(ValueLayout.JAVA_INT);
            GenBuffers(1, p);
            return p.get(ValueLayout.JAVA_INT, 0);
        }
    }

    default void DeleteBuffers(int buffer) {
        try (var stack = org.lwjgl.system.SegmentStack.stackPush()) {
            DeleteBuffers(1, stack.allocateFrom(ValueLayout.JAVA_INT, buffer));
        }
    }
            """.trimIndent().prependIndent("    ")
    )
    alc.compile(
        alPackage,
        "ALC",
        libraryClass = "OpenALLibrary",
        targetPath = path,
        prefix = "alc",
        isNew = true
    )
    alext.compile(
        alPackage,
        "ALExt",
        libraryClass = "OpenALLibrary",
        targetPath = path,
        prefix = "al",
        isNew = true
    )

    generateLookupAccessor(
        packageName = alPackage,
        className = "OpenALLibrary",
        moduleName = "openal",
        lwjglLib = "org.lwjgl.openal.ALC.getFunctionProvider()",
        targetPath = path
    )
}
