// This file is auto-generated. DO NOT EDIT!
package overrungl.glfw;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("glfw")
@NullMarked
public interface GLFWNative {

    @FFMDefinition("const char* glfwGetWin32Adapter(GLFWmonitor* monitor)")
    MemorySegment GetWin32Adapter(@FFMNullable MemorySegment monitor);

    @FFMDefinition("const char* glfwGetWin32Monitor(GLFWmonitor* monitor)")
    MemorySegment GetWin32Monitor(@FFMNullable MemorySegment monitor);

    @FFMDefinition("HWND glfwGetWin32Window(GLFWwindow* window)")
    MemorySegment GetWin32Window(@FFMNullable MemorySegment window);

    @FFMDefinition("HGLRC glfwGetWGLContext(GLFWwindow* window)")
    MemorySegment GetWGLContext(@FFMNullable MemorySegment window);

    @FFMDefinition("CGDirectDisplayID glfwGetCocoaMonitor(GLFWmonitor* monitor)")
    int GetCocoaMonitor(@FFMNullable MemorySegment monitor);

    @FFMDefinition("id glfwGetCocoaWindow(GLFWwindow* window)")
    MemorySegment GetCocoaWindow(@FFMNullable MemorySegment window);

    @FFMDefinition("id glfwGetCocoaView(GLFWwindow* window)")
    MemorySegment GetCocoaView(@FFMNullable MemorySegment window);

    @FFMDefinition("id glfwGetNSGLContext(GLFWwindow* window)")
    MemorySegment GetNSGLContext(@FFMNullable MemorySegment window);

    @FFMDefinition("Display* glfwGetX11Display()")
    MemorySegment GetX11Display();

    @FFMDefinition("RRCrtc glfwGetX11Adapter(GLFWmonitor* monitor)")
    @FFMCLong long GetX11Adapter(@FFMNullable MemorySegment monitor);

    @FFMDefinition("RROutput glfwGetX11Monitor(GLFWmonitor* monitor)")
    @FFMCLong long GetX11Monitor(@FFMNullable MemorySegment monitor);

    @FFMDefinition("Window glfwGetX11Window(GLFWwindow* window)")
    @FFMCLong long GetX11Window(@FFMNullable MemorySegment window);

    @FFMDefinition("void glfwSetX11SelectionString(const char* string)")
    void SetX11SelectionString(@FFMNullable MemorySegment string);

    @FFMDefinition("const char* glfwGetX11SelectionString()")
    MemorySegment GetX11SelectionString();

    @FFMDefinition("GLXContext glfwGetGLXContext(GLFWwindow* window)")
    MemorySegment GetGLXContext(@FFMNullable MemorySegment window);

    @FFMDefinition("GLXWindow glfwGetGLXWindow(GLFWwindow* window)")
    @FFMCLong long GetGLXWindow(@FFMNullable MemorySegment window);

    @FFMDefinition("GLFWboolean glfwGetGLXFBConfig(GLFWwindow* window, GLXFBConfig* config)")
    @FFMBooleanInt boolean GetGLXFBConfig(@FFMNullable MemorySegment window, @FFMNullable MemorySegment config);

    @FFMDefinition("struct wl_display * glfwGetWaylandDisplay()")
    MemorySegment GetWaylandDisplay();

    @FFMDefinition("struct wl_output * glfwGetWaylandMonitor(GLFWmonitor* monitor)")
    MemorySegment GetWaylandMonitor(@FFMNullable MemorySegment monitor);

    @FFMDefinition("struct wl_surface * glfwGetWaylandWindow(GLFWwindow* window)")
    MemorySegment GetWaylandWindow(@FFMNullable MemorySegment window);

    @FFMDefinition("EGLDisplay glfwGetEGLDisplay()")
    MemorySegment GetEGLDisplay();

    @FFMDefinition("EGLContext glfwGetEGLContext(GLFWwindow* window)")
    MemorySegment GetEGLContext(@FFMNullable MemorySegment window);

    @FFMDefinition("EGLSurface glfwGetEGLSurface(GLFWwindow* window)")
    MemorySegment GetEGLSurface(@FFMNullable MemorySegment window);

    @FFMDefinition("GLFWboolean glfwGetEGLConfig(GLFWwindow* window, EGLConfig* config)")
    @FFMBooleanInt boolean GetEGLConfig(@FFMNullable MemorySegment window, @FFMNullable MemorySegment config);

    @FFMDefinition("int glfwGetOSMesaColorBuffer(GLFWwindow* window, int* width, int* height, int* format, void** buffer)")
    int GetOSMesaColorBuffer(@FFMNullable MemorySegment window, @FFMNullable MemorySegment width, @FFMNullable MemorySegment height, @FFMNullable MemorySegment format, @FFMNullable MemorySegment buffer);

    @FFMDefinition("int glfwGetOSMesaDepthBuffer(GLFWwindow* window, int* width, int* height, int* bytesPerValue, void** buffer)")
    int GetOSMesaDepthBuffer(@FFMNullable MemorySegment window, @FFMNullable MemorySegment width, @FFMNullable MemorySegment height, @FFMNullable MemorySegment bytesPerValue, @FFMNullable MemorySegment buffer);

    @FFMDefinition("OSMesaContext glfwGetOSMesaContext(GLFWwindow* window)")
    MemorySegment GetOSMesaContext(@FFMNullable MemorySegment window);


    static GLFWNative create(SymbolLookup lookup) {
        GLFWLibrary.init();
        var cfg = ffmConfigBuilder(MethodHandles.lookup()).withSymbolLookup(lookup).build();
        return ffmGenerate(GLFWNative.class, cfg);
    }

    static GLFWNative load() {
        return create(GLFWLibrary.lookup());
    }

}
