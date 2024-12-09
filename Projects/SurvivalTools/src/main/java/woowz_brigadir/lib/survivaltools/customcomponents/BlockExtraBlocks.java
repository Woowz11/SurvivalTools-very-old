package woowz_brigadir.lib.survivaltools.customcomponents;

public class BlockExtraBlocks {
    public boolean CreateStairs = false;
    public boolean CreateSlab = false;
    public boolean CreateVerticalSlab = false;

    public BlockExtraBlocks(){}
    public BlockExtraBlocks(boolean all){
        this.AllVariants(all);
    }

    public void AllVariants(boolean ExtraBlocks){
        CreateStairs = true;
        CreateSlab = true;
        CreateVerticalSlab = true;
        if(ExtraBlocks){

        }
    }
}
