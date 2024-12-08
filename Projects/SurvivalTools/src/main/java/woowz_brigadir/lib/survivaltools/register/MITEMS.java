package woowz_brigadir.lib.survivaltools.register;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import woowz_brigadir.lib.survivaltools.Base;

public class MITEMS {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Base.ModID);
    public static void REGISTER(IEventBus bus){ITEMS.register(bus);}

    public static final RegistryObject<Item> TEST = ITEMS.register("test",
            ()-> new Item(new Item.Properties()));

    public static <T extends Block> void REGISTER_BLOCK(String name, RegistryObject<T> block){
        ITEMS.register(name,()->new BlockItem(block.get(), new Item.Properties()));
    }
}
