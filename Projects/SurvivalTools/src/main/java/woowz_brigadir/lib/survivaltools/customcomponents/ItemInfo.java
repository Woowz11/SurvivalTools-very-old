package woowz_brigadir.lib.survivaltools.customcomponents;

public class ItemInfo {
    public final ItemTooltip Tooltip;
    public ItemInfo(ItemTooltip tooltip){
        Tooltip = tooltip;
    }
    public ItemInfo(){
        this(new ItemTooltip());
    }
}
