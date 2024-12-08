package woowz_brigadir.lib.survivaltools.register;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import woowz_brigadir.lib.survivaltools.Base;

import java.util.function.Supplier;

public class MBLOCKS {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, Base.ModID);
    public static void REGISTER(IEventBus bus){BLOCKS.register(bus);}

    public static final RegistryObject<Block> TEST_BLOCK = REGISTER_BLOCK("test_block",()->new Block(BlockBehaviour.Properties.of()));

    public static <T extends Block> RegistryObject<T> REGISTER_BLOCK(String name, Supplier<T> block){
        RegistryObject<T> result = BLOCKS.register(name,block);
        MITEMS.REGISTER_BLOCK(name,result);
        return result;
    }
}
