package woowz_brigadir.lib.survivaltools.resources;

import net.minecraft.data.PackOutput;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;
import net.minecraftforge.common.data.LanguageProvider;
import woowz_brigadir.lib.survivaltools.Base;
import woowz_brigadir.lib.survivaltools.Resources;
import woowz_brigadir.lib.survivaltools.customcomponents.BlockInfo;

public class MLanguageProvider extends LanguageProvider implements IConditionBuilder {
    public final boolean ThatRussian;
    public MLanguageProvider(PackOutput output, boolean thatrussian) {
        super(output, Base.ModID, thatrussian?"ru_ru":"en_us");
        ThatRussian = thatrussian;
    }

    @Override
    protected void addTranslations() {
        String MID = Base.ModID;
        Resources.ITEMS.forEach(info -> {
            this.add("item."+MID+"."+info.getID(),ThatRussian?info.Name.Rus:info.Name.Eng);
        });

        Resources.BLOCKS.forEach(info -> {
            this.add("block."+MID+"."+info.getID(),ThatRussian?info.Name.Rus:info.Name.Eng);
            if(info.Info!=null) {
                BlockInfo i = info.Info;
                if (i.ExtraBlocks.CreateSlab){
                    this.add("block."+MID+"."+info.getID()+"_slab",ThatRussian?info.Name.Rus+" (плита)":info.Name.Eng+" (slab)");
                }
            }
        });
    }
}
