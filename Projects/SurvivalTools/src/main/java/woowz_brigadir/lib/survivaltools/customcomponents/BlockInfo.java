package woowz_brigadir.lib.survivaltools.customcomponents;

import woowz_brigadir.lib.survivaltools.RE;

public class BlockInfo {
    public final BlockMaterial Material;
    public final BlockExtraBlocks ExtraBlocks;

    public BlockInfo(BlockMaterial mat, BlockExtraBlocks extblock){
        Material = (mat==null? RE.MAT_DEBUG:mat);
        ExtraBlocks = extblock;
    }
    public BlockInfo(BlockMaterial mat){
        this(mat,new BlockExtraBlocks());
    }
}
