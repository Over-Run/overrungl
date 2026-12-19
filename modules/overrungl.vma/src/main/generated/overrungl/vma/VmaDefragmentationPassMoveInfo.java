// This file is auto-generated. DO NOT EDIT!
package overrungl.vma;

import org.jspecify.annotations.*;
import org.lwjgl.system.ffm.*;
import java.lang.foreign.*;
import static org.lwjgl.system.ffm.FFM.*;

@FFMDefinition("""
    struct VmaDefragmentationPassMoveInfo {
        uint32_t moveCount;
        VmaDefragmentationMove* pMoves;
    }""")
public interface VmaDefragmentationPassMoveInfo {
    StructBinder<VmaDefragmentationPassMoveInfo> $ = ffmStruct(VmaDefragmentationPassMoveInfo.class)
        .m("moveCount", uint32_t)
        .m("pMoves", VmaDefragmentationMove.$.p())
        .build();
    int moveCount();
    @Nullable VmaDefragmentationMove pMoves();
    VmaDefragmentationPassMoveInfo moveCount(int moveCount);
    VmaDefragmentationPassMoveInfo pMoves(@Nullable VmaDefragmentationMove pMoves);
}
