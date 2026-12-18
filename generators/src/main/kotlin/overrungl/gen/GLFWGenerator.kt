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

const val glfwPackage = "overrungl.glfw"

fun generateGlfw(path: Path) {
    registerDefType("GLFWboolean", int_boolean)
    DefinitionFile("glfw3.gen").compile(
        glfwPackage,
        "GLFW",
        libraryClass = "GLFWLibrary",
        targetPath = path,
        prefix = "glfw",
        isNew = true,
        customCode =
            """    /// Converts the given error code to a readable string.
    ///
    /// This method is created by OverrunGL and does not belong to the original GLFW library.
    ///
    /// @param errorCode the error code.
    /// @return the error string.
    static @NonNull String glfwGetErrorString(int errorCode) {
        return switch (errorCode) {
            case GLFW_NO_ERROR -> "NO_ERROR";
            case GLFW_NOT_INITIALIZED -> "NOT_INITIALIZED";
            case GLFW_NO_CURRENT_CONTEXT -> "NO_CURRENT_CONTEXT";
            case GLFW_INVALID_ENUM -> "INVALID_ENUM";
            case GLFW_INVALID_VALUE -> "INVALID_VALUE";
            case GLFW_OUT_OF_MEMORY -> "OUT_OF_MEMORY";
            case GLFW_API_UNAVAILABLE -> "API_UNAVAILABLE";
            case GLFW_VERSION_UNAVAILABLE -> "VERSION_UNAVAILABLE";
            case GLFW_PLATFORM_ERROR -> "PLATFORM_ERROR";
            case GLFW_FORMAT_UNAVAILABLE -> "FORMAT_UNAVAILABLE";
            case GLFW_NO_WINDOW_CONTEXT -> "NO_WINDOW_CONTEXT";
            case GLFW_CURSOR_UNAVAILABLE -> "CURSOR_UNAVAILABLE";
            case GLFW_FEATURE_UNAVAILABLE -> "FEATURE_UNAVAILABLE";
            case GLFW_FEATURE_UNIMPLEMENTED -> "FEATURE_UNIMPLEMENTED";
            case GLFW_PLATFORM_UNAVAILABLE -> "PLATFORM_UNAVAILABLE";
            default -> overrungl.internal.RuntimeHelper.unknownToken(errorCode);
        };
    }

    /// Converts the given platform code to a debug string.
    ///
    /// This method is created by OverrunGL and does not belong to the original GLFW library.
    ///
    /// @param platformCode the platform code.
    /// @return the platform string.
    static @NonNull String glfwGetPlatformDebugString(int platformCode) {
        return switch (platformCode) {
            case GLFW_PLATFORM_WIN32 -> "PLATFORM_WIN32";
            case GLFW_PLATFORM_COCOA -> "PLATFORM_COCOA";
            case GLFW_PLATFORM_WAYLAND -> "PLATFORM_WAYLAND";
            case GLFW_PLATFORM_X11 -> "PLATFORM_X11";
            case GLFW_PLATFORM_NULL -> "PLATFORM_NULL";
            default -> overrungl.internal.RuntimeHelper.unknownToken(platformCode);
        };
    }

    /// Converts the given platform code to a readable string.
    ///
    /// This method is created by OverrunGL and does not belong to the original GLFW library.
    ///
    /// @param platformCode the platform code.
    /// @return the platform string.
    static @NonNull String glfwGetPlatformString(int platformCode) {
        return switch (platformCode) {
            case GLFW_PLATFORM_WIN32 -> "Win32";
            case GLFW_PLATFORM_COCOA -> "Cocoa";
            case GLFW_PLATFORM_WAYLAND -> "Wayland";
            case GLFW_PLATFORM_X11 -> "X11";
            case GLFW_PLATFORM_NULL -> "Null";
            default -> overrungl.internal.RuntimeHelper.unknownToken(platformCode);
        };
    }""".trimIndent().prependIndent("    ")
    )
    DefinitionFile("glfw3native.gen").compile(
        glfwPackage,
        "GLFWNative",
        libraryClass = "GLFWLibrary",
        targetPath = path,
        prefix = "glfw",
        isNew = true
    )

    generateLookupAccessor(
        packageName = glfwPackage,
        className = "GLFWLibrary",
        moduleName = "glfw",
        lwjglLib = "org.lwjgl.glfw.GLFW.getLibrary()",
        targetPath = path
    )
}
