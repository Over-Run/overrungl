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

package overrungl.opengl;

import java.lang.invoke.MethodHandles;
import java.util.Optional;

import static org.lwjgl.system.ffm.FFM.ffmConfigBuilder;
import static org.lwjgl.system.ffm.FFM.ffmGenerate;

/**
 * The latest OpenGL functions in core profile.
 *
 * @author squid233
 * @since 0.1.0
 */
public final class GL {
    static {
        GLLwjgl3Cfg.init();
    }

    public static <T> T load(Class<T> tClass, GLLoadFunc func) {
        return ffmGenerate(tClass, ffmConfigBuilder(MethodHandles.lookup())
            .withSymbolLookup(name -> Optional.of(func.invoke(name)))
            .build());
    }
}
