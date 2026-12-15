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
public interface GLFW {
    int GLFW_VERSION_MAJOR = 3;
    int GLFW_VERSION_MINOR = 5;
    int GLFW_VERSION_REVISION = 0;
    int GLFW_TRUE = 1;
    int GLFW_FALSE = 0;
    int GLFW_RELEASE = 0;
    int GLFW_PRESS = 1;
    int GLFW_REPEAT = 2;
    int GLFW_HAT_CENTERED = 0;
    int GLFW_HAT_UP = 1;
    int GLFW_HAT_RIGHT = 2;
    int GLFW_HAT_DOWN = 4;
    int GLFW_HAT_LEFT = 8;
    int GLFW_HAT_RIGHT_UP = (GLFW_HAT_RIGHT | GLFW_HAT_UP);
    int GLFW_HAT_RIGHT_DOWN = (GLFW_HAT_RIGHT | GLFW_HAT_DOWN);
    int GLFW_HAT_LEFT_UP = (GLFW_HAT_LEFT  | GLFW_HAT_UP);
    int GLFW_HAT_LEFT_DOWN = (GLFW_HAT_LEFT  | GLFW_HAT_DOWN);
    int GLFW_KEY_UNKNOWN = -1;
    int GLFW_KEY_SPACE = 32;
    int GLFW_KEY_APOSTROPHE = 39;
    int GLFW_KEY_COMMA = 44;
    int GLFW_KEY_MINUS = 45;
    int GLFW_KEY_PERIOD = 46;
    int GLFW_KEY_SLASH = 47;
    int GLFW_KEY_0 = 48;
    int GLFW_KEY_1 = 49;
    int GLFW_KEY_2 = 50;
    int GLFW_KEY_3 = 51;
    int GLFW_KEY_4 = 52;
    int GLFW_KEY_5 = 53;
    int GLFW_KEY_6 = 54;
    int GLFW_KEY_7 = 55;
    int GLFW_KEY_8 = 56;
    int GLFW_KEY_9 = 57;
    int GLFW_KEY_SEMICOLON = 59;
    int GLFW_KEY_EQUAL = 61;
    int GLFW_KEY_A = 65;
    int GLFW_KEY_B = 66;
    int GLFW_KEY_C = 67;
    int GLFW_KEY_D = 68;
    int GLFW_KEY_E = 69;
    int GLFW_KEY_F = 70;
    int GLFW_KEY_G = 71;
    int GLFW_KEY_H = 72;
    int GLFW_KEY_I = 73;
    int GLFW_KEY_J = 74;
    int GLFW_KEY_K = 75;
    int GLFW_KEY_L = 76;
    int GLFW_KEY_M = 77;
    int GLFW_KEY_N = 78;
    int GLFW_KEY_O = 79;
    int GLFW_KEY_P = 80;
    int GLFW_KEY_Q = 81;
    int GLFW_KEY_R = 82;
    int GLFW_KEY_S = 83;
    int GLFW_KEY_T = 84;
    int GLFW_KEY_U = 85;
    int GLFW_KEY_V = 86;
    int GLFW_KEY_W = 87;
    int GLFW_KEY_X = 88;
    int GLFW_KEY_Y = 89;
    int GLFW_KEY_Z = 90;
    int GLFW_KEY_LEFT_BRACKET = 91;
    int GLFW_KEY_BACKSLASH = 92;
    int GLFW_KEY_RIGHT_BRACKET = 93;
    int GLFW_KEY_GRAVE_ACCENT = 96;
    int GLFW_KEY_WORLD_1 = 161;
    int GLFW_KEY_WORLD_2 = 162;
    int GLFW_KEY_ESCAPE = 256;
    int GLFW_KEY_ENTER = 257;
    int GLFW_KEY_TAB = 258;
    int GLFW_KEY_BACKSPACE = 259;
    int GLFW_KEY_INSERT = 260;
    int GLFW_KEY_DELETE = 261;
    int GLFW_KEY_RIGHT = 262;
    int GLFW_KEY_LEFT = 263;
    int GLFW_KEY_DOWN = 264;
    int GLFW_KEY_UP = 265;
    int GLFW_KEY_PAGE_UP = 266;
    int GLFW_KEY_PAGE_DOWN = 267;
    int GLFW_KEY_HOME = 268;
    int GLFW_KEY_END = 269;
    int GLFW_KEY_CAPS_LOCK = 280;
    int GLFW_KEY_SCROLL_LOCK = 281;
    int GLFW_KEY_NUM_LOCK = 282;
    int GLFW_KEY_PRINT_SCREEN = 283;
    int GLFW_KEY_PAUSE = 284;
    int GLFW_KEY_F1 = 290;
    int GLFW_KEY_F2 = 291;
    int GLFW_KEY_F3 = 292;
    int GLFW_KEY_F4 = 293;
    int GLFW_KEY_F5 = 294;
    int GLFW_KEY_F6 = 295;
    int GLFW_KEY_F7 = 296;
    int GLFW_KEY_F8 = 297;
    int GLFW_KEY_F9 = 298;
    int GLFW_KEY_F10 = 299;
    int GLFW_KEY_F11 = 300;
    int GLFW_KEY_F12 = 301;
    int GLFW_KEY_F13 = 302;
    int GLFW_KEY_F14 = 303;
    int GLFW_KEY_F15 = 304;
    int GLFW_KEY_F16 = 305;
    int GLFW_KEY_F17 = 306;
    int GLFW_KEY_F18 = 307;
    int GLFW_KEY_F19 = 308;
    int GLFW_KEY_F20 = 309;
    int GLFW_KEY_F21 = 310;
    int GLFW_KEY_F22 = 311;
    int GLFW_KEY_F23 = 312;
    int GLFW_KEY_F24 = 313;
    int GLFW_KEY_F25 = 314;
    int GLFW_KEY_KP_0 = 320;
    int GLFW_KEY_KP_1 = 321;
    int GLFW_KEY_KP_2 = 322;
    int GLFW_KEY_KP_3 = 323;
    int GLFW_KEY_KP_4 = 324;
    int GLFW_KEY_KP_5 = 325;
    int GLFW_KEY_KP_6 = 326;
    int GLFW_KEY_KP_7 = 327;
    int GLFW_KEY_KP_8 = 328;
    int GLFW_KEY_KP_9 = 329;
    int GLFW_KEY_KP_DECIMAL = 330;
    int GLFW_KEY_KP_DIVIDE = 331;
    int GLFW_KEY_KP_MULTIPLY = 332;
    int GLFW_KEY_KP_SUBTRACT = 333;
    int GLFW_KEY_KP_ADD = 334;
    int GLFW_KEY_KP_ENTER = 335;
    int GLFW_KEY_KP_EQUAL = 336;
    int GLFW_KEY_LEFT_SHIFT = 340;
    int GLFW_KEY_LEFT_CONTROL = 341;
    int GLFW_KEY_LEFT_ALT = 342;
    int GLFW_KEY_LEFT_SUPER = 343;
    int GLFW_KEY_RIGHT_SHIFT = 344;
    int GLFW_KEY_RIGHT_CONTROL = 345;
    int GLFW_KEY_RIGHT_ALT = 346;
    int GLFW_KEY_RIGHT_SUPER = 347;
    int GLFW_KEY_MENU = 348;
    int GLFW_KEY_LAST = GLFW_KEY_MENU;
    int GLFW_MOD_SHIFT = 0x0001;
    int GLFW_MOD_CONTROL = 0x0002;
    int GLFW_MOD_ALT = 0x0004;
    int GLFW_MOD_SUPER = 0x0008;
    int GLFW_MOD_CAPS_LOCK = 0x0010;
    int GLFW_MOD_NUM_LOCK = 0x0020;
    int GLFW_MOUSE_BUTTON_1 = 0;
    int GLFW_MOUSE_BUTTON_2 = 1;
    int GLFW_MOUSE_BUTTON_3 = 2;
    int GLFW_MOUSE_BUTTON_4 = 3;
    int GLFW_MOUSE_BUTTON_5 = 4;
    int GLFW_MOUSE_BUTTON_6 = 5;
    int GLFW_MOUSE_BUTTON_7 = 6;
    int GLFW_MOUSE_BUTTON_8 = 7;
    int GLFW_MOUSE_BUTTON_LAST = GLFW_MOUSE_BUTTON_8;
    int GLFW_MOUSE_BUTTON_LEFT = GLFW_MOUSE_BUTTON_1;
    int GLFW_MOUSE_BUTTON_RIGHT = GLFW_MOUSE_BUTTON_2;
    int GLFW_MOUSE_BUTTON_MIDDLE = GLFW_MOUSE_BUTTON_3;
    int GLFW_JOYSTICK_1 = 0;
    int GLFW_JOYSTICK_2 = 1;
    int GLFW_JOYSTICK_3 = 2;
    int GLFW_JOYSTICK_4 = 3;
    int GLFW_JOYSTICK_5 = 4;
    int GLFW_JOYSTICK_6 = 5;
    int GLFW_JOYSTICK_7 = 6;
    int GLFW_JOYSTICK_8 = 7;
    int GLFW_JOYSTICK_9 = 8;
    int GLFW_JOYSTICK_10 = 9;
    int GLFW_JOYSTICK_11 = 10;
    int GLFW_JOYSTICK_12 = 11;
    int GLFW_JOYSTICK_13 = 12;
    int GLFW_JOYSTICK_14 = 13;
    int GLFW_JOYSTICK_15 = 14;
    int GLFW_JOYSTICK_16 = 15;
    int GLFW_JOYSTICK_LAST = GLFW_JOYSTICK_16;
    int GLFW_GAMEPAD_BUTTON_A = 0;
    int GLFW_GAMEPAD_BUTTON_B = 1;
    int GLFW_GAMEPAD_BUTTON_X = 2;
    int GLFW_GAMEPAD_BUTTON_Y = 3;
    int GLFW_GAMEPAD_BUTTON_LEFT_BUMPER = 4;
    int GLFW_GAMEPAD_BUTTON_RIGHT_BUMPER = 5;
    int GLFW_GAMEPAD_BUTTON_BACK = 6;
    int GLFW_GAMEPAD_BUTTON_START = 7;
    int GLFW_GAMEPAD_BUTTON_GUIDE = 8;
    int GLFW_GAMEPAD_BUTTON_LEFT_THUMB = 9;
    int GLFW_GAMEPAD_BUTTON_RIGHT_THUMB = 10;
    int GLFW_GAMEPAD_BUTTON_DPAD_UP = 11;
    int GLFW_GAMEPAD_BUTTON_DPAD_RIGHT = 12;
    int GLFW_GAMEPAD_BUTTON_DPAD_DOWN = 13;
    int GLFW_GAMEPAD_BUTTON_DPAD_LEFT = 14;
    int GLFW_GAMEPAD_BUTTON_LAST = GLFW_GAMEPAD_BUTTON_DPAD_LEFT;
    int GLFW_GAMEPAD_BUTTON_CROSS = GLFW_GAMEPAD_BUTTON_A;
    int GLFW_GAMEPAD_BUTTON_CIRCLE = GLFW_GAMEPAD_BUTTON_B;
    int GLFW_GAMEPAD_BUTTON_SQUARE = GLFW_GAMEPAD_BUTTON_X;
    int GLFW_GAMEPAD_BUTTON_TRIANGLE = GLFW_GAMEPAD_BUTTON_Y;
    int GLFW_GAMEPAD_AXIS_LEFT_X = 0;
    int GLFW_GAMEPAD_AXIS_LEFT_Y = 1;
    int GLFW_GAMEPAD_AXIS_RIGHT_X = 2;
    int GLFW_GAMEPAD_AXIS_RIGHT_Y = 3;
    int GLFW_GAMEPAD_AXIS_LEFT_TRIGGER = 4;
    int GLFW_GAMEPAD_AXIS_RIGHT_TRIGGER = 5;
    int GLFW_GAMEPAD_AXIS_LAST = GLFW_GAMEPAD_AXIS_RIGHT_TRIGGER;
    int GLFW_NO_ERROR = 0;
    int GLFW_NOT_INITIALIZED = 0x00010001;
    int GLFW_NO_CURRENT_CONTEXT = 0x00010002;
    int GLFW_INVALID_ENUM = 0x00010003;
    int GLFW_INVALID_VALUE = 0x00010004;
    int GLFW_OUT_OF_MEMORY = 0x00010005;
    int GLFW_API_UNAVAILABLE = 0x00010006;
    int GLFW_VERSION_UNAVAILABLE = 0x00010007;
    int GLFW_PLATFORM_ERROR = 0x00010008;
    int GLFW_FORMAT_UNAVAILABLE = 0x00010009;
    int GLFW_NO_WINDOW_CONTEXT = 0x0001000A;
    int GLFW_CURSOR_UNAVAILABLE = 0x0001000B;
    int GLFW_FEATURE_UNAVAILABLE = 0x0001000C;
    int GLFW_FEATURE_UNIMPLEMENTED = 0x0001000D;
    int GLFW_PLATFORM_UNAVAILABLE = 0x0001000E;
    int GLFW_FOCUSED = 0x00020001;
    int GLFW_ICONIFIED = 0x00020002;
    int GLFW_RESIZABLE = 0x00020003;
    int GLFW_VISIBLE = 0x00020004;
    int GLFW_DECORATED = 0x00020005;
    int GLFW_AUTO_ICONIFY = 0x00020006;
    int GLFW_FLOATING = 0x00020007;
    int GLFW_MAXIMIZED = 0x00020008;
    int GLFW_CENTER_CURSOR = 0x00020009;
    int GLFW_TRANSPARENT_FRAMEBUFFER = 0x0002000A;
    int GLFW_HOVERED = 0x0002000B;
    int GLFW_FOCUS_ON_SHOW = 0x0002000C;
    int GLFW_MOUSE_PASSTHROUGH = 0x0002000D;
    int GLFW_POSITION_X = 0x0002000E;
    int GLFW_POSITION_Y = 0x0002000F;
    int GLFW_RED_BITS = 0x00021001;
    int GLFW_GREEN_BITS = 0x00021002;
    int GLFW_BLUE_BITS = 0x00021003;
    int GLFW_ALPHA_BITS = 0x00021004;
    int GLFW_DEPTH_BITS = 0x00021005;
    int GLFW_STENCIL_BITS = 0x00021006;
    int GLFW_ACCUM_RED_BITS = 0x00021007;
    int GLFW_ACCUM_GREEN_BITS = 0x00021008;
    int GLFW_ACCUM_BLUE_BITS = 0x00021009;
    int GLFW_ACCUM_ALPHA_BITS = 0x0002100A;
    int GLFW_AUX_BUFFERS = 0x0002100B;
    int GLFW_STEREO = 0x0002100C;
    int GLFW_SAMPLES = 0x0002100D;
    int GLFW_SRGB_CAPABLE = 0x0002100E;
    int GLFW_REFRESH_RATE = 0x0002100F;
    int GLFW_DOUBLEBUFFER = 0x00021010;
    int GLFW_CLIENT_API = 0x00022001;
    int GLFW_CONTEXT_VERSION_MAJOR = 0x00022002;
    int GLFW_CONTEXT_VERSION_MINOR = 0x00022003;
    int GLFW_CONTEXT_REVISION = 0x00022004;
    int GLFW_CONTEXT_ROBUSTNESS = 0x00022005;
    int GLFW_OPENGL_FORWARD_COMPAT = 0x00022006;
    int GLFW_CONTEXT_DEBUG = 0x00022007;
    int GLFW_OPENGL_DEBUG_CONTEXT = GLFW_CONTEXT_DEBUG;
    int GLFW_OPENGL_PROFILE = 0x00022008;
    int GLFW_CONTEXT_RELEASE_BEHAVIOR = 0x00022009;
    int GLFW_CONTEXT_NO_ERROR = 0x0002200A;
    int GLFW_CONTEXT_CREATION_API = 0x0002200B;
    int GLFW_SCALE_TO_MONITOR = 0x0002200C;
    int GLFW_SCALE_FRAMEBUFFER = 0x0002200D;
    int GLFW_COCOA_RETINA_FRAMEBUFFER = 0x00023001;
    int GLFW_COCOA_FRAME_NAME = 0x00023002;
    int GLFW_COCOA_GRAPHICS_SWITCHING = 0x00023003;
    int GLFW_X11_CLASS_NAME = 0x00024001;
    int GLFW_X11_INSTANCE_NAME = 0x00024002;
    int GLFW_WIN32_KEYBOARD_MENU = 0x00025001;
    int GLFW_WIN32_SHOWDEFAULT = 0x00025002;
    int GLFW_WAYLAND_APP_ID = 0x00026001;
    int GLFW_NO_API = 0;
    int GLFW_OPENGL_API = 0x00030001;
    int GLFW_OPENGL_ES_API = 0x00030002;
    int GLFW_NO_ROBUSTNESS = 0;
    int GLFW_NO_RESET_NOTIFICATION = 0x00031001;
    int GLFW_LOSE_CONTEXT_ON_RESET = 0x00031002;
    int GLFW_OPENGL_ANY_PROFILE = 0;
    int GLFW_OPENGL_CORE_PROFILE = 0x00032001;
    int GLFW_OPENGL_COMPAT_PROFILE = 0x00032002;
    int GLFW_CURSOR = 0x00033001;
    int GLFW_STICKY_KEYS = 0x00033002;
    int GLFW_STICKY_MOUSE_BUTTONS = 0x00033003;
    int GLFW_LOCK_KEY_MODS = 0x00033004;
    int GLFW_RAW_MOUSE_MOTION = 0x00033005;
    int GLFW_UNLIMITED_MOUSE_BUTTONS = 0x00033006;
    int GLFW_CURSOR_NORMAL = 0x00034001;
    int GLFW_CURSOR_HIDDEN = 0x00034002;
    int GLFW_CURSOR_DISABLED = 0x00034003;
    int GLFW_CURSOR_CAPTURED = 0x00034004;
    int GLFW_ANY_RELEASE_BEHAVIOR = 0;
    int GLFW_RELEASE_BEHAVIOR_FLUSH = 0x00035001;
    int GLFW_RELEASE_BEHAVIOR_NONE = 0x00035002;
    int GLFW_NATIVE_CONTEXT_API = 0x00036001;
    int GLFW_EGL_CONTEXT_API = 0x00036002;
    int GLFW_OSMESA_CONTEXT_API = 0x00036003;
    int GLFW_ANGLE_PLATFORM_TYPE_NONE = 0x00037001;
    int GLFW_ANGLE_PLATFORM_TYPE_OPENGL = 0x00037002;
    int GLFW_ANGLE_PLATFORM_TYPE_OPENGLES = 0x00037003;
    int GLFW_ANGLE_PLATFORM_TYPE_D3D9 = 0x00037004;
    int GLFW_ANGLE_PLATFORM_TYPE_D3D11 = 0x00037005;
    int GLFW_ANGLE_PLATFORM_TYPE_VULKAN = 0x00037007;
    int GLFW_ANGLE_PLATFORM_TYPE_METAL = 0x00037008;
    int GLFW_WAYLAND_PREFER_LIBDECOR = 0x00038001;
    int GLFW_WAYLAND_DISABLE_LIBDECOR = 0x00038002;
    int GLFW_ANY_POSITION = 0x80000000;
    int GLFW_ARROW_CURSOR = 0x00036001;
    int GLFW_IBEAM_CURSOR = 0x00036002;
    int GLFW_CROSSHAIR_CURSOR = 0x00036003;
    int GLFW_POINTING_HAND_CURSOR = 0x00036004;
    int GLFW_RESIZE_EW_CURSOR = 0x00036005;
    int GLFW_RESIZE_NS_CURSOR = 0x00036006;
    int GLFW_RESIZE_NWSE_CURSOR = 0x00036007;
    int GLFW_RESIZE_NESW_CURSOR = 0x00036008;
    int GLFW_RESIZE_ALL_CURSOR = 0x00036009;
    int GLFW_NOT_ALLOWED_CURSOR = 0x0003600A;
    int GLFW_HRESIZE_CURSOR = GLFW_RESIZE_EW_CURSOR;
    int GLFW_VRESIZE_CURSOR = GLFW_RESIZE_NS_CURSOR;
    int GLFW_HAND_CURSOR = GLFW_POINTING_HAND_CURSOR;
    int GLFW_CONNECTED = 0x00040001;
    int GLFW_DISCONNECTED = 0x00040002;
    int GLFW_JOYSTICK_HAT_BUTTONS = 0x00050001;
    int GLFW_ANGLE_PLATFORM_TYPE = 0x00050002;
    int GLFW_PLATFORM = 0x00050003;
    int GLFW_COCOA_CHDIR_RESOURCES = 0x00051001;
    int GLFW_COCOA_MENUBAR = 0x00051002;
    int GLFW_X11_XCB_VULKAN_SURFACE = 0x00052001;
    int GLFW_WAYLAND_LIBDECOR = 0x00053001;
    int GLFW_ANY_PLATFORM = 0x00060000;
    int GLFW_PLATFORM_WIN32 = 0x00060001;
    int GLFW_PLATFORM_COCOA = 0x00060002;
    int GLFW_PLATFORM_WAYLAND = 0x00060003;
    int GLFW_PLATFORM_X11 = 0x00060004;
    int GLFW_PLATFORM_NULL = 0x00060005;
    int GLFW_DONT_CARE = -1;

    @FFMDefinition("GLFWboolean glfwInit()")
    @FFMBooleanInt boolean Init();

    @FFMDefinition("void glfwTerminate()")
    void Terminate();

    @FFMDefinition("void glfwInitHint(int hint, int value)")
    void InitHint(int hint, int value);

    @FFMDefinition("void glfwInitAllocator(const GLFWallocator* allocator)")
    void InitAllocator(@Nullable GLFWAllocator allocator);

    @FFMDefinition("void glfwInitVulkanLoader(PFN_vkGetInstanceProcAddr loader)")
    void InitVulkanLoader(@FFMNullable MemorySegment loader);

    @FFMDefinition("void glfwGetVersion(int* major, int* minor, int* rev)")
    void GetVersion(@FFMNullable MemorySegment major, @FFMNullable MemorySegment minor, @FFMNullable MemorySegment rev);

    @FFMDefinition("const char* glfwGetVersionString()")
    MemorySegment GetVersionString();

    @FFMDefinition("int glfwGetError(const char** description)")
    int GetError(@FFMNullable MemorySegment description);

    @FFMDefinition("GLFWerrorfun glfwSetErrorCallback(GLFWerrorfun callback)")
    MemorySegment SetErrorCallback(@FFMNullable MemorySegment callback);

    @FFMDefinition("GLFWerrorfun glfwSetErrorCallback(GLFWerrorfun callback)")
    MemorySegment SetErrorCallback(@Nullable Arena arena, @Nullable GLFWErrorFun callback);

    @FFMDefinition("int glfwGetPlatform()")
    int GetPlatform();

    @FFMDefinition("GLFWboolean glfwPlatformSupported(int platform)")
    @FFMBooleanInt boolean PlatformSupported(int platform);

    @FFMDefinition("GLFWmonitor** glfwGetMonitors(int* count)")
    MemorySegment GetMonitors(@FFMNullable MemorySegment count);

    @FFMDefinition("GLFWmonitor* glfwGetPrimaryMonitor()")
    MemorySegment GetPrimaryMonitor();

    @FFMDefinition("void glfwGetMonitorPos(GLFWmonitor* monitor, int* xpos, int* ypos)")
    void GetMonitorPos(@FFMNullable MemorySegment monitor, @FFMNullable MemorySegment xpos, @FFMNullable MemorySegment ypos);

    @FFMDefinition("void glfwGetMonitorWorkarea(GLFWmonitor* monitor, int* xpos, int* ypos, int* width, int* height)")
    void GetMonitorWorkarea(@FFMNullable MemorySegment monitor, @FFMNullable MemorySegment xpos, @FFMNullable MemorySegment ypos, @FFMNullable MemorySegment width, @FFMNullable MemorySegment height);

    @FFMDefinition("void glfwGetMonitorPhysicalSize(GLFWmonitor* monitor, int* widthMM, int* heightMM)")
    void GetMonitorPhysicalSize(@FFMNullable MemorySegment monitor, @FFMNullable MemorySegment widthMM, @FFMNullable MemorySegment heightMM);

    @FFMDefinition("void glfwGetMonitorContentScale(GLFWmonitor* monitor, float* xscale, float* yscale)")
    void GetMonitorContentScale(@FFMNullable MemorySegment monitor, @FFMNullable MemorySegment xscale, @FFMNullable MemorySegment yscale);

    @FFMDefinition("const char* glfwGetMonitorName(GLFWmonitor* monitor)")
    MemorySegment GetMonitorName(@FFMNullable MemorySegment monitor);

    @FFMDefinition("void glfwSetMonitorUserPointer(GLFWmonitor* monitor, void* pointer)")
    void SetMonitorUserPointer(@FFMNullable MemorySegment monitor, @FFMNullable MemorySegment pointer);

    @FFMDefinition("void* glfwGetMonitorUserPointer(GLFWmonitor* monitor)")
    MemorySegment GetMonitorUserPointer(@FFMNullable MemorySegment monitor);

    @FFMDefinition("GLFWmonitorfun glfwSetMonitorCallback(GLFWmonitorfun callback)")
    MemorySegment SetMonitorCallback(@FFMNullable MemorySegment callback);

    @FFMDefinition("GLFWmonitorfun glfwSetMonitorCallback(GLFWmonitorfun callback)")
    MemorySegment SetMonitorCallback(@Nullable Arena arena, @Nullable GLFWMonitorFun callback);

    @FFMDefinition("const GLFWvidmode* glfwGetVideoModes(GLFWmonitor* monitor, int* count)")
    @Nullable GLFWVidMode GetVideoModes(@FFMNullable MemorySegment monitor, @FFMNullable MemorySegment count);

    @FFMDefinition("const GLFWvidmode* glfwGetVideoMode(GLFWmonitor* monitor)")
    @Nullable GLFWVidMode GetVideoMode(@FFMNullable MemorySegment monitor);

    @FFMDefinition("void glfwSetGamma(GLFWmonitor* monitor, float gamma)")
    void SetGamma(@FFMNullable MemorySegment monitor, float gamma);

    @FFMDefinition("const GLFWgammaramp* glfwGetGammaRamp(GLFWmonitor* monitor)")
    @Nullable GLFWGammaRamp GetGammaRamp(@FFMNullable MemorySegment monitor);

    @FFMDefinition("void glfwSetGammaRamp(GLFWmonitor* monitor, const GLFWgammaramp* ramp)")
    void SetGammaRamp(@FFMNullable MemorySegment monitor, @Nullable GLFWGammaRamp ramp);

    @FFMDefinition("void glfwDefaultWindowHints()")
    void DefaultWindowHints();

    @FFMDefinition("void glfwWindowHint(int hint, int value)")
    void WindowHint(int hint, int value);

    @FFMDefinition("void glfwWindowHintString(int hint, const char* value)")
    void WindowHintString(int hint, @FFMNullable MemorySegment value);

    @FFMDefinition("GLFWwindow* glfwCreateWindow(int width, int height, const char* title, GLFWmonitor* monitor, GLFWwindow* share)")
    MemorySegment CreateWindow(int width, int height, @FFMNullable MemorySegment title, @FFMNullable MemorySegment monitor, @FFMNullable MemorySegment share);

    @FFMDefinition("void glfwDestroyWindow(GLFWwindow* window)")
    void DestroyWindow(@FFMNullable MemorySegment window);

    @FFMDefinition("GLFWboolean glfwWindowShouldClose(GLFWwindow* window)")
    @FFMBooleanInt boolean WindowShouldClose(@FFMNullable MemorySegment window);

    @FFMDefinition("void glfwSetWindowShouldClose(GLFWwindow* window, GLFWboolean value)")
    void SetWindowShouldClose(@FFMNullable MemorySegment window, @FFMBooleanInt boolean value);

    @FFMDefinition("const char* glfwGetWindowTitle(GLFWwindow* window)")
    MemorySegment GetWindowTitle(@FFMNullable MemorySegment window);

    @FFMDefinition("void glfwSetWindowTitle(GLFWwindow* window, const char* title)")
    void SetWindowTitle(@FFMNullable MemorySegment window, @FFMNullable MemorySegment title);

    @FFMDefinition("void glfwSetWindowIcon(GLFWwindow* window, int count, const GLFWimage* images)")
    void SetWindowIcon(@FFMNullable MemorySegment window, int count, @Nullable GLFWImage images);

    @FFMDefinition("void glfwGetWindowPos(GLFWwindow* window, int* xpos, int* ypos)")
    void GetWindowPos(@FFMNullable MemorySegment window, @FFMNullable MemorySegment xpos, @FFMNullable MemorySegment ypos);

    @FFMDefinition("void glfwSetWindowPos(GLFWwindow* window, int xpos, int ypos)")
    void SetWindowPos(@FFMNullable MemorySegment window, int xpos, int ypos);

    @FFMDefinition("void glfwGetWindowSize(GLFWwindow* window, int* width, int* height)")
    void GetWindowSize(@FFMNullable MemorySegment window, @FFMNullable MemorySegment width, @FFMNullable MemorySegment height);

    @FFMDefinition("void glfwSetWindowSizeLimits(GLFWwindow* window, int minwidth, int minheight, int maxwidth, int maxheight)")
    void SetWindowSizeLimits(@FFMNullable MemorySegment window, int minwidth, int minheight, int maxwidth, int maxheight);

    @FFMDefinition("void glfwSetWindowAspectRatio(GLFWwindow* window, int numer, int denom)")
    void SetWindowAspectRatio(@FFMNullable MemorySegment window, int numer, int denom);

    @FFMDefinition("void glfwSetWindowSize(GLFWwindow* window, int width, int height)")
    void SetWindowSize(@FFMNullable MemorySegment window, int width, int height);

    @FFMDefinition("void glfwGetFramebufferSize(GLFWwindow* window, int* width, int* height)")
    void GetFramebufferSize(@FFMNullable MemorySegment window, @FFMNullable MemorySegment width, @FFMNullable MemorySegment height);

    @FFMDefinition("void glfwGetWindowFrameSize(GLFWwindow* window, int* left, int* top, int* right, int* bottom)")
    void GetWindowFrameSize(@FFMNullable MemorySegment window, @FFMNullable MemorySegment left, @FFMNullable MemorySegment top, @FFMNullable MemorySegment right, @FFMNullable MemorySegment bottom);

    @FFMDefinition("void glfwGetWindowContentScale(GLFWwindow* window, float* xscale, float* yscale)")
    void GetWindowContentScale(@FFMNullable MemorySegment window, @FFMNullable MemorySegment xscale, @FFMNullable MemorySegment yscale);

    @FFMDefinition("float glfwGetWindowOpacity(GLFWwindow* window)")
    float GetWindowOpacity(@FFMNullable MemorySegment window);

    @FFMDefinition("void glfwSetWindowOpacity(GLFWwindow* window, float opacity)")
    void SetWindowOpacity(@FFMNullable MemorySegment window, float opacity);

    @FFMDefinition("void glfwIconifyWindow(GLFWwindow* window)")
    void IconifyWindow(@FFMNullable MemorySegment window);

    @FFMDefinition("void glfwRestoreWindow(GLFWwindow* window)")
    void RestoreWindow(@FFMNullable MemorySegment window);

    @FFMDefinition("void glfwMaximizeWindow(GLFWwindow* window)")
    void MaximizeWindow(@FFMNullable MemorySegment window);

    @FFMDefinition("void glfwShowWindow(GLFWwindow* window)")
    void ShowWindow(@FFMNullable MemorySegment window);

    @FFMDefinition("void glfwHideWindow(GLFWwindow* window)")
    void HideWindow(@FFMNullable MemorySegment window);

    @FFMDefinition("void glfwFocusWindow(GLFWwindow* window)")
    void FocusWindow(@FFMNullable MemorySegment window);

    @FFMDefinition("void glfwRequestWindowAttention(GLFWwindow* window)")
    void RequestWindowAttention(@FFMNullable MemorySegment window);

    @FFMDefinition("GLFWmonitor* glfwGetWindowMonitor(GLFWwindow* window)")
    MemorySegment GetWindowMonitor(@FFMNullable MemorySegment window);

    @FFMDefinition("void glfwSetWindowMonitor(GLFWwindow* window, GLFWmonitor* monitor, int xpos, int ypos, int width, int height, int refreshRate)")
    void SetWindowMonitor(@FFMNullable MemorySegment window, @FFMNullable MemorySegment monitor, int xpos, int ypos, int width, int height, int refreshRate);

    @FFMDefinition("int glfwGetWindowAttrib(GLFWwindow* window, int attrib)")
    int GetWindowAttrib(@FFMNullable MemorySegment window, int attrib);

    @FFMDefinition("void glfwSetWindowAttrib(GLFWwindow* window, int attrib, int value)")
    void SetWindowAttrib(@FFMNullable MemorySegment window, int attrib, int value);

    @FFMDefinition("void glfwSetWindowUserPointer(GLFWwindow* window, void* pointer)")
    void SetWindowUserPointer(@FFMNullable MemorySegment window, @FFMNullable MemorySegment pointer);

    @FFMDefinition("void* glfwGetWindowUserPointer(GLFWwindow* window)")
    MemorySegment GetWindowUserPointer(@FFMNullable MemorySegment window);

    @FFMDefinition("GLFWwindowposfun glfwSetWindowPosCallback(GLFWwindow* window, GLFWwindowposfun callback)")
    MemorySegment SetWindowPosCallback(@FFMNullable MemorySegment window, @FFMNullable MemorySegment callback);

    @FFMDefinition("GLFWwindowposfun glfwSetWindowPosCallback(GLFWwindow* window, GLFWwindowposfun callback)")
    MemorySegment SetWindowPosCallback(@Nullable Arena arena, @FFMNullable MemorySegment window, @Nullable GLFWWindowPosFun callback);

    @FFMDefinition("GLFWwindowsizefun glfwSetWindowSizeCallback(GLFWwindow* window, GLFWwindowsizefun callback)")
    MemorySegment SetWindowSizeCallback(@FFMNullable MemorySegment window, @FFMNullable MemorySegment callback);

    @FFMDefinition("GLFWwindowsizefun glfwSetWindowSizeCallback(GLFWwindow* window, GLFWwindowsizefun callback)")
    MemorySegment SetWindowSizeCallback(@Nullable Arena arena, @FFMNullable MemorySegment window, @Nullable GLFWWindowSizeFun callback);

    @FFMDefinition("GLFWwindowclosefun glfwSetWindowCloseCallback(GLFWwindow* window, GLFWwindowclosefun callback)")
    MemorySegment SetWindowCloseCallback(@FFMNullable MemorySegment window, @FFMNullable MemorySegment callback);

    @FFMDefinition("GLFWwindowclosefun glfwSetWindowCloseCallback(GLFWwindow* window, GLFWwindowclosefun callback)")
    MemorySegment SetWindowCloseCallback(@Nullable Arena arena, @FFMNullable MemorySegment window, @Nullable GLFWWindowCloseFun callback);

    @FFMDefinition("GLFWwindowrefreshfun glfwSetWindowRefreshCallback(GLFWwindow* window, GLFWwindowrefreshfun callback)")
    MemorySegment SetWindowRefreshCallback(@FFMNullable MemorySegment window, @FFMNullable MemorySegment callback);

    @FFMDefinition("GLFWwindowrefreshfun glfwSetWindowRefreshCallback(GLFWwindow* window, GLFWwindowrefreshfun callback)")
    MemorySegment SetWindowRefreshCallback(@Nullable Arena arena, @FFMNullable MemorySegment window, @Nullable GLFWWindowRefreshFun callback);

    @FFMDefinition("GLFWwindowfocusfun glfwSetWindowFocusCallback(GLFWwindow* window, GLFWwindowfocusfun callback)")
    MemorySegment SetWindowFocusCallback(@FFMNullable MemorySegment window, @FFMNullable MemorySegment callback);

    @FFMDefinition("GLFWwindowfocusfun glfwSetWindowFocusCallback(GLFWwindow* window, GLFWwindowfocusfun callback)")
    MemorySegment SetWindowFocusCallback(@Nullable Arena arena, @FFMNullable MemorySegment window, @Nullable GLFWWindowFocusFun callback);

    @FFMDefinition("GLFWwindowiconifyfun glfwSetWindowIconifyCallback(GLFWwindow* window, GLFWwindowiconifyfun callback)")
    MemorySegment SetWindowIconifyCallback(@FFMNullable MemorySegment window, @FFMNullable MemorySegment callback);

    @FFMDefinition("GLFWwindowiconifyfun glfwSetWindowIconifyCallback(GLFWwindow* window, GLFWwindowiconifyfun callback)")
    MemorySegment SetWindowIconifyCallback(@Nullable Arena arena, @FFMNullable MemorySegment window, @Nullable GLFWWindowIconifyFun callback);

    @FFMDefinition("GLFWwindowmaximizefun glfwSetWindowMaximizeCallback(GLFWwindow* window, GLFWwindowmaximizefun callback)")
    MemorySegment SetWindowMaximizeCallback(@FFMNullable MemorySegment window, @FFMNullable MemorySegment callback);

    @FFMDefinition("GLFWwindowmaximizefun glfwSetWindowMaximizeCallback(GLFWwindow* window, GLFWwindowmaximizefun callback)")
    MemorySegment SetWindowMaximizeCallback(@Nullable Arena arena, @FFMNullable MemorySegment window, @Nullable GLFWWindowMaximizeFun callback);

    @FFMDefinition("GLFWframebuffersizefun glfwSetFramebufferSizeCallback(GLFWwindow* window, GLFWframebuffersizefun callback)")
    MemorySegment SetFramebufferSizeCallback(@FFMNullable MemorySegment window, @FFMNullable MemorySegment callback);

    @FFMDefinition("GLFWframebuffersizefun glfwSetFramebufferSizeCallback(GLFWwindow* window, GLFWframebuffersizefun callback)")
    MemorySegment SetFramebufferSizeCallback(@Nullable Arena arena, @FFMNullable MemorySegment window, @Nullable GLFWFramebufferSizeFun callback);

    @FFMDefinition("GLFWwindowcontentscalefun glfwSetWindowContentScaleCallback(GLFWwindow* window, GLFWwindowcontentscalefun callback)")
    MemorySegment SetWindowContentScaleCallback(@FFMNullable MemorySegment window, @FFMNullable MemorySegment callback);

    @FFMDefinition("GLFWwindowcontentscalefun glfwSetWindowContentScaleCallback(GLFWwindow* window, GLFWwindowcontentscalefun callback)")
    MemorySegment SetWindowContentScaleCallback(@Nullable Arena arena, @FFMNullable MemorySegment window, @Nullable GLFWWindowContentScaleFun callback);

    @FFMDefinition("void glfwPollEvents()")
    void PollEvents();

    @FFMDefinition("void glfwWaitEvents()")
    void WaitEvents();

    @FFMDefinition("void glfwWaitEventsTimeout(double timeout)")
    void WaitEventsTimeout(double timeout);

    @FFMDefinition("void glfwPostEmptyEvent()")
    void PostEmptyEvent();

    @FFMDefinition("int glfwGetInputMode(GLFWwindow* window, int mode)")
    int GetInputMode(@FFMNullable MemorySegment window, int mode);

    @FFMDefinition("void glfwSetInputMode(GLFWwindow* window, int mode, int value)")
    void SetInputMode(@FFMNullable MemorySegment window, int mode, int value);

    @FFMDefinition("GLFWboolean glfwRawMouseMotionSupported()")
    @FFMBooleanInt boolean RawMouseMotionSupported();

    @FFMDefinition("const char* glfwGetKeyName(int key, int scancode)")
    MemorySegment GetKeyName(int key, int scancode);

    @FFMDefinition("int glfwGetKeyScancode(int key)")
    int GetKeyScancode(int key);

    @FFMDefinition("int glfwGetKey(GLFWwindow* window, int key)")
    int GetKey(@FFMNullable MemorySegment window, int key);

    @FFMDefinition("int glfwGetMouseButton(GLFWwindow* window, int button)")
    int GetMouseButton(@FFMNullable MemorySegment window, int button);

    @FFMDefinition("void glfwGetCursorPos(GLFWwindow* window, double* xpos, double* ypos)")
    void GetCursorPos(@FFMNullable MemorySegment window, @FFMNullable MemorySegment xpos, @FFMNullable MemorySegment ypos);

    @FFMDefinition("void glfwSetCursorPos(GLFWwindow* window, double xpos, double ypos)")
    void SetCursorPos(@FFMNullable MemorySegment window, double xpos, double ypos);

    @FFMDefinition("GLFWcursor* glfwCreateCursor(const GLFWimage* image, int xhot, int yhot)")
    MemorySegment CreateCursor(@Nullable GLFWImage image, int xhot, int yhot);

    @FFMDefinition("GLFWcursor* glfwCreateStandardCursor(int shape)")
    MemorySegment CreateStandardCursor(int shape);

    @FFMDefinition("void glfwDestroyCursor(GLFWcursor* cursor)")
    void DestroyCursor(@FFMNullable MemorySegment cursor);

    @FFMDefinition("void glfwSetCursor(GLFWwindow* window, GLFWcursor* cursor)")
    void SetCursor(@FFMNullable MemorySegment window, @FFMNullable MemorySegment cursor);

    @FFMDefinition("GLFWkeyfun glfwSetKeyCallback(GLFWwindow* window, GLFWkeyfun callback)")
    MemorySegment SetKeyCallback(@FFMNullable MemorySegment window, @FFMNullable MemorySegment callback);

    @FFMDefinition("GLFWkeyfun glfwSetKeyCallback(GLFWwindow* window, GLFWkeyfun callback)")
    MemorySegment SetKeyCallback(@Nullable Arena arena, @FFMNullable MemorySegment window, @Nullable GLFWKeyFun callback);

    @FFMDefinition("GLFWcharfun glfwSetCharCallback(GLFWwindow* window, GLFWcharfun callback)")
    MemorySegment SetCharCallback(@FFMNullable MemorySegment window, @FFMNullable MemorySegment callback);

    @FFMDefinition("GLFWcharfun glfwSetCharCallback(GLFWwindow* window, GLFWcharfun callback)")
    MemorySegment SetCharCallback(@Nullable Arena arena, @FFMNullable MemorySegment window, @Nullable GLFWCharFun callback);

    @FFMDefinition("GLFWmousebuttonfun glfwSetMouseButtonCallback(GLFWwindow* window, GLFWmousebuttonfun callback)")
    MemorySegment SetMouseButtonCallback(@FFMNullable MemorySegment window, @FFMNullable MemorySegment callback);

    @FFMDefinition("GLFWmousebuttonfun glfwSetMouseButtonCallback(GLFWwindow* window, GLFWmousebuttonfun callback)")
    MemorySegment SetMouseButtonCallback(@Nullable Arena arena, @FFMNullable MemorySegment window, @Nullable GLFWMouseButtonFun callback);

    @FFMDefinition("GLFWcursorposfun glfwSetCursorPosCallback(GLFWwindow* window, GLFWcursorposfun callback)")
    MemorySegment SetCursorPosCallback(@FFMNullable MemorySegment window, @FFMNullable MemorySegment callback);

    @FFMDefinition("GLFWcursorposfun glfwSetCursorPosCallback(GLFWwindow* window, GLFWcursorposfun callback)")
    MemorySegment SetCursorPosCallback(@Nullable Arena arena, @FFMNullable MemorySegment window, @Nullable GLFWCursorPosFun callback);

    @FFMDefinition("GLFWcursorenterfun glfwSetCursorEnterCallback(GLFWwindow* window, GLFWcursorenterfun callback)")
    MemorySegment SetCursorEnterCallback(@FFMNullable MemorySegment window, @FFMNullable MemorySegment callback);

    @FFMDefinition("GLFWcursorenterfun glfwSetCursorEnterCallback(GLFWwindow* window, GLFWcursorenterfun callback)")
    MemorySegment SetCursorEnterCallback(@Nullable Arena arena, @FFMNullable MemorySegment window, @Nullable GLFWCursorEnterFun callback);

    @FFMDefinition("GLFWscrollfun glfwSetScrollCallback(GLFWwindow* window, GLFWscrollfun callback)")
    MemorySegment SetScrollCallback(@FFMNullable MemorySegment window, @FFMNullable MemorySegment callback);

    @FFMDefinition("GLFWscrollfun glfwSetScrollCallback(GLFWwindow* window, GLFWscrollfun callback)")
    MemorySegment SetScrollCallback(@Nullable Arena arena, @FFMNullable MemorySegment window, @Nullable GLFWScrollFun callback);

    @FFMDefinition("GLFWdropfun glfwSetDropCallback(GLFWwindow* window, GLFWdropfun callback)")
    MemorySegment SetDropCallback(@FFMNullable MemorySegment window, @FFMNullable MemorySegment callback);

    @FFMDefinition("GLFWdropfun glfwSetDropCallback(GLFWwindow* window, GLFWdropfun callback)")
    MemorySegment SetDropCallback(@Nullable Arena arena, @FFMNullable MemorySegment window, @Nullable GLFWDropFun callback);

    @FFMDefinition("GLFWboolean glfwJoystickPresent(int jid)")
    @FFMBooleanInt boolean JoystickPresent(int jid);

    @FFMDefinition("const float* glfwGetJoystickAxes(int jid, int* count)")
    MemorySegment GetJoystickAxes(int jid, @FFMNullable MemorySegment count);

    @FFMDefinition("const unsigned char* glfwGetJoystickButtons(int jid, int* count)")
    MemorySegment GetJoystickButtons(int jid, @FFMNullable MemorySegment count);

    @FFMDefinition("const unsigned char* glfwGetJoystickHats(int jid, int* count)")
    MemorySegment GetJoystickHats(int jid, @FFMNullable MemorySegment count);

    @FFMDefinition("const char* glfwGetJoystickName(int jid)")
    MemorySegment GetJoystickName(int jid);

    @FFMDefinition("const char* glfwGetJoystickGUID(int jid)")
    MemorySegment GetJoystickGUID(int jid);

    @FFMDefinition("void glfwSetJoystickUserPointer(int jid, void* pointer)")
    void SetJoystickUserPointer(int jid, @FFMNullable MemorySegment pointer);

    @FFMDefinition("void* glfwGetJoystickUserPointer(int jid)")
    MemorySegment GetJoystickUserPointer(int jid);

    @FFMDefinition("GLFWboolean glfwJoystickIsGamepad(int jid)")
    @FFMBooleanInt boolean JoystickIsGamepad(int jid);

    @FFMDefinition("GLFWjoystickfun glfwSetJoystickCallback(GLFWjoystickfun callback)")
    MemorySegment SetJoystickCallback(@FFMNullable MemorySegment callback);

    @FFMDefinition("GLFWjoystickfun glfwSetJoystickCallback(GLFWjoystickfun callback)")
    MemorySegment SetJoystickCallback(@Nullable Arena arena, @Nullable GLFWJoystickFun callback);

    @FFMDefinition("GLFWboolean glfwUpdateGamepadMappings(const char* string)")
    @FFMBooleanInt boolean UpdateGamepadMappings(@FFMNullable MemorySegment string);

    @FFMDefinition("const char* glfwGetGamepadName(int jid)")
    MemorySegment GetGamepadName(int jid);

    @FFMDefinition("GLFWboolean glfwGetGamepadState(int jid, GLFWgamepadstate* state)")
    @FFMBooleanInt boolean GetGamepadState(int jid, @Nullable GLFWGamepadState state);

    @FFMDefinition("void glfwSetClipboardString(GLFWwindow* window, const char* string)")
    void SetClipboardString(@FFMNullable MemorySegment window, @FFMNullable MemorySegment string);

    @FFMDefinition("const char* glfwGetClipboardString(GLFWwindow* window)")
    MemorySegment GetClipboardString(@FFMNullable MemorySegment window);

    @FFMDefinition("double glfwGetTime()")
    double GetTime();

    @FFMDefinition("void glfwSetTime(double time)")
    void SetTime(double time);

    @FFMDefinition("uint64_t glfwGetTimerValue()")
    long GetTimerValue();

    @FFMDefinition("uint64_t glfwGetTimerFrequency()")
    long GetTimerFrequency();

    @FFMDefinition("void glfwMakeContextCurrent(GLFWwindow* window)")
    void MakeContextCurrent(@FFMNullable MemorySegment window);

    @FFMDefinition("GLFWwindow* glfwGetCurrentContext()")
    MemorySegment GetCurrentContext();

    @FFMDefinition("void glfwSwapBuffers(GLFWwindow* window)")
    void SwapBuffers(@FFMNullable MemorySegment window);

    @FFMDefinition("void glfwSwapInterval(int interval)")
    void SwapInterval(int interval);

    @FFMDefinition("GLFWboolean glfwExtensionSupported(const char* extension)")
    @FFMBooleanInt boolean ExtensionSupported(@FFMNullable MemorySegment extension);

    @FFMDefinition("GLFWglproc glfwGetProcAddress(const char* procname)")
    MemorySegment GetProcAddress(@FFMNullable MemorySegment procname);

    @FFMDefinition("GLFWboolean glfwVulkanSupported()")
    @FFMBooleanInt boolean VulkanSupported();

    @FFMDefinition("const char** glfwGetRequiredInstanceExtensions(uint32_t* count)")
    MemorySegment GetRequiredInstanceExtensions(@FFMNullable MemorySegment count);

    @FFMDefinition("GLFWvkproc glfwGetInstanceProcAddress(VkInstance instance, const char* procname)")
    MemorySegment GetInstanceProcAddress(@FFMNullable MemorySegment instance, @FFMNullable MemorySegment procname);

    @FFMDefinition("GLFWboolean glfwGetPhysicalDevicePresentationSupport(VkInstance instance, VkPhysicalDevice device, uint32_t queuefamily)")
    @FFMBooleanInt boolean GetPhysicalDevicePresentationSupport(@FFMNullable MemorySegment instance, @FFMNullable MemorySegment device, int queuefamily);

    @FFMDefinition("VkResult glfwCreateWindowSurface(VkInstance instance, GLFWwindow* window, const VkAllocationCallbacks* allocator, VkSurfaceKHR* surface)")
    int CreateWindowSurface(@FFMNullable MemorySegment instance, @FFMNullable MemorySegment window, @FFMNullable MemorySegment allocator, @FFMNullable MemorySegment surface);


    static GLFW create(SymbolLookup lookup) {
        GLFWLibrary.init();
        var cfg = ffmConfigBuilder(MethodHandles.lookup()).withSymbolLookup(lookup).build();
        return ffmGenerate(GLFW.class, cfg);
    }

    static GLFW load() {
        return create(GLFWLibrary.lookup());
    }

    /// Converts the given error code to a readable string.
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
    }
}
