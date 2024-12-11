package woowz_brigadir.lib.survivaltools.custom.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import woowz_brigadir.lib.survivaltools.Base;
import woowz_brigadir.lib.survivaltools.ST;
import woowz_brigadir.lib.survivaltools.customcomponents.ItemInfo;

import java.util.List;

public class STCustomItem extends Item {
    private final ItemInfo info;
    private final boolean ThatBlockItem;
    private final String ID;

    public STCustomItem(String id,boolean tbi, Properties prop, ItemInfo i) {
        super(prop);
        ThatBlockItem = tbi;
        info = i;
        ID = id;
    }
    public STCustomItem(String id, Properties prop, ItemInfo i) {
        this(id,false,prop,i);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> result, TooltipFlag flag){
        if(info.Tooltip.RusToolTip!=""){
            String text = "§7"+Component.translatable((ThatBlockItem?"block":"item")+"."+Base.ModID+"."+ ST.RemoveFromIDSlabsStairsETC(ID) +".tooltip").getString();
            result.add(Component.literal(text));
        }
        super.appendHoverText(stack,context,result,flag);
    }
}
