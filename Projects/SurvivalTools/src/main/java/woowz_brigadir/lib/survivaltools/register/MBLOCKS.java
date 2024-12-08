package woowz_brigadir.lib.survivaltools.register;

import com.mojang.logging.LogUtils;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import woowz_brigadir.lib.survivaltools.Base;
import woowz_brigadir.lib.survivaltools.Resources;
import woowz_brigadir.lib.survivaltools.customcomponents.ID_R_E;
import woowz_brigadir.lib.survivaltools.customcomponents.stobjects.STBlock;

import java.util.function.Supplier;

public class MBLOCKS {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, Base.ModID);
    public static void REGISTER(IEventBus bus){BLOCKS.register(bus);}

    public static void REGISTERBLOCK(STBlock info){
        Resources.REGISTERED_BLOCKS.put(info.getID(),MBLOCKS.Register_DefaultBlock(info.Name,()->new Block(BlockBehaviour.Properties.of())));
    }

    /*======================================================================*/

    /* Регистрация обычного блока */
    public static <T extends Block> RegistryObject<T> Register_DefaultBlock(ID_R_E name, Supplier<T> sup){
        String ID = name.ID;
        RegistryObject<T> result = BLOCKS.register(ID,sup);
        MITEMS.Register_Block(name,result);
        return result;
    }
}
