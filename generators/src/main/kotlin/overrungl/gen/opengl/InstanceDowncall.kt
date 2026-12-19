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

package overrungl.gen.opengl

import overrungl.gen.commentedFileHeader
import overrungl.gen.file.DefinitionFunction
import overrungl.gen.file.writeFunctionNew
import overrungl.gen.writeString
import java.nio.file.Path
import kotlin.io.path.createParentDirectories

class InstanceDowncall(
    private val packageName: String,
    private val name: String,
    private val description: String,
    action: InstanceDowncall.() -> Unit
) {
    private val extends = mutableListOf<String>()
    private val fields = mutableListOf<InstanceDowncallField>()
    val handleFields = mutableListOf<InstanceDowncallField>()
    val pfnFields = mutableListOf<InstanceDowncallField>()
    private val methods = mutableListOf<DefinitionFunction>()

    init {
        action()
    }

    fun extends(name: String) {
        extends.add(name)
    }

    fun field(field: InstanceDowncallField) {
        if (fields.none { it.name == field.name })
            fields.add(field)
    }

    fun method(method: DefinitionFunction) {
        methods.add(method)
    }

    fun write(targetPath: Path) {
        val path = targetPath.resolve("src/main/generated/${packageName.replace('.', '/')}/$name.java")
            .createParentDirectories()
        val sb = StringBuilder()

        sb.appendLine(commentedFileHeader)
        sb.appendLine("package $packageName;")
        sb.appendLine(
            """
                    import java.lang.foreign.*;
                    import java.lang.invoke.*;
                    import org.jspecify.annotations.*;
                    import overrungl.util.*;
                    import org.lwjgl.system.ffm.*;
            """.trimIndent()
        )
        if (packageName != openglPackage) sb.appendLine("import overrungl.opengl.*;")
        sb.appendLine("import static overrungl.internal.RuntimeHelper.*;")
        sb.appendLine("/// $description")
        sb.appendLine("@FFMCharset(FFMCharset.Type.UTF8)")
        sb.appendLine("@FFMPrefix(\"gl\")")
        sb.appendLine("@NullMarked")
        sb.append("public interface $name")
        if (extends.isNotEmpty()) {
            sb.append(" extends ")
            sb.append(extends.joinToString(", "))
        }
        sb.appendLine(" {")

        // fields
        fun writeFields(list: List<InstanceDowncallField>, indent: Int) {
            list.forEach {
                sb.append(" ".repeat(indent))
                if (it.modifier != null) {
                    sb.append(it.modifier)
                }
                sb.append(" ${it.type} ${it.name}")
                if (it.value != null) {
                    sb.append(" = ${it.value}")
                }
                sb.appendLine(";")
            }
        }
        writeFields(fields, 4)
        sb.appendLine()

        // methods
        methods.forEach { m ->
            sb.writeFunctionNew(m, "gl")
        }

        sb.appendLine("}")

        writeString(path, sb.toString())
    }
}

data class InstanceDowncallField(
    val modifier: String?,
    val type: String,
    val name: String,
    val value: String? = null,
)
