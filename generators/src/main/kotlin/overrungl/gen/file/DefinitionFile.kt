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

package overrungl.gen.file

import overrungl.gen.commentedFileHeader
import overrungl.gen.writeString
import java.nio.file.Path
import kotlin.io.path.Path
import kotlin.io.path.createParentDirectories

val compiledUpcallTypes = mutableListOf<String>()
val ffmTypes = mutableSetOf<String>()

/**
 * the definition file is often suffixed with `.gen`.
 *
 * `#define`: this is not a real preprocessor. it defines how the macro will be represented in java field.
 *
 * @author squid233
 * @since 0.1.0
 */
class DefinitionFile(filename: String? = null, rawSourceString: String? = null) {
    val interpreter: Interpreter = Interpreter()

    init {
        if (filename == null && rawSourceString == null) error("filename or source can't be null")
        if (filename != null && rawSourceString != null) error("filename and source can't be both nonnull")
        if (filename != null) {
            (ClassLoader.getSystemResourceAsStream(filename) ?: error("can't load file $filename")).bufferedReader()
                .use {
                    val tokens = Lexer(it.readText()).tokenize()
                    val parse = Parser(tokens).parse()
                    interpreter.interpret(parse)
                }
        } else if (rawSourceString != null) {
            val tokens = Lexer(rawSourceString).tokenize()
            val parse = Parser(tokens).parse()
            interpreter.interpret(parse)
        }
    }

    private fun compileUpcallNew(
        fallbackPackageName: String,
        className: String,
        upcallType: UpcallType,
        targetPath: Path
    ) {
        val packageName = upcallType.packageName ?: fallbackPackageName
        ffmTypes.add("$packageName.$className")
        val path = targetPath.resolve("src/main/generated/", packageName.replace('.', '/'), "$className.java")
        path.createParentDirectories()
        writeString(path, buildString {
            appendLine(
                """
                    |$commentedFileHeader
                    |package $packageName;
                    |
                    |import org.jspecify.annotations.*;
                    |import org.lwjgl.system.ffm.*;
                    |import java.lang.foreign.*;
                    |import static org.lwjgl.system.ffm.FFM.*;
                    |
                    |@FFMDefinition("${upcallType.originalName}")
                    |@FunctionalInterface
                    |public interface $className {
                    |    UpcallBinder<$className> $ = ffmUpcall($className.class);
                    |    ${upcallType.returnType.javaType} invoke(${
                    upcallType.parameters.joinToString { p ->
                        "${
                            p.javaTypename(
                                true
                            )
                        } ${p.name}"
                    }
                });
                    |}
                """.trimMargin()
            )
        })
    }

    private fun compileUpcall(
        fallbackPackageName: String,
        className: String,
        upcallType: UpcallType,
        targetPath: Path
    ) {
        val packageName = upcallType.packageName ?: fallbackPackageName
        val basePath = Path(packageName.replace('.', '/'), "$className.java")
        val path = targetPath.resolve("src/main/generated/").resolve(basePath)
        path.createParentDirectories()
        val sb = StringBuilder()
        sb.appendLine(commentedFileHeader)
        sb.appendLine(
            """
                |package $packageName;
                |
                |import java.lang.foreign.*;
                |import java.lang.invoke.*;
                |import overrungl.internal.*;
                |import overrungl.upcall.*;
                |import overrungl.util.*;
                |
                |/// ```
                |/// typedef ${upcallType.originalName};
                |/// ```
                |@FunctionalInterface
                |public interface $className extends Upcall {
            """.trimMargin()
        )

        // descriptor
        val hasDynamicValueType = upcallType.returnType is DynamicValueType
            || upcallType.parameters.any { it.memoryLayoutWithDimensions is DefTypeDynamicValueLayout }
        sb.appendLine("    /// The function descriptor.")
        sb.append("    FunctionDescriptor DESCRIPTOR = FunctionDescriptor.of")
        if (upcallType.returnType is VoidType) {
            sb.append("Void(")
        } else {
            sb.append("(${upcallType.returnType.memoryLayout.memoryLayout}")
            if (upcallType.parameters.isNotEmpty()) {
                sb.append(", ")
            }
        }
        sb.append(upcallType.parameters.joinToString { p -> p.memoryLayoutWithDimensions.memoryLayout!! })
        sb.appendLine(");")

        // handle
        sb.appendLine(
            """
                |    /// The method handle of the target method.
                |    MethodHandle HANDLE = Upcall.findTarget($className.class, ${
                if (hasDynamicValueType) """RuntimeHelper.upcallTarget("invoke", DESCRIPTOR)"""
                else """"invoke_""""
            }, DESCRIPTOR);
                |
            """.trimMargin()
        )

        // allocate
        sb.appendLine(
            """
                |    /// Allocates `$className`.
                |    /// @param arena the arena
                |    /// @param func  the function
                |    /// @return the upcall stub
                |    static MemorySegment alloc(Arena arena, $className func) {
                |        if (func == null) return MemorySegment.NULL;
                |        return func.stub(arena);
                |    }
                |
            """.trimMargin()
        )

        // lambda
        sb.appendLine(
            """
                |    /// The target method of the upcall.
                |    ${upcallType.returnType.javaType} invoke(${upcallType.parameters.joinToString { (val type, val name) -> "${type.javaType} $name" }});
                |
            """.trimMargin()
        )
        if (!hasDynamicValueType) {
            sb.appendLine(
                """
                    |    /// The target method of the upcall.
                    |    default ${upcallType.returnType.memoryLayout.carrier(null)} invoke_(${
                    upcallType.parameters.joinToString { p ->
                        "${p.memoryLayoutWithDimensions.carrier(null)} ${p.name}"
                    }
                }) {
                """.trimMargin()
            )
            sb.append("        ")
            if (upcallType.returnType !is VoidType) {
                sb.append("return ")
            }
            sb.appendLine(
                "${
                    upcallType.returnType.processor.processDowncall(
                        "invoke(${
                            upcallType.parameters.joinToString { (val type, val name) ->
                                type.processor.processUpcall(name)
                            }
                        })")
                };")
            sb.appendLine("    }")
            sb.appendLine()
        }

        // target methods
        if (hasDynamicValueType) {
            // 1. collect layouts
            val memoryLayoutList = LinkedHashSet<DefTypeMemoryLayout>()
            memoryLayoutList.add(upcallType.returnType.memoryLayout)
            upcallType.parameters.forEach { p ->
                memoryLayoutList.add(p.memoryLayoutWithDimensions)
            }
            // 2. combine
            var mapList = mutableListOf<MutableMap<String?, String?>>()
            memoryLayoutList.forEach { layout ->
                val actualTypes = layout.possibleActualTypes
                // if we have actual types
                if (actualTypes != null) {
                    // build a new list
                    val addedLists = mutableListOf<MutableMap<String?, String?>>()
                    actualTypes.forEach { type ->
                        if (mapList.isEmpty()) {
                            // new map
                            mapList.add(mutableMapOf(layout.memoryLayout to type))
                        } else {
                            // write to the previous map
                            mapList.forEach {
                                val copy = it.toMutableMap()
                                copy[layout.memoryLayout] = type
                                addedLists.add(copy)
                            }
                        }
                    }
                    mapList = addedLists
                } else {
                    // no actual type: simply write to each map
                    if (mapList.isEmpty()) {
                        mapList.add(mutableMapOf(layout.memoryLayout to null))
                    } else {
                        mapList.forEach {
                            it[layout.memoryLayout] = null
                        }
                    }
                }
            }

            mapList.forEach { map ->
                sb.appendLine(
                    """
                    |    /// The target method of the upcall. Chosen at runtime.
                    |    default ${upcallType.returnType.memoryLayout.carrier(map[upcallType.returnType.memoryLayout.memoryLayout])} invoke${
                        upcallType.returnType.memoryLayout.asChar(map[upcallType.returnType.memoryLayout.memoryLayout])
                    }(${
                        upcallType.parameters.joinToString { p ->
                            "${p.memoryLayoutWithDimensions.carrier(map[p.memoryLayoutWithDimensions.memoryLayout])} ${p.name}"
                        }
                    }) {
                """.trimMargin()
                )
                sb.append("        ")
                if (upcallType.returnType !is VoidType) {
                    sb.append("return ")
                }
                sb.append("invoke(")
                sb.append(upcallType.parameters.joinToString { (val type, val name) ->
                    type.processor.processUpcall(name)
                })
                sb.appendLine(");")
                sb.appendLine("    }")
                sb.appendLine()
            }
        }

        // stub
        sb.appendLine(
            """
                |    @Override
                |    default MemorySegment stub(Arena arena) { return Linker.nativeLinker().upcallStub(HANDLE.bindTo(this), DESCRIPTOR, arena); }
                |
            """.trimMargin()
        )

        sb.appendLine("}")
        writeString(path, sb.toString())

        compiledUpcallTypes.add("$packageName.$className")
    }

    private fun compileGroupClassNew(
        fallbackPackageName: String,
        className: String,
        groupClass: GroupLayoutType,
        targetPath: Path
    ) {
        val packageName = groupClass.packageName ?: fallbackPackageName
        ffmTypes.add("$packageName.$className")
        val path = targetPath.resolve("src/main/generated/", packageName.replace('.', '/'), "$className.java")
        path.createParentDirectories()
        writeString(path, buildString {
            appendLine(
                """
                    |$commentedFileHeader
                    |package $packageName;
                    |
                    |import org.jspecify.annotations.*;
                    |import org.lwjgl.system.ffm.*;
                    |import java.lang.foreign.*;
                    |import static org.lwjgl.system.ffm.FFM.*;
                    |
                """.trimMargin()
            )
            groupClass.imports.forEach {
                appendLine("import $it;")
            }
            if (groupClass.imports.isNotEmpty()) {
                appendLine()
            }
            appendLine("@FFMDefinition(\"\"\"")
            appendLine("    ${groupClass.kind.typedef} ${groupClass.name} {")
            groupClass.members.forEach { (val pair, val bits) ->
                append(
                    "        ${pair.type.originalName} ${pair.name}${
                        if (pair.dimensions.isNotEmpty()) pair.dimensions.joinToString("") { d -> "[$d]" }
                        else ""
                    }"
                )
                if (bits != null) {
                    append(" : $bits")
                }
                appendLine(";")
            }
            appendLine("    }\"\"\")")
            appendLine("public interface $className {")
            appendLine("    StructBinder<$className> $ = ffmStruct($className.class)")
            groupClass.members.forEach {
                appendLine("        .m(\"${it.pair.name}\", ${it.pair.dataMapping})")
            }
            appendLine("        .build();")
            groupClass.members.forEach {
                appendLine("    ${it.pair.javaTypename(false)} ${it.pair.name}();")
            }
            groupClass.members.forEach {
                appendLine("    $className ${it.pair.name}(${it.pair.javaTypename(true)} ${it.pair.name});")
            }
            appendLine("}")
        })
    }

    private fun compileGroupClass(
        fallbackPackageName: String,
        className: String,
        groupClass: GroupLayoutType,
        targetPath: Path
    ) {
        val packageName = groupClass.packageName ?: fallbackPackageName
        val basePath = Path(packageName.replace('.', '/'), "$className.java")
        val path = targetPath.resolve("src/main/generated/").resolve(basePath)
        path.createParentDirectories()
        val sb = StringBuilder()
        sb.appendLine(commentedFileHeader)
        sb.appendLine(
            """
            |package $packageName;
            |
            |import java.lang.foreign.*;
            |import java.lang.foreign.MemoryLayout.PathElement;
            |import java.lang.invoke.*;
            |import java.util.function.*;
            |import org.jspecify.annotations.*;
            |import overrungl.struct.*;
            |import overrungl.util.*;
        """.trimMargin()
        )
        sb.appendLine()
        groupClass.imports.forEach {
            sb.appendLine("import $it;")
        }
        if (groupClass.imports.isNotEmpty()) {
            sb.appendLine()
        }
        sb.appendLine("/// Represents `${groupClass.name}`.")
        sb.appendLine("/// ## Layout")
        sb.appendLine("/// ```")
        sb.appendLine("/// ${groupClass.kind.typedef} ${groupClass.name} {")
        groupClass.members.forEach { (val pair, val bits) ->
            sb.append(
                "///     ${pair.type.originalName} ${pair.name}${
                    if (pair.dimensions.isNotEmpty()) pair.dimensions.joinToString("") { d -> "[$d]" }
                    else ""
                }"
            )
            if (bits != null) {
                sb.append(" : $bits")
            }
            sb.appendLine(";")
        }
        sb.appendLine("/// };")
        sb.appendLine("/// ```")
        sb.appendLine("public final class $className extends GroupType {")

        // layout
        sb.appendLine("    /// The ${groupClass.kind.typedef} layout of `$className`.")
        sb.appendLine("    public static final ${groupClass.kind.memoryLayoutType} LAYOUT = ${groupClass.kind.layoutBuilder}(")
        groupClass.members.forEachIndexed { index, (val pair, val bits) ->
            sb.append("""        ${groupMemberLayout(pair).memoryLayout}.withName("${pair.name}")""")
            if (groupClass.kind == GroupTypeKind.BITFIELD) {
                sb.append(", ")
                if (bits != null) {
                    sb.append(bits)
                } else {
                    sb.append("-1")
                }
            }
            if (index + 1 == groupClass.members.size) {
                sb.appendLine()
            } else {
                sb.appendLine(",")
            }
        }
        sb.appendLine("    );")

        // var handles
        groupClass.members.forEach { (val pair, val bits) ->
            if (bits != null) {
                //TODO
                println("warning: skipping $className::${pair.name}")
                return@forEach
            }
            sb.appendLine("    /// The byte offset of `${pair.name}`.")
            sb.appendLine("""    public static final long OFFSET_${pair.name} = LAYOUT.byteOffset(PathElement.groupElement("${pair.name}"));""")
            sb.appendLine("    /// The memory layout of `${pair.name}`.")
            sb.appendLine("""    public static final MemoryLayout LAYOUT_${pair.name} = LAYOUT.select(PathElement.groupElement("${pair.name}"));""")
            if (pair.type !is GroupLayoutType) {
                sb.append("    /// The [VarHandle] of `${pair.name}` of type `(MemorySegment base, long baseOffset, long index")
                pair.dimensions.forEachIndexed { index, _ ->
                    sb.append(", long index$index")
                }
                sb.appendLine(")MemorySegment`.")
                sb.append("""    public static final VarHandle VH_${pair.name} = LAYOUT.arrayElementVarHandle(PathElement.groupElement("${pair.name}")""")
                pair.dimensions.forEach { _ ->
                    sb.append(", PathElement.sequenceElement()")
                }
                sb.appendLine(");")
            }
        }
        sb.appendLine()

        // constructor
        sb.appendLine(
            """
                |    /// Creates `$className` with the given segment.
                |    /// @param segment      the memory segment
                |    /// @param elementCount the element count of this ${groupClass.kind.typedef} buffer
                |    public $className(MemorySegment segment, long elementCount) { super(segment, LAYOUT, elementCount); }
                |
            """.trimMargin()
        )

        // allocator
        sb.appendLine(
            """
                |    /// Creates `$className` with the given segment.
                |    /// @param segment the memory segment
                |    /// @return the created instance or `null` if the segment is `NULL`
                |    public static $className of(MemorySegment segment) { return MemoryUtil.isNullPointer(segment) ? null : new $className(segment, estimateCount(segment, LAYOUT)); }
                |
                |    /// Creates `$className` with the given segment.
                |    ///
                |    /// Reinterprets the segment if zero-length.
                |    /// @param segment the memory segment
                |    /// @return the created instance or `null` if the segment is `NULL`
                |    public static $className ofNative(MemorySegment segment) { return MemoryUtil.isNullPointer(segment) ? null : new $className(segment.reinterpret(LAYOUT.byteSize()), 1); }
                |
                |    /// Creates `$className` with the given segment.
                |    ///
                |    /// Reinterprets the segment if zero-length.
                |    /// @param segment the memory segment
                |    /// @param count   the count of the buffer
                |    /// @return the created instance or `null` if the segment is `NULL`
                |    public static $className ofNative(MemorySegment segment, long count) { return MemoryUtil.isNullPointer(segment) ? null : new $className(segment.reinterpret(LAYOUT.scale(0, count)), count); }
                |
                |    /// Allocates a `$className` with the given segment allocator.
                |    /// @param allocator the segment allocator
                |    /// @return the allocated `$className`
                |    public static $className alloc(SegmentAllocator allocator) { return new $className(allocator.allocate(LAYOUT), 1); }
                |
                |    /// Allocates a `$className` with the given segment allocator and count.
                |    /// @param allocator the segment allocator
                |    /// @param count     the count
                |    /// @return the allocated `$className`
                |    public static $className alloc(SegmentAllocator allocator, long count) { return new $className(allocator.allocate(LAYOUT, count), count); }
                |
            """.trimMargin()
        )

        sb.appendLine(
            """
                |    /// Copies from the given source.
                |    /// @param src the source
                |    /// @return `this`
                |    public $className copyFrom($className src) { this.segment().copyFrom(src.segment()); return this; }

                |    /// Reinterprets this buffer with the given count.
                |    /// @param count the new count
                |    /// @return the reinterpreted buffer
                |    public $className reinterpret(long count) { return new $className(this.segment().reinterpret(LAYOUT.scale(0, count)), count); }
                |
            """.trimMargin()
        )

        // members
        groupClass.members.forEach { (val pair, val bits) ->
            if (bits != null) {
                //TODO
                return@forEach
            }

            // static getters
            sb.appendLine(
                """
                    |    /// {@return `${pair.name}` at the given index}
                    |    /// @param segment the segment of the ${groupClass.kind.typedef}
                    |    /// @param index the index of the ${groupClass.kind.typedef} buffer
                """.trimMargin()
            )
            if (pair.type is GroupLayoutType || pair.dimensions.isNotEmpty()) {
                sb.appendLine("    public static MemorySegment ${pair.name}(MemorySegment segment, long index) { return segment.asSlice(LAYOUT.scale(OFFSET_${pair.name}, index), LAYOUT_${pair.name}); }")
                if (pair.type !is GroupLayoutType && pair.dimensions.isNotEmpty()) {
                    sb.appendLine(
                        """
                            |    /// {@return `${pair.name}` at the given index}
                            |    /// @param segment the segment of the ${groupClass.kind.typedef}
                            |    /// @param index the index of the ${groupClass.kind.typedef} buffer
                        """.trimMargin()
                    )
                    pair.dimensions.forEachIndexed { index, _ ->
                        sb.appendLine("    /// @param index$index the Index $index of the array")
                    }
                    sb.append("    public static ${pair.type.memoryLayout.carrier(null)} ${pair.name}(MemorySegment segment, long index")
                    pair.dimensions.forEachIndexed { index, _ ->
                        sb.append(", long index$index")
                    }
                    sb.append(") { return (${pair.type.memoryLayout.carrier(null)}) VH_${pair.name}.get(segment, 0L, index")
                    pair.dimensions.forEachIndexed { index, _ ->
                        sb.append(", index$index")
                    }
                    sb.appendLine("); }")
                }
            } else {
                sb.append("    public static ${pair.type.javaType} ${pair.name}(MemorySegment segment, long index) { return ")
                sb.append(pair.type.processor.processUpcall(buildString {
                    if (pair.type !is DynamicValueType) {
                        append("(${pair.type.memoryLayout.carrier(null)}) ")
                    }
                    append("VH_${pair.name}.get(segment, 0L, index)")
                }))
                sb.appendLine("; }")
            }

            // instance getters
            sb.appendLine("    /// {@return `${pair.name}`}")
            if (pair.type is GroupLayoutType || pair.dimensions.isNotEmpty()) {
                sb.appendLine("    public MemorySegment ${pair.name}() { return ${pair.name}(this.segment(), 0L); }")
                if (pair.type !is GroupLayoutType && pair.dimensions.isNotEmpty()) {
                    sb.appendLine("    /// {@return `${pair.name}`}")
                    pair.dimensions.forEachIndexed { index, _ ->
                        sb.appendLine("    /// @param index$index the Index $index of the array")
                    }
                    sb.append("    public ${pair.type.memoryLayout.carrier(null)} ${pair.name}(")
                    pair.dimensions.forEachIndexed { index, _ ->
                        if (index != 0) sb.append(", ")
                        sb.append("long index$index")
                    }
                    sb.append(") { return ${pair.name}(this.segment(), 0L")
                    pair.dimensions.forEachIndexed { index, _ ->
                        sb.append(", index$index")
                    }
                    sb.appendLine("); }")
                }
            } else {
                sb.appendLine("    public ${pair.type.javaType} ${pair.name}() { return ${pair.name}(this.segment(), 0L); }")
            }

            // static setters
            sb.appendLine(
                """
                    |    /// Sets `${pair.name}` with the given value at the given index.
                    |    /// @param segment the segment of the ${groupClass.kind.typedef}
                    |    /// @param index the index of the ${groupClass.kind.typedef} buffer
                    |    /// @param value the value
                """.trimMargin()
            )
            if (pair.type is GroupLayoutType || pair.dimensions.isNotEmpty()) {
                sb.appendLine("    public static void ${pair.name}(MemorySegment segment, long index, MemorySegment value) { MemorySegment.copy(value, 0L, segment, LAYOUT.scale(OFFSET_${pair.name}, index), LAYOUT_${pair.name}.byteSize()); }")
                if (pair.type !is GroupLayoutType && pair.dimensions.isNotEmpty()) {
                    sb.appendLine(
                        """
                            |    /// Sets `${pair.name}` with the given value at the given index.
                            |    /// @param segment the segment of the ${groupClass.kind.typedef}
                            |    /// @param index the index of the ${groupClass.kind.typedef} buffer
                        """.trimMargin()
                    )
                    pair.dimensions.forEachIndexed { index, _ ->
                        sb.appendLine("    /// @param index$index the Index $index of the array")
                    }
                    sb.appendLine("    /// @param value the value")
                    sb.append("    public static void ${pair.name}(MemorySegment segment, long index")
                    pair.dimensions.forEachIndexed { index, _ ->
                        sb.append(", long index$index")
                    }
                    sb.append(", ${pair.type.memoryLayout.carrier(null)} value) { VH_${pair.name}.set(segment, 0L, index")
                    pair.dimensions.forEachIndexed { index, _ ->
                        sb.append(", index$index")
                    }
                    sb.appendLine(", value); }")
                }
            } else {
                sb.append("    public static void ${pair.name}(MemorySegment segment, long index, ${pair.type.javaType} value) {")
                sb.appendLine(
                    " VH_${pair.name}.set(segment, 0L, index, ${
                        pair.type.processor.processDowncall(
                            "value"
                        )
                    }); }"
                )
            }

            // instance setters
            sb.appendLine(
                """
                    |    /// Sets `${pair.name}` with the given value.
                    |    /// @param value the value
                    |    /// @return `this`
                """.trimMargin()
            )
            if (pair.type is GroupLayoutType || pair.dimensions.isNotEmpty()) {
                sb.appendLine("    public $className ${pair.name}(MemorySegment value) { ${pair.name}(this.segment(), 0L, value); return this; }")
                if (pair.type !is GroupLayoutType && pair.dimensions.isNotEmpty()) {
                    sb.appendLine("    /// Sets `${pair.name}` with the given value.")
                    pair.dimensions.forEachIndexed { index, _ ->
                        sb.appendLine("    /// @param index$index the Index $index of the array")
                    }
                    sb.appendLine("    /// @param value the value")
                    sb.appendLine("    /// @return `this`")
                    sb.append("    public $className ${pair.name}(")
                    pair.dimensions.forEachIndexed { index, _ ->
                        if (index != 0) sb.append(", ")
                        sb.append("long index$index")
                    }
                    sb.append(", ${pair.type.memoryLayout.carrier(null)} value) { ${pair.name}(this.segment(), 0L")
                    pair.dimensions.forEachIndexed { index, _ ->
                        sb.append(", index$index")
                    }
                    sb.appendLine(", value); return this; }")
                }
                if (pair.type is GroupLayoutType) {
                    val typeJavaName =
                        "${if (pair.type.packageName != null) "${pair.type.packageName}." else ""}${pair.type.name}"
                    sb.appendLine(
                        """
                            |    /// Accepts `${pair.name}` with the given function.
                            |    /// @param func the function
                            |    /// @return `this`
                            |    public $className ${pair.name}(Consumer<$typeJavaName> func) { func.accept($typeJavaName.of(${pair.name}())); return this; }
                        """.trimMargin()
                    )
                }
            } else {
                sb.appendLine("    public $className ${pair.name}(${pair.type.javaType} value) { ${pair.name}(this.segment(), 0L, value); return this; }")
            }

            sb.appendLine()
        }

        // buffer

        // slice
        sb.appendLine(
            """
                |    /// Creates a slice of `$className`.
                |    /// @param index the index of the ${groupClass.kind.typedef} buffer
                |    /// @return the slice of `$className`
                |    public $className asSlice(long index) { return new $className(this.segment().asSlice(LAYOUT.scale(0L, index), LAYOUT), 1); }

                |    /// Creates a slice of `$className`.
                |    /// @param index the index of the ${groupClass.kind.typedef} buffer
                |    /// @param count the count
                |    /// @return the slice of `$className`
                |    public $className asSlice(long index, long count) { return new $className(this.segment().asSlice(LAYOUT.scale(0L, index), LAYOUT.byteSize() * count), count); }
            """.trimMargin()
        )
        sb.appendLine()

        // consumer
        sb.appendLine(
            """
                |    /// Visits `$className` buffer at the given index.
                |    /// @param index the index of this buffer
                |    /// @param func  the function to run with the slice of this buffer
                |    /// @return `this`
                |    public $className at(long index, Consumer<$className> func) { func.accept(asSlice(index)); return this; }
            """.trimMargin()
        )
        sb.appendLine()

        groupClass.members.forEach { (val pair, val bits) ->
            if (bits != null) {
                // TODO
                return@forEach
            }

            // instance getters
            sb.appendLine(
                """
                    |    /// {@return `${pair.name}` at the given index}
                    |    /// @param index the index of the ${groupClass.kind.typedef} buffer
                """.trimMargin()
            )
            if (pair.type is GroupLayoutType || pair.dimensions.isNotEmpty()) {
                sb.appendLine("    public MemorySegment ${pair.name}At(long index) { return ${pair.name}(this.segment(), index); }")
                if (pair.type !is GroupLayoutType && pair.dimensions.isNotEmpty()) {
                    sb.appendLine(
                        """
                            |    /// {@return `${pair.name}` at the given index}
                            |    /// @param index the index of the ${groupClass.kind.typedef} buffer
                        """.trimMargin()
                    )
                    pair.dimensions.forEachIndexed { index, _ ->
                        sb.appendLine("    /// @param index$index the Index $index of the array")
                    }
                    sb.append("        public ${pair.type.memoryLayout.carrier(null)} ${pair.name}At(long index")
                    pair.dimensions.forEachIndexed { index, _ ->
                        sb.append(", long index$index")
                    }
                    sb.append(") { return ${pair.name}(this.segment(), index")
                    pair.dimensions.forEachIndexed { index, _ ->
                        sb.append(", index$index")
                    }
                    sb.appendLine("); }")
                }
            } else {
                sb.appendLine("    public ${pair.type.javaType} ${pair.name}At(long index) { return ${pair.name}(this.segment(), index); }")
            }

            // instance setters
            sb.appendLine(
                """
                    |    /// Sets `${pair.name}` with the given value at the given index.
                    |    /// @param index the index of the ${groupClass.kind.typedef} buffer
                    |    /// @param value the value
                    |    /// @return `this`
                """.trimMargin()
            )
            if (pair.type is GroupLayoutType || pair.dimensions.isNotEmpty()) {
                sb.appendLine("    public $className ${pair.name}At(long index, MemorySegment value) { ${pair.name}(this.segment(), index, value); return this; }")
                if (pair.type !is GroupLayoutType && pair.dimensions.isNotEmpty()) {
                    sb.appendLine(
                        """
                            |    /// Sets `${pair.name}` with the given value at the given index.
                            |    /// @param index the index of the ${groupClass.kind.typedef} buffer
                        """.trimMargin()
                    )
                    pair.dimensions.forEachIndexed { index, _ ->
                        sb.appendLine("    /// @param index$index the Index $index of the array")
                    }
                    sb.appendLine("    /// @param value the value")
                    sb.appendLine("    /// @return `this`")
                    sb.append("    public $className ${pair.name}At(long index")
                    pair.dimensions.forEachIndexed { index, _ ->
                        sb.append(", long index$index")
                    }
                    sb.append(", ${pair.type.memoryLayout.carrier(null)} value) { ${pair.name}(this.segment(), index")
                    pair.dimensions.forEachIndexed { index, _ ->
                        sb.append(", index$index")
                    }
                    sb.appendLine(", value); return this; }")
                }
                if (pair.type is GroupLayoutType) {
                    val typeJavaName =
                        "${if (pair.type.packageName != null) "${pair.type.packageName}." else ""}${pair.type.name}"
                    sb.appendLine(
                        """
                            |    /// Accepts `${pair.name}` with the given function.
                            |    /// @param index the index of the ${groupClass.kind.typedef} buffer
                            |    /// @param func the function
                            |    /// @return `this`
                            |    public $className ${pair.name}At(long index, Consumer<$typeJavaName> func) { func.accept($typeJavaName.of(${pair.name}At(index))); return this; }
                        """.trimMargin()
                    )
                }
            } else {
                sb.appendLine(
                    "    public $className ${pair.name}At(long index, ${pair.type.javaType} value) {" +
                        " ${pair.name}(this.segment(), index, value); return this; }"
                )
            }

            sb.appendLine()
        }

        sb.appendLine("}")
        writeString(path, sb.toString())
    }

    private fun groupMemberLayout(pair: DefTypeNamePair): DefTypeMemoryLayout {
        var layout = pair.type.memoryLayout
        pair.dimensions.forEach {
            layout = DefTypeSequenceLayout(it, layout)
        }
        return layout
    }

    private fun compileDowncallNew(
        packageName: String,
        className: String,
        libraryClass: String,
        targetPath: Path,
        prefix: String?,
        customCode: String?,
        jni: Boolean
    ) {
        val path = targetPath.resolve("src/main/generated/", packageName.replace('.', '/'), "$className.java")
        path.createParentDirectories()

        writeString(path, buildString {
            appendLine(
                """
                    $commentedFileHeader
                    package $packageName;

                    import org.jspecify.annotations.*;
                    import org.lwjgl.system.ffm.*;
                    import java.lang.foreign.*;
                    import java.lang.invoke.*;
                    import static org.lwjgl.system.ffm.FFM.*;

                    @FFMCharset(FFMCharset.Type.UTF8)
                """.trimIndent()
            )
            if (jni) {
                appendLine("@FFMJNI")
            }
            if (prefix != null) {
                appendLine("@FFMPrefix(\"$prefix\")")
            }
            appendLine(
                """
                    @NullMarked
                    public interface $className {
                """.trimIndent()
            )

            interpreter.macros.values.forEach { (val type, val name, val value) ->
                appendLine(
                    "    $type $name = $value;"
                )
            }
            interpreter.enums.forEach { [name, value] ->
                appendLine(
                    "    int $name = $value;"
                )
            }
            appendLine()

            interpreter.functions.forEach { [_, func] ->
                writeFunctionNew(func, prefix)
            }
            appendLine()

            appendLine(
                """
                    |    static $className create(SymbolLookup lookup) {
                    |        $libraryClass.init();
                    |        var cfg = ffmConfigBuilder(MethodHandles.lookup()).withSymbolLookup(lookup).build();
                    |        return ffmGenerate($className.class, cfg);
                    |    }
                    |
                    |    static $className load() {
                    |        return create($libraryClass.lookup());
                    |    }
                """.trimMargin()
            )
            appendLine()

            if (customCode != null) {
                appendLine(customCode)
            }

            appendLine("}")
        })
    }

    fun compileUpcalls(upcallPackageName: String, targetPath: Path = Path("."), isNew: Boolean = false) {
        interpreter.upcalls.forEach {
            val value = it.value
            if (isNew) {
                compileUpcallNew(upcallPackageName, value.name, value, targetPath)
            } else {
                compileUpcall(upcallPackageName, value.name, value, targetPath)
            }
        }
    }

    fun compileStructs(structPackageName: String, targetPath: Path = Path("."), isNew: Boolean = false) {
        interpreter.structs.forEach {
            val value = it.value
            if (!value.opaque) {
                if (isNew) {
                    compileGroupClassNew(structPackageName, value.name, value, targetPath)
                } else {
                    compileGroupClass(structPackageName, value.name, value, targetPath)
                }
            }
        }
    }

    fun compile(
        packageName: String,
        className: String,
        structPackageName: String = packageName,
        upcallPackageName: String = packageName,
        hasDowncall: Boolean = true,
        targetPath: Path = Path("."),
        prefix: String? = null,
        customCode: String? = null,
        libraryClass: String? = null,
        jni: Boolean = false
    ) {
        compileUpcalls(upcallPackageName, targetPath, true)
        compileStructs(structPackageName, targetPath, true)
        if (hasDowncall) {
            compileDowncallNew(packageName, className, libraryClass!!, targetPath, prefix, customCode, jni)
        }
    }
}

fun functionDescriptor(func: DefinitionFunction) = buildString {
    append("FunctionDescriptor.of")
    if (func.returnType is VoidType) {
        append("Void(${func.parameters.joinToString { it.memoryLayoutWithDimensions.memoryLayout!! }}")
    } else {
        append("(")
        append(func.returnType.memoryLayout.memoryLayout)
        func.parameters.forEach {
            append(", ")
            append(it.memoryLayoutWithDimensions.memoryLayout)
        }
    }
    append(")")
}

val typesWithoutAnnotation = hashMapOf(
    "boolean" to null,
    "char" to null,
    "byte" to null,
    "short" to null,
    "int" to null,
    "long" to null,
    "float" to null,
    "double" to null,
    "void" to null
)

fun insertNonNullAnnotation(type: String) =
    if (typesWithoutAnnotation.containsKey(type)) type else "@NonNull $type"

fun StringBuilder.writeFunctionNew(
    func: DefinitionFunction,
    prefix: String?
) {
    writeFunctionNew(func, prefix, false)
    if (func.parameters.any { it.type is UpcallType }) {
        writeFunctionNew(func, prefix, true)
    }
}

fun StringBuilder.writeFunctionNew(
    func: DefinitionFunction,
    prefix: String?,
    upcallOverload: Boolean
) {
    appendLine(
        """
            |    @FFMDefinition("${func.returnType.originalName} ${func.entrypoint}(${
            func.parameters.joinToString { (val type, val name, val dimensions) ->
                "${type.originalName} $name${
                    if (dimensions.isNotEmpty()) dimensions.joinToString("") { "[$it]" }
                    else ""
                }"
            }
        })")
        """.trimMargin()
    )
    val name: String
    val entrypointName: String
    if (prefix != null) {
        name = func.name.removePrefix(prefix)
        entrypointName = func.entrypoint.removePrefix(prefix)
    } else {
        name = func.name
        entrypointName = func.entrypoint
    }
    if (name != entrypointName) {
        appendLine("    @FFMName(\"$entrypointName\")")
    }
    if (prefix != null && entrypointName == func.entrypoint) {
        appendLine("    @FFMNoPrefix")
    }
    append("    ${func.javaReturnType} ${name}(")
    when (func.allocatorRequirement) {
        AllocatorRequirement.NONE -> {}
        AllocatorRequirement.SEGMENT_ALLOCATOR -> append("@Nullable SegmentAllocator allocator, ")
        AllocatorRequirement.ARENA -> if (upcallOverload) {
            append("@Nullable Arena arena, ")
        }
    }
    append(func.parameters.joinToString(separator = ", ") {
        "${if (upcallOverload && it.type is UpcallType) "@Nullable ${it.type.name}" else it.javaTypename(true)} ${it.name}"
    })
    appendLine(");")
    appendLine()
}

fun writeFunction(
    sb: StringBuilder,
    func: DefinitionFunction,
    handlesInstance: String = "Handles.get()",
    staticMethod: Boolean = true
) {
    val hasDynamicType = func.returnType is DynamicValueType ||
        func.parameters.any { it.memoryLayoutWithDimensions is DefTypeDynamicValueLayout }

    sb.appendLine(
        """
            |    /// Invokes `${func.entrypoint}`.
            |    /// ```
            |    /// ${func.returnType.originalName} ${func.entrypoint}(${
            func.parameters.joinToString { (val type, val name, val dimensions) ->
                "${type.originalName} $name${
                    if (dimensions.isNotEmpty()) dimensions.joinToString("") { "[$it]" }
                    else ""
                }"
            }
        });
            |    /// ```
        """.trimMargin()
    )
    sb.append("    public ")
    if (staticMethod) {
        sb.append("static ")
    }
    sb.appendLine(
        "${insertNonNullAnnotation(func.returnType.javaType)} ${func.name}(${
            if (func.requireAllocator) "@NonNull SegmentAllocator __allocator${if (func.parameters.isNotEmpty()) ", " else ""}"
            else ""
        }${
            func.parameters.joinToString { (val type, val name, val dimensions) ->
                "${insertNonNullAnnotation(if (dimensions.isNotEmpty()) "MemorySegment" else type.javaType)} $name"
            }
        }) {")
    if (func.body != null) {
        sb.appendLine(func.body.prependIndent("        "))
    } else {
        if (func.optional) {
            sb.appendLine("""        if (MemoryUtil.isNullPointer($handlesInstance.PFN_${func.entrypoint})) throw new ${func.symbolNotFoundError}("Symbol not found: ${func.entrypoint}");""")
        }
        sb.append("        try { if (TRACE_DOWNCALLS) { traceDowncall(\"${func.entrypoint}\"")
        if (func.requireAllocator) sb.append(", __allocator")
        sb.append(func.parameters.joinToString("") { ", ${it.name}" })
        sb.appendLine("); }")
        sb.append("        ")
        if (func.returnType !is VoidType) {
            sb.append("return ")
        }
        sb.append(func.returnType.processor.processUpcall(buildString {
            if (func.returnType !is VoidType) {
                if (func.returnType !is DynamicValueType) {
                    // the actual type doesn't matter
                    append("(${func.returnType.memoryLayout.carrier(null)}) ")
                }
            }
            append("Handles.MH_${func.entrypoint}.${if (hasDynamicType) "invoke" else "invokeExact"}($handlesInstance.PFN_${func.entrypoint}")
            if (func.requireAllocator) {
                append(", __allocator")
            }
            func.parameters.forEach { (val type, val name) ->
                append(", ")
                append(type.processor.processDowncall(name))
            }
            append(")")
        }))
        sb.appendLine("; }")
        sb.appendLine("""        catch (Throwable e) { throw new RuntimeException("error in ${func.name}", e); }""")
    }
    sb.appendLine("    }")
    sb.appendLine()
}
