package woowz_brigadir.lib.survivaltools.resources;

import net.minecraft.data.PackOutput;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;
import net.minecraftforge.common.data.LanguageProvider;
import woowz_brigadir.lib.survivaltools.Base;
import woowz_brigadir.lib.survivaltools.Resources;
import woowz_brigadir.lib.survivaltools.customcomponents.BlockInfo;
import woowz_brigadir.lib.survivaltools.customcomponents.ItemInfo;

public class MLanguageProvider extends LanguageProvider implements IConditionBuilder {
    public final boolean ThatRussian;
    public MLanguageProvider(PackOutput output, boolean thatrussian) {
        super(output, Base.ModID, thatrussian?"ru_ru":"en_us");
        ThatRussian = thatrussian;
    }

    private void addTranslationsForItemInfo(String ID,ItemInfo info,boolean ThatBlock){
        String id = (ThatBlock?"block":"item")+"."+Base.ModID+"."+ID;
        if(info.Tooltip.RusToolTip!="") {
            this.add(id + ".tooltip", ThatRussian?info.Tooltip.RusToolTip:info.Tooltip.EngToolTip);
        }
    }

    @Override
    protected void addTranslations() {
        String MID = Base.ModID;
        Resources.ITEMS.forEach(info -> {
            this.add("item."+MID+"."+info.getID(),ThatRussian?info.Name.Rus:info.Name.Eng);
            addTranslationsForItemInfo(info.getID(),info.IInfo,false);
        });

        Resources.BLOCKS.forEach(info -> {
            this.add("block."+MID+"."+info.getID(),ThatRussian?info.Name.Rus:info.Name.Eng);
            if(info.BInfo!=null) {
                BlockInfo i = info.BInfo;
                if (i.ExtraBlocks.CreateSlab){
                    this.add("block."+MID+"."+info.getID()+"_slab",ThatRussian?info.Name.Rus+" (плита)":info.Name.Eng+" (slab)");
                }
                if (i.ExtraBlocks.CreateStairs){
                    this.add("block."+MID+"."+info.getID()+"_stairs",ThatRussian?info.Name.Rus+" (ступеньки)":info.Name.Eng+" (stairs)");
                }
            }
            addTranslationsForItemInfo(info.getID(),info.IInfo,true);
        });
    }
}
