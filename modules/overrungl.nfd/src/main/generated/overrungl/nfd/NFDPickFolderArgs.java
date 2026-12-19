// This file is auto-generated. DO NOT EDIT!
package overrungl.nfd;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct NFDPickFolderArgs {
        const nfdnchar_t* defaultPath;
        nfdwindowhandle_t parentWindow;
    }""")
public interface NFDPickFolderArgs {
    StructBinder<NFDPickFolderArgs> $ = ffmStruct(NFDPickFolderArgs.class)
        .m("defaultPath", cchar.p())
        .m("parentWindow", NFDWindowHandle.$)
        .build();
    MemorySegment defaultPath();
    MemorySegment parentWindow();
    NFDPickFolderArgs defaultPath(@FFMNullable MemorySegment defaultPath);
    NFDPickFolderArgs parentWindow(@FFMNullable MemorySegment parentWindow);
}
