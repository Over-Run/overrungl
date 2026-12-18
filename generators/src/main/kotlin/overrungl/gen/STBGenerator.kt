/*
 * MIT License
 *
 * Copyright (c) 2024-2026 Overrun Organization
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
import overrungl.gen.file.int_boolean
import overrungl.gen.file.registerDefType
import java.nio.file.Path

const val stbPackage = "overrungl.stb"

fun generateStb(path: Path) {
    registerDefType("STBbool", int_boolean)
    DefinitionFile("stb_easy_font.gen").compile(
        stbPackage,
        "STBEasyFont",
        libraryClass = "STBLibrary",
        targetPath = path,
        prefix = "stb_easy_font_",
        isNew = true,
        jni = true
    )
    DefinitionFile("stb_image.gen").compile(
        stbPackage,
        "STBImage",
        libraryClass = "STBLibrary",
        targetPath = path,
        prefix = "stbi_",
        isNew = true,
        jni = true
    )
    DefinitionFile("stb_image_resize2.gen").compile(
        stbPackage,
        "STBImageResize2",
        libraryClass = "STBLibrary",
        targetPath = path,
        prefix = "stbir_",
        isNew = true,
        jni = true
    )
    DefinitionFile("stb_image_write.gen").compile(
        stbPackage,
        "STBImageWrite",
        libraryClass = "STBLibrary",
        targetPath = path,
        prefix = "stbi_",
        isNew = true,
        jni = true,
        customCode = """
        public static MemorySegment stbi_write_tga_with_rle() {
            return MemorySegment.ofBuffer(org.lwjgl.stb.STBImageWrite.stbi_write_tga_with_rle);
        }

        public static MemorySegment stbi_write_png_compression_level() {
            return MemorySegment.ofBuffer(org.lwjgl.stb.STBImageWrite.stbi_write_png_compression_level);
        }

        public static MemorySegment stbi_write_force_png_filter() {
            return MemorySegment.ofBuffer(org.lwjgl.stb.STBImageWrite.stbi_write_force_png_filter);
        }
    """.trimIndent().prependIndent("    ")
    )
    DefinitionFile("stb_perlin.gen").compile(
        stbPackage,
        "STBPerlin",
        libraryClass = "STBLibrary",
        targetPath = path,
        prefix = "stb_perlin_",
        isNew = true,
        jni = true
    )
    DefinitionFile("stb_rect_pack.gen").compile(
        stbPackage,
        "STBRectPack",
        libraryClass = "STBLibrary",
        targetPath = path,
        prefix = "stbrp_",
        isNew = true,
        jni = true
    )
    DefinitionFile("stb_truetype.gen").compile(
        stbPackage,
        "STBTrueType",
        libraryClass = "STBLibrary",
        targetPath = path,
        prefix = "stbtt_",
        isNew = true,
        jni = true,
        customCode = """
            public static float STBTT_POINT_SIZE(float x) {
                return -x;
            }
        """.trimIndent().prependIndent("    ")
    )
    DefinitionFile("stb_vorbis.gen").compile(
        stbPackage,
        "STBVorbis",
        libraryClass = "STBLibrary",
        targetPath = path,
        prefix = "stb_vorbis_",
        isNew = true,
        jni = true
    )

    generateLookupAccessor(
        packageName = stbPackage,
        className = "STBLibrary",
        moduleName = "stb",
        lwjglLib = "org.lwjgl.stb.STB.getLibrary()",
        targetPath = path,
        jni = "org.lwjgl.stb.STBPerlin.stb_perlin_noise3(0, 0, 0, 0, 0, 0);"
    )
}
