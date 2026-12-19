// This file is auto-generated. DO NOT EDIT!
package overrungl.shaderc;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("shaderc_include_result* (*ShadercIncludeResolveFn)(void* user_data, const char* requested_source, int type, const char* requesting_source, size_t include_depth)")
@FunctionalInterface
public interface ShadercIncludeResolveFn {
    UpcallBinder<ShadercIncludeResolveFn> $ = ffmUpcall(ShadercIncludeResolveFn.class);
    MemorySegment invoke(@FFMNullable MemorySegment user_data, @FFMNullable MemorySegment requested_source, int type, @FFMNullable MemorySegment requesting_source, @FFMCLong long include_depth);
}
