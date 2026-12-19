// This file is auto-generated. DO NOT EDIT!
package overrungl.opengl.ext;
import java.lang.foreign.*;
import java.lang.invoke.*;
import org.jspecify.annotations.*;
import overrungl.util.*;
import org.lwjgl.system.ffm.*;
import overrungl.opengl.*;
import static overrungl.internal.RuntimeHelper.*;
/// `GL_EXT_debug_marker`
@FFMCharset(FFMCharset.Type.UTF8)
@FFMPrefix("gl")
@NullMarked
public interface GLEXTDebugMarker {

    @FFMDefinition("void glInsertEventMarkerEXT(GLsizei length, const GLchar* marker)")
    void InsertEventMarkerEXT(int length, @FFMNullable MemorySegment marker);

    @FFMDefinition("void glPushGroupMarkerEXT(GLsizei length, const GLchar* marker)")
    void PushGroupMarkerEXT(int length, @FFMNullable MemorySegment marker);

    @FFMDefinition("void glPopGroupMarkerEXT()")
    void PopGroupMarkerEXT();

}
