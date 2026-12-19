// This file is auto-generated. DO NOT EDIT!

/// The OpenGL binding.
///
/// - [References](https://registry.khronos.org/OpenGL-Refpages/gl4/)
/// - [Registry](https://github.com/KhronosGroup/OpenGL-Registry)
module overrungl.opengl {
    exports overrungl.opengl;
    exports overrungl.opengl.amd;
    exports overrungl.opengl.arb;
    exports overrungl.opengl.ext;
    exports overrungl.opengl.khr;

    requires transitive overrungl.core;
    requires static org.jspecify;
    requires org.lwjgl.opengl;
}
