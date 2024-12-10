package woowz_brigadir.lib.survivaltools.register;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import woowz_brigadir.lib.survivaltools.Base;
import woowz_brigadir.lib.survivaltools.Resources;
import woowz_brigadir.lib.survivaltools.custom.item.STCustomItem;
import woowz_brigadir.lib.survivaltools.custom.item.STCustomItemBlock;
import woowz_brigadir.lib.survivaltools.customcomponents.ID_R_E;
import woowz_brigadir.lib.survivaltools.customcomponents.ItemInfo;
import woowz_brigadir.lib.survivaltools.customcomponents.stobjects.STItem;

import java.util.function.Supplier;

public class MITEMS {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Base.ModID);
    public static void REGISTER(IEventBus bus){ITEMS.register(bus);}

    public static void REGISTERITEM(STItem info){
        Resources.REGISTERED_ITEMS.put(info.getID(),MITEMS.Register_DefaultItem(info.Name,()->new STCustomItem(info.getID(), new Item.Properties(),info.IInfo)));
    }

    /*======================================================================*/

    /* Регистрация обычного предмета */
    public static <T extends Item> RegistryObject<T> Register_DefaultItem(ID_R_E name, Supplier<T> sup){
        return ITEMS.register(name.ID,sup);
    }

    /* Регистрация блочного предмета */
    public static <T extends Block> void Register_Block(ID_R_E name, RegistryObject<T> block, ItemInfo info){
        Resources.REGISTERED_ITEMS.put(name.ID,MITEMS.Register_DefaultItem(name,()->new STCustomItemBlock(name.ID,block.get(),new Item.Properties(),info)));
    }
}
