package woowz_brigadir.lib.survivaltools.register;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import woowz_brigadir.lib.survivaltools.Base;
import woowz_brigadir.lib.survivaltools.Resources;
import woowz_brigadir.lib.survivaltools.customcomponents.BlockInfo;
import woowz_brigadir.lib.survivaltools.customcomponents.ID_R_E;
import woowz_brigadir.lib.survivaltools.customcomponents.stobjects.STBlock;

import java.util.function.Supplier;

public class MBLOCKS {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, Base.ModID);
    public static void REGISTER(IEventBus bus){BLOCKS.register(bus);}

    public static void REGISTERBLOCK(STBlock info){
        BlockBehaviour.Properties BB = BlockBehaviour.Properties.of();
        if(info.ThatDebug){
            BB.strength(-1, 3600000);
        }
        Resources.REGISTERED_BLOCKS.put(info.getID(),Register_DefaultBlock(info.Name,BB));

        if(info.Info!=null) {
            BlockInfo i = info.Info;
            if (i.ExtraBlocks.CreateSlab) {
                ID_R_E slab_name = info.Name.cloneWithoutLang(info.getID() + "_slab");
                Resources.REGISTERED_BLOCKS.put(slab_name.ID, Register_SlabBlock(slab_name, BB));
            }
        }
    }

    /*======================================================================*/

    /* Регистрация обычного блока */
    public static RegistryObject<Block> Register_DefaultBlock(ID_R_E name, BlockBehaviour.Properties sup){
        return Register_TBlock(name,()->new Block(sup));
    }

    /* Регистрация полублока блока */
    public static RegistryObject<Block> Register_SlabBlock(ID_R_E name, BlockBehaviour.Properties sup){
        return Register_TBlock(name,()->new SlabBlock(sup));
    }

    /* Регистрация блока */
    public static <T extends Block> RegistryObject<T> Register_TBlock(ID_R_E name, Supplier<T> sup){
        String ID = name.ID;
        RegistryObject<T> result = BLOCKS.register(ID,sup);
        MITEMS.Register_Block(name,result);
        return result;
    }
}
