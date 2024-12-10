package woowz_brigadir.lib.survivaltools.customcomponents;

public class ItemTooltip {
    public final String RusToolTip;
    public final String EngToolTip;
    public ItemTooltip(String rus, String eng){
        RusToolTip = rus; EngToolTip = eng;
    }
    public ItemTooltip(String rus){
        RusToolTip = rus; EngToolTip = "";
    }
    public ItemTooltip(){
        RusToolTip = ""; EngToolTip = "";
    }

    public String toString(){
        return RusToolTip+" | "+EngToolTip;
    }
}
