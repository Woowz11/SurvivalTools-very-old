package woowz_brigadir.lib.survivaltools.register;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import woowz_brigadir.lib.survivaltools.Base;
import woowz_brigadir.lib.survivaltools.Resources;
import woowz_brigadir.lib.survivaltools.custom.block.STBlockGenerator;
import woowz_brigadir.lib.survivaltools.custom.block.STSlabBlock;
import woowz_brigadir.lib.survivaltools.custom.block.STStairsBlock;
import woowz_brigadir.lib.survivaltools.customcomponents.BlockInfo;
import woowz_brigadir.lib.survivaltools.customcomponents.ID_R_E;
import woowz_brigadir.lib.survivaltools.customcomponents.stobjects.STBlock;

import java.util.function.Supplier;

public class MBLOCKS {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, Base.ModID);
    public static void REGISTER(IEventBus bus){BLOCKS.register(bus);}

    public static void REGISTERBLOCK(STBlock info){
        BlockBehaviour.Properties BB = BlockBehaviour.Properties.of();

        if(info.IsGenerator){
            Resources.REGISTERED_BLOCKS.put(info.getID(), Register_GeneratorBlock(info.Name, BB, info));
        }else {
            Resources.REGISTERED_BLOCKS.put(info.getID(), Register_DefaultBlock(info.Name, BB, info));

            if (info.BInfo != null) {
                BlockInfo i = info.BInfo;
                if (i.ExtraBlocks.CreateSlab) {
                    ID_R_E name = info.Name.cloneWithoutLang(info.getID() + "_slab");
                    Resources.REGISTERED_BLOCKS.put(name.ID, Register_SlabBlock(name, BB, info));
                }
                if (i.ExtraBlocks.CreateStairs) {
                    ID_R_E name = info.Name.cloneWithoutLang(info.getID() + "_stairs");
                    Resources.REGISTERED_BLOCKS.put(name.ID, Register_StairsBlock(name, BB, info));
                }
            }
        }
    }

    /*======================================================================*/

    /* Регистрация обычного блока */
    public static RegistryObject<Block> Register_DefaultBlock(ID_R_E name, BlockBehaviour.Properties sup, STBlock info){
        return Register_TBlock(name,()->new Block(sup),info);
    }

    /* Регистрация полублока блока */
    public static RegistryObject<Block> Register_SlabBlock(ID_R_E name, BlockBehaviour.Properties sup, STBlock info){
        return Register_TBlock(name,()->new STSlabBlock(sup),info);
    }

    /* Регистрация ступенек */
    public static RegistryObject<Block> Register_StairsBlock(ID_R_E name, BlockBehaviour.Properties sup, STBlock info){
        return Register_TBlock(name,()->new STStairsBlock(sup),info);
    }

    /* Регистрация генератора */
    public static RegistryObject<Block> Register_GeneratorBlock(ID_R_E name, BlockBehaviour.Properties sup, STBlock info){
        return Register_TBlock(name,()->new STBlockGenerator(sup),info);
    }

    /* Регистрация блока */
    public static <T extends Block> RegistryObject<T> Register_TBlock(ID_R_E name, Supplier<T> sup, STBlock info){
        String ID = name.ID;
        RegistryObject<T> result = BLOCKS.register(ID,sup);
        MITEMS.Register_Block(name,result,info.IInfo);
        return result;
    }
}
