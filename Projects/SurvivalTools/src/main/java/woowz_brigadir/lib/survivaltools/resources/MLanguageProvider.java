package woowz_brigadir.lib.survivaltools.resources;

import net.minecraft.data.PackOutput;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;
import net.minecraftforge.common.data.LanguageProvider;
import woowz_brigadir.lib.survivaltools.Base;
import woowz_brigadir.lib.survivaltools.Resources;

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
        });
    }
}
