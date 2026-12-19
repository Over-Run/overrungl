// This file is auto-generated. DO NOT EDIT!
package overrungl.shaderc;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("void (*ShadercIncludeResultReleaseFn)(void* user_data, shaderc_include_result* include_result)")
@FunctionalInterface
public interface ShadercIncludeResultReleaseFn {
    UpcallBinder<ShadercIncludeResultReleaseFn> $ = ffmUpcall(ShadercIncludeResultReleaseFn.class);
    void invoke(@FFMNullable MemorySegment user_data, @Nullable ShadercIncludeResult include_result);
}
