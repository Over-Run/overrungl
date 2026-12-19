// This file is auto-generated. DO NOT EDIT!
package overrungl.nfd;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct NFDOpenDialogArgs {
        const nfdnfilteritem_t* filterList;
        nfdfiltersize_t filterCount;
        const nfdnchar_t* defaultPath;
        nfdwindowhandle_t parentWindow;
    }""")
public interface NFDOpenDialogArgs {
    StructBinder<NFDOpenDialogArgs> $ = ffmStruct(NFDOpenDialogArgs.class)
        .m("filterList", NFDFilterItem.$.p())
        .m("filterCount", unsigned_int)
        .m("defaultPath", cchar.p())
        .m("parentWindow", NFDWindowHandle.$)
        .build();
    @Nullable NFDFilterItem filterList();
    int filterCount();
    MemorySegment defaultPath();
    MemorySegment parentWindow();
    NFDOpenDialogArgs filterList(@Nullable NFDFilterItem filterList);
    NFDOpenDialogArgs filterCount(int filterCount);
    NFDOpenDialogArgs defaultPath(@FFMNullable MemorySegment defaultPath);
    NFDOpenDialogArgs parentWindow(@FFMNullable MemorySegment parentWindow);
}
