// This file is auto-generated. DO NOT EDIT!
package overrungl.nfd;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct NFDSaveDialogArgs {
        const nfdnfilteritem_t* filterList;
        nfdfiltersize_t filterCount;
        const nfdnchar_t* defaultPath;
        const nfdnchar_t* defaultName;
        nfdwindowhandle_t parentWindow;
    }""")
public interface NFDSaveDialogArgs {
    StructBinder<NFDSaveDialogArgs> $ = ffmStruct(NFDSaveDialogArgs.class)
        .m("filterList", NFDFilterItem.$.p())
        .m("filterCount", unsigned_int)
        .m("defaultPath", cchar.p())
        .m("defaultName", cchar.p())
        .m("parentWindow", NFDWindowHandle.$)
        .build();
    @Nullable NFDFilterItem filterList();
    int filterCount();
    MemorySegment defaultPath();
    MemorySegment defaultName();
    MemorySegment parentWindow();
    NFDSaveDialogArgs filterList(@Nullable NFDFilterItem filterList);
    NFDSaveDialogArgs filterCount(int filterCount);
    NFDSaveDialogArgs defaultPath(@FFMNullable MemorySegment defaultPath);
    NFDSaveDialogArgs defaultName(@FFMNullable MemorySegment defaultName);
    NFDSaveDialogArgs parentWindow(@FFMNullable MemorySegment parentWindow);
}
