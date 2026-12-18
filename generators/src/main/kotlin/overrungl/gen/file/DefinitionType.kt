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

interface DefTypeMemoryLayout {
    val memoryLayout: String?
    val possibleActualTypes: List<String>?
    fun carrier(actualType: String?): String
    fun asChar(actualType: String?): Char
}

data object DefTypeVoidLayout : DefTypeMemoryLayout {
    override val memoryLayout: String? = null
    override val possibleActualTypes: List<String>? = null

    override fun carrier(actualType: String?): String = "void"
    override fun asChar(actualType: String?): Char = 'V'
}

data class DefTypeValueLayout(override val memoryLayout: String, val carrier: String, val asChar: Char) :
    DefTypeMemoryLayout {
    override val possibleActualTypes: List<String>? = null
    override fun carrier(actualType: String?): String = carrier
    override fun asChar(actualType: String?): Char = asChar
}

data class DefTypeDynamicValueLayout(
    override val memoryLayout: String,
    override val possibleActualTypes: List<String>,
    private val carrierMap: Map<String, String>,
    private val asCharMap: Map<String, Char>
) : DefTypeMemoryLayout {
    override fun carrier(actualType: String?): String = carrierMap[actualType!!]!!
    override fun asChar(actualType: String?): Char = asCharMap[actualType!!]!!
}

data class DefTypeSequenceLayout(val size: String, val layout: DefTypeMemoryLayout) : DefTypeMemoryLayout {
    override val memoryLayout: String = "MemoryLayout.sequenceLayout(${size}, ${layout.memoryLayout})"
    override val possibleActualTypes: List<String>? = null
    override fun carrier(actualType: String?): String = throw UnsupportedOperationException()
    override fun asChar(actualType: String?): Char = throw UnsupportedOperationException()
}


interface DefTypeProcessor {
    fun processDowncall(originalValue: String): String
    fun processUpcall(originalValue: String): String
}

data object IdentityProcessor : DefTypeProcessor {
    override fun processDowncall(originalValue: String) = originalValue
    override fun processUpcall(originalValue: String) = originalValue
}

data class SizingProcessor(val memoryLayout: String, val suffix: String) : DefTypeProcessor {
    override fun processDowncall(originalValue: String): String =
        "MemoryUtil.narrowing$suffix($memoryLayout, $originalValue)"

    override fun processUpcall(originalValue: String): String =
        "MemoryUtil.wideningTo$suffix($memoryLayout, $originalValue)"
}


interface DefinitionType {
    val originalName: String
    val javaType: String
    val memoryLayout: DefTypeMemoryLayout
    val processor: DefTypeProcessor
    val dataMapping: String

    fun withName(originalName: String): DefinitionType
}

data class DefTypeNamePair(val type: DefinitionType, val name: String, val dimensions: List<String>) {
    val memoryLayoutWithDimensions: DefTypeMemoryLayout by lazy {
        if (dimensions.isEmpty()) {
            type.memoryLayout
        } else {
            PointerLayout
        }
    }

    val dataMapping: String
        get() {
            if (dimensions.isNotEmpty()) {
                return "${type.dataMapping}${dimensions.joinToString(separator = "") { ".array($it)" }}"
            }
            return type.dataMapping
        }

    fun javaTypename(parameter: Boolean): String {
        if (dimensions.isNotEmpty()) {
            return if (parameter) "@FFMNullable MemorySegment" else "MemorySegment"
        }
        if (type is PointerType && type.type is GroupLayoutType && !type.type.opaque) {
            return "@Nullable ${type.type.name}"
        }
        if (parameter && type.javaType == "MemorySegment") {
            return "@FFMNullable MemorySegment"
        }
        return type.javaType
    }
}

data class GroupTypeMember(val pair: DefTypeNamePair, val bits: Int?)

data class VoidType(override val originalName: String) : DefinitionType {
    override val javaType: String = "void"
    override val memoryLayout: DefTypeMemoryLayout = DefTypeVoidLayout
    override val processor: DefTypeProcessor = IdentityProcessor
    override val dataMapping: String = "opaque"
    override fun withName(originalName: String): DefinitionType = copy(originalName = originalName)
}

data class ValueType(
    override val originalName: String,
    override val javaType: String,
    override val memoryLayout: DefTypeMemoryLayout,
    override val dataMapping: String
) : DefinitionType {
    override val processor: DefTypeProcessor = IdentityProcessor
    override fun withName(originalName: String): DefinitionType = copy(originalName = originalName)
}

data class DynamicValueType(
    override val originalName: String,
    override val javaType: String,
    override val memoryLayout: DefTypeMemoryLayout,
    override val processor: DefTypeProcessor,
    override val dataMapping: String
) : DefinitionType {
    override fun withName(originalName: String): DefinitionType = copy(originalName = originalName)
}

data class PointerType(
    override val originalName: String,
    val type: DefinitionType
) : DefinitionType {
    override val javaType: String = "MemorySegment"
    override val memoryLayout: DefTypeMemoryLayout
        get() = PointerLayout
    override val processor: DefTypeProcessor = IdentityProcessor
    override val dataMapping: String = "${type.dataMapping}.p()"
    override fun withName(originalName: String): DefinitionType = copy(originalName = originalName)
}

enum class GroupTypeKind(val typedef: String, val layoutBuilder: String, val memoryLayoutType: String) {
    STRUCT("struct", "LayoutBuilder.struct", "StructLayout"),
    UNION("union", "MemoryLayout.unionLayout", "UnionLayout"),
    BITFIELD("struct", "LayoutBuilder.bitfields", "StructLayout")
}

data class GroupLayoutType(
    override val originalName: String,
    val name: String,
    val opaque: Boolean,
    val members: List<GroupTypeMember>,
    val kind: GroupTypeKind,
    val packageName: String?,
    val imports: List<String>
) : DefinitionType {
    override val javaType: String = "MemorySegment"
    override val memoryLayout: DefTypeMemoryLayout
        get() = DefTypeValueLayout(
            memoryLayout = if (opaque) ADDRESS_LAYOUT else "${if (packageName != null) "$packageName." else ""}$name.LAYOUT",
            carrier = "MemorySegment",
            asChar = 'P'
        )
    override val processor: DefTypeProcessor = IdentityProcessor
    override val dataMapping: String
        get() = if (opaque) "opaque" else "${if (packageName != null) "$packageName." else ""}$name.$"

    override fun withName(originalName: String): DefinitionType = copy(originalName = originalName)
}

data class UpcallType(
    override val originalName: String,
    val name: String,
    val returnType: DefinitionType,
    val parameters: List<DefTypeNamePair>,
    val packageName: String?
) : DefinitionType {
    override val javaType: String = "MemorySegment"
    override val memoryLayout: DefTypeMemoryLayout =
        DefTypeValueLayout(memoryLayout = ADDRESS_LAYOUT, carrier = "MemorySegment", asChar = 'P')
    override val processor: DefTypeProcessor = IdentityProcessor
    override val dataMapping: String = "opaque.p().typedef(\"$name\")"
    override fun withName(originalName: String): DefinitionType = copy(originalName = originalName)
}

data class CustomDefType(
    override val originalName: String,
    override val javaType: String,
    override val memoryLayout: DefTypeMemoryLayout,
    override val processor: DefTypeProcessor,
    override val dataMapping: String
) : DefinitionType {
    override fun withName(originalName: String): DefinitionType = copy(originalName = originalName)
}

data class EnumType(
    val nameValues: List<Pair<String, Int>>,
    override val originalName: String
) : DefinitionType {
    override val javaType: String = "int"
    override val memoryLayout: DefTypeMemoryLayout = c_int.memoryLayout
    override val processor: DefTypeProcessor = c_int.processor
    override val dataMapping: String = "${c_int.dataMapping}.typedef(\"$originalName\")"

    override fun withName(originalName: String): DefinitionType = copy(originalName = originalName)
}


const val BOOLEAN_LAYOUT = "ValueLayout.JAVA_BOOLEAN"
const val CHAR_LAYOUT = "ValueLayout.JAVA_CHAR"
const val BYTE_LAYOUT = "ValueLayout.JAVA_BYTE"
const val SHORT_LAYOUT = "ValueLayout.JAVA_SHORT"
const val INT_LAYOUT = "ValueLayout.JAVA_INT"
const val LONG_LAYOUT = "ValueLayout.JAVA_LONG"
const val FLOAT_LAYOUT = "ValueLayout.JAVA_FLOAT"
const val DOUBLE_LAYOUT = "ValueLayout.JAVA_DOUBLE"
const val ADDRESS_LAYOUT = "ValueLayout.ADDRESS"
const val C_LONG_LAYOUT = "CanonicalTypes.C_LONG"
const val SIZE_T_LAYOUT = "CanonicalTypes.SIZE_T"
const val WCHAR_T_LAYOUT = "CanonicalTypes.WCHAR_T"

val PointerLayout = DefTypeValueLayout(memoryLayout = ADDRESS_LAYOUT, carrier = "MemorySegment", asChar = 'P')

private val builtinType = mutableMapOf<String, DefinitionType>().also {
    it["void"] = VoidType("void")
}
private val _registeredType = mutableMapOf<String, DefinitionType>()
val registeredType: Map<String, DefinitionType>
    get() = _registeredType

fun registerDefType(name: String, type: DefinitionType) {
    _registeredType[name] = type
}

private fun value(
    originalName: String,
    javaType: String,
    memoryLayout: String,
    memoryLayoutAsChar: Char,
    dataMapping: String
): ValueType =
    ValueType(
        originalName,
        javaType,
        DefTypeValueLayout(memoryLayout = memoryLayout, carrier = javaType, asChar = memoryLayoutAsChar),
        dataMapping
    ).also { builtinType[originalName] = it }

private fun dynamic(
    originalName: String,
    javaType: String,
    memoryLayout: DefTypeMemoryLayout,
    processor: DefTypeProcessor,
    dataMapping: String
): DynamicValueType =
    DynamicValueType(originalName, javaType, memoryLayout, processor, dataMapping).also {
        builtinType[originalName] = it
    }

val c_bool = value("bool", "boolean", BOOLEAN_LAYOUT, 'Z', "bool")
val c_char = value("char", "byte", BYTE_LAYOUT, 'B', "cchar")
val c_short = value("short", "short", SHORT_LAYOUT, 'S', "cshort")
val c_int = value("int", "int", INT_LAYOUT, 'I', "cint")
val c_long = dynamic(
    "long",
    "@FFMCLong long",
    DefTypeDynamicValueLayout(
        C_LONG_LAYOUT,
        listOf("ValueLayout.OfInt", "ValueLayout.OfLong"),
        mapOf("ValueLayout.OfInt" to "int", "ValueLayout.OfLong" to "long"),
        mapOf("ValueLayout.OfInt" to 'I', "ValueLayout.OfLong" to 'J')
    ),
    SizingProcessor(C_LONG_LAYOUT, "Long"),
    "clong"
)
val c_long_long = value("long long", "long", LONG_LAYOUT, 'J', "long_long")
val c_float = value("float", "float", FLOAT_LAYOUT, 'F', "float32")
val c_double = value("double", "double", DOUBLE_LAYOUT, 'D', "float64")
val c_signed_char = value("signed char", "byte", BYTE_LAYOUT, 'B', "cchar.typedef(\"signed char\")")
val c_unsigned_char = value("unsigned char", "byte", BYTE_LAYOUT, 'B', "unsigned_char")
val c_signed_short = value("signed short", "short", SHORT_LAYOUT, 'S', "cshort.typedef(\"signed short\")")
val c_unsigned_short = value("unsigned short", "short", SHORT_LAYOUT, 'S', "unsigned_short")
val c_unsigned_int = value("unsigned int", "int", INT_LAYOUT, 'I', "unsigned_int")
val c_unsigned_long = dynamic("unsigned long", "@FFMCLong long", c_long.memoryLayout, c_long.processor, "unsigned_long")
val c_signed_long_long = value("signed long long", "long", LONG_LAYOUT, 'J', "long_long.typedef(\"signed long long\")")
val c_unsigned_long_long = value("unsigned long long", "long", LONG_LAYOUT, 'J', "unsigned_long_long")
val int8_t = value("int8_t", "byte", BYTE_LAYOUT, 'B', "int8_t")
val int16_t = value("int16_t", "short", SHORT_LAYOUT, 'S', "int16_t")
val int32_t = value("int32_t", "int", INT_LAYOUT, 'I', "int32_t")
val int64_t = value("int64_t", "long", LONG_LAYOUT, 'J', "int64_t")
val uint8_t = value("uint8_t", "byte", BYTE_LAYOUT, 'B', "uint8_t")
val uint16_t = value("uint16_t", "short", SHORT_LAYOUT, 'S', "uint16_t")
val uint32_t = value("uint32_t", "int", INT_LAYOUT, 'I', "uint32_t")
val uint64_t = value("uint64_t", "long", LONG_LAYOUT, 'J', "uint64_t")
val size_t = dynamic(
    "size_t",
    "@FFMCLong long",
    DefTypeDynamicValueLayout(
        SIZE_T_LAYOUT,
        listOf("ValueLayout.OfInt", "ValueLayout.OfLong"),
        mapOf("ValueLayout.OfInt" to "int", "ValueLayout.OfLong" to "long"),
        mapOf("ValueLayout.OfInt" to 'I', "ValueLayout.OfLong" to 'J')
    ),
    SizingProcessor(SIZE_T_LAYOUT, "Long"),
    "size_t"
)
val wchar_t = dynamic(
    "wchar_t",
    "int",
    DefTypeDynamicValueLayout(
        WCHAR_T_LAYOUT,
        listOf("ValueLayout.OfChar", "ValueLayout.OfInt"),
        mapOf("ValueLayout.OfInt" to "int", "ValueLayout.OfChar" to "char"),
        mapOf("ValueLayout.OfInt" to 'I', "ValueLayout.OfChar" to 'C')
    ),
    SizingProcessor(WCHAR_T_LAYOUT, "Int"),
    "cint"
)
val intptr_t = dynamic(
    "intptr_t",
    "@FFMCLong long",
    memoryLayout = size_t.memoryLayout,
    processor = size_t.processor,
    "intptr_t"
)
val uintptr_t = dynamic(
    "uintptr_t",
    "@FFMCLong long",
    memoryLayout = size_t.memoryLayout,
    processor = size_t.processor,
    "uintptr_t"
)

val jboolean = value("jboolean", "boolean", BOOLEAN_LAYOUT, 'Z', "jboolean")
val jchar = value("jchar", "char", CHAR_LAYOUT, 'C', "jchar")
val jbyte = value("jbyte", "byte", BYTE_LAYOUT, 'B', "jbyte")
val jshort = value("jshort", "short", SHORT_LAYOUT, 'S', "jshort")
val jint = value("jint", "int", INT_LAYOUT, 'I', "jint")
val jlong = value("jlong", "long", LONG_LAYOUT, 'J', "jlong")
val jfloat = value("jfloat", "float", FLOAT_LAYOUT, 'F', "jfloat")
val jdouble = value("jdouble", "double", DOUBLE_LAYOUT, 'D', "jdouble")

fun findBuiltinType(name: String): DefinitionType? {
    return builtinType[name]
}

val int_boolean = CustomDefType(
    "int",
    "@FFMBooleanInt boolean",
    c_int.memoryLayout,
    object : DefTypeProcessor {
        override fun processDowncall(originalValue: String): String =
            "(($originalValue) ? 1 : 0)"

        override fun processUpcall(originalValue: String): String {
            return "(($originalValue) != 0)"
        }
    },
    "cint"
)
val char_boolean = CustomDefType(
    "char",
    "boolean",
    c_char.memoryLayout,
    object : DefTypeProcessor {
        override fun processDowncall(originalValue: String): String =
            "(($originalValue) ? (byte)1 : (byte)0)"

        override fun processUpcall(originalValue: String): String {
            return "(($originalValue) != 0)"
        }
    },
    "cchar"
)
val unsigned_char_boolean = char_boolean.copy(originalName = "unsigned char")
