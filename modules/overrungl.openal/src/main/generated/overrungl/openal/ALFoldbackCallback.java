// This file is auto-generated. DO NOT EDIT!
package overrungl.openal;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*ALFoldbackCallback)(ALenum event, ALsizei blockIndex)")
@FunctionalInterface
public interface ALFoldbackCallback {
    UpcallBinder<ALFoldbackCallback> $ = ffmUpcall(ALFoldbackCallback.class);
    void invoke(int event, int blockIndex);
}
