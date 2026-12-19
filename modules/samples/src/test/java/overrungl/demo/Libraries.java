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

package overrungl.demo;

import overrungl.glfw.GLFW;
import overrungl.openal.AL;
import overrungl.openal.ALC;
import overrungl.shaderc.Shaderc;
import overrungl.stb.STBImage;
import overrungl.stb.STBImageWrite;
import overrungl.stb.STBPerlin;
import overrungl.stb.STBVorbis;

/// @since 0.3.0
public class Libraries {
    public static final GLFW glfw = GLFW.load();
    public static final AL al = AL.load();
    public static final ALC alc = ALC.load();
    public static final Shaderc shaderc = Shaderc.load();
    public static final STBImage stbi = STBImage.load();
    public static final STBImageWrite stbiw = STBImageWrite.load();
    public static final STBPerlin stb_perlin = STBPerlin.load();
    public static final STBVorbis stb_vorbis = STBVorbis.load();
}
