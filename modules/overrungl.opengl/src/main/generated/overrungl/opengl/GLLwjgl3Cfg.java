// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl;
import org.lwjgl.system.ffm.*;
import java.lang.invoke.*;
import static org.lwjgl.system.ffm.FFM.*;
final class GLLwjgl3Cfg {
    static void init() {
        FFMConfig cfg = ffmConfigBuilder(MethodHandles.lookup()).build();
        ffmConfig(overrungl.opengl.GLDrawArraysIndirectCommand.class, cfg);
        ffmConfig(overrungl.opengl.GLDrawElementsIndirectCommand.class, cfg);
        ffmConfig(overrungl.opengl.GLDebugProc.class, cfg);
        ffmConfig(overrungl.opengl.amd.GLDebugProcAMD.class, cfg);
    }
}
