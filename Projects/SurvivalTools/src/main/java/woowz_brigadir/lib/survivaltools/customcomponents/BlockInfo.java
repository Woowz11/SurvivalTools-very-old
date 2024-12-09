package woowz_brigadir.lib.survivaltools.customcomponents;

public class BlockInfo {
    public final BlockMaterial Material;
    public final BlockExtraBlocks ExtraBlocks;

    public BlockInfo(BlockMaterial mat, BlockExtraBlocks extblock){
        Material = mat;
        ExtraBlocks = extblock;
    }
    public BlockInfo(BlockMaterial mat){
        this(mat,new BlockExtraBlocks());
    }
}
