/*
 * MIT License
 *
 * Copyright (c) 2026 Overrun Organization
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

import io.github.overrun.codegen.base.GeneratedFileCache
import overrungl.gen.file.ffmTypes
import overrungl.gen.opengl.generateGl
import java.io.IOException
import java.nio.file.Files
import kotlin.io.path.Path

val cache: ScopedValue<GeneratedFileCache> = ScopedValue.newInstance()
private val baseDir = Path("modules/")
private val cacheFile = Path("generators/.generator-cache")

fun main() {
    println("Working directory: ${System.getProperty("user.dir")}")

    val cache1 = GeneratedFileCache.tryLoad(baseDir, cacheFile)
    ScopedValue.where(cache, cache1).run {
        val list = listOf(
            "modules/overrungl.glfw/" to ::generateGlfw,
            "modules/overrungl.nfd/" to ::generateNfd,
            "modules/overrungl.openal/" to ::generateAl,
            "modules/overrungl.opengl/" to ::generateGl,
            "modules/overrungl.shaderc/" to ::generateShaderc,
            "modules/overrungl.stb/" to ::generateStb,
            "modules/overrungl.vma/" to ::generateVma,
        )
        list.forEach { [path, func] ->
            func(Path(path))
            ffmTypes.clear()
        }
    }
    cache1.save()
    cache1.removedFiles().forEach {
        try {
            val path = baseDir.resolve(it)
            Files.delete(path)
            println("Deleted: $path")
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }
}
