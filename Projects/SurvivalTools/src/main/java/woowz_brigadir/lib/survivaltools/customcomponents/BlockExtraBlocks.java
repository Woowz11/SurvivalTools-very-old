package woowz_brigadir.lib.survivaltools.customcomponents;

public class BlockExtraBlocks {
    public boolean CreateSlab = false;
    public boolean CreateStairs = false;

    public BlockExtraBlocks(){}
    public BlockExtraBlocks(boolean all){
        this.AllVariants(all);
    }

    public void AllVariants(boolean ExtraBlocks){
        CreateSlab = true;
        CreateStairs = true;
        if(ExtraBlocks){

        }
    }
}
