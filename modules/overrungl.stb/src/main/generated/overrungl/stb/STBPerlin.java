// This file is auto-generated. DO NOT EDIT!
package overrungl.stb;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMCharset(FFMCharset.Type.UTF8)
@FFMJNI
@FFMPrefix("stb_perlin_")
@NullMarked
public interface STBPerlin {

    @FFMDefinition("float Java_org_lwjgl_stb_STBPerlin_stb_1perlin_1noise3(float x, float y, float z, int x_wrap, int y_wrap, int z_wrap)")
    @FFMName("Java_org_lwjgl_stb_STBPerlin_stb_1perlin_1noise3")
    @FFMNoPrefix
    float noise3(float x, float y, float z, int x_wrap, int y_wrap, int z_wrap);

    @FFMDefinition("float Java_org_lwjgl_stb_STBPerlin_stb_1perlin_1noise3_1seed(float x, float y, float z, int x_wrap, int y_wrap, int z_wrap, int seed)")
    @FFMName("Java_org_lwjgl_stb_STBPerlin_stb_1perlin_1noise3_1seed")
    @FFMNoPrefix
    float noise3_seed(float x, float y, float z, int x_wrap, int y_wrap, int z_wrap, int seed);

    @FFMDefinition("float Java_org_lwjgl_stb_STBPerlin_stb_1perlin_1ridge_1noise3(float x, float y, float z, float lacunarity, float gain, float offset, int octaves)")
    @FFMName("Java_org_lwjgl_stb_STBPerlin_stb_1perlin_1ridge_1noise3")
    @FFMNoPrefix
    float ridge_noise3(float x, float y, float z, float lacunarity, float gain, float offset, int octaves);

    @FFMDefinition("float Java_org_lwjgl_stb_STBPerlin_stb_1perlin_1fbm_1noise3(float x, float y, float z, float lacunarity, float gain, int octaves)")
    @FFMName("Java_org_lwjgl_stb_STBPerlin_stb_1perlin_1fbm_1noise3")
    @FFMNoPrefix
    float fbm_noise3(float x, float y, float z, float lacunarity, float gain, int octaves);

    @FFMDefinition("float Java_org_lwjgl_stb_STBPerlin_stb_1perlin_1turbulence_1noise3(float x, float y, float z, float lacunarity, float gain, int octaves)")
    @FFMName("Java_org_lwjgl_stb_STBPerlin_stb_1perlin_1turbulence_1noise3")
    @FFMNoPrefix
    float turbulence_noise3(float x, float y, float z, float lacunarity, float gain, int octaves);

    @FFMDefinition("float Java_org_lwjgl_stb_STBPerlin_stb_1perlin_1noise3_1wrap_1nonpow2(float x, float y, float z, int x_wrap, int y_wrap, int z_wrap, unsigned char seed)")
    @FFMName("Java_org_lwjgl_stb_STBPerlin_stb_1perlin_1noise3_1wrap_1nonpow2")
    @FFMNoPrefix
    float noise3_wrap_nonpow2(float x, float y, float z, int x_wrap, int y_wrap, int z_wrap, byte seed);


    static STBPerlin create(SymbolLookup lookup) {
        STBLibrary.init();
        var cfg = ffmConfigBuilder(MethodHandles.lookup()).withSymbolLookup(lookup).build();
        return ffmGenerate(STBPerlin.class, cfg);
    }

    static STBPerlin load() {
        return create(STBLibrary.lookup());
    }

}
