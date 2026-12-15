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

enum class AllocatorRequirement {
    NONE,
    SEGMENT_ALLOCATOR,
    ARENA
}

/**
 * @author squid233
 * @since 0.1.0
 */
data class DefinitionFunction(
    val returnType: DefinitionType,
    val name: String,
    val parameters: List<DefTypeNamePair>,
    val optional: Boolean,
    val entrypoint: String,
    val body: String?,
    val symbolNotFoundError: String = "SymbolNotFoundError"
) {
    val requireAllocator: Boolean
        get() = returnType is GroupLayoutType

    val allocatorRequirement: AllocatorRequirement by lazy {
        if (parameters.any { it.type is UpcallType }) AllocatorRequirement.ARENA
        else if (returnType is GroupLayoutType || parameters.any { it.type is GroupLayoutType }) AllocatorRequirement.SEGMENT_ALLOCATOR
        else AllocatorRequirement.NONE
    }

    val javaReturnType: String by lazy {
        when (returnType) {
            is GroupLayoutType -> "@FFMByValue ${returnType.name}"
            is PointerType if returnType.type is GroupLayoutType && !returnType.type.opaque -> "@Nullable ${returnType.type.name}"
            else -> returnType.javaType
        }
    }
}
