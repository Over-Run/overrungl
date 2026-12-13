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

import org.lwjgl.glfw.GLFW
import java.lang.reflect.AccessFlag
import java.lang.reflect.Method
import java.nio.file.Path

fun generateGlfw(path: Path) {
    val functions = mutableListOf<Method>()
    val nFunctions = mutableListOf<Method>()
    GLFW::class.java.declaredMethods.forEach {
        if (it.accessFlags().contains(AccessFlag.PUBLIC)) {
            if (it.name.startsWith("glfw")) {
                functions.add(it)
            } else if (it.name.startsWith("nglfw")) {
                nFunctions.add(it)
            }
        }
    }
    functions.forEach { println(it) }
    nFunctions.forEach { println(it) }
}
