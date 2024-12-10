package woowz_brigadir.lib.survivaltools.resources;

import com.mojang.logging.LogUtils;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ModelBuilder;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import woowz_brigadir.lib.survivaltools.Base;
import woowz_brigadir.lib.survivaltools.Resources;
import woowz_brigadir.lib.survivaltools.blockstateproperties.STSlabType;
import woowz_brigadir.lib.survivaltools.customblock.STSlabBlock;
import woowz_brigadir.lib.survivaltools.customcomponents.BlockInfo;
import woowz_brigadir.lib.survivaltools.customcomponents.stobjects.STBlock;

import java.util.HashMap;
import java.util.Map;

public class MBlockStateProvider extends BlockStateProvider {
    public MBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Base.ModID, exFileHelper);
    }

    private ModelFile GetModel(String ID){
        return (ModelFile)CustomModels.get(ID);
    }

    public static Map<String, ModelBuilder<?>> CustomModels = new HashMap<>();

    public void MODEL_SingleTexture(String ID, ResourceLocation RL, String TK, ResourceLocation T){
        LogUtils.getLogger().info("REGISTER MODEL "+ID);
        CustomModels.put(ID,this.models().singleTexture(ID,RL,TK,T));
    }

    public void REGISTERMODEL(STBlock info){
        ResourceLocation T = ResourceLocation.fromNamespaceAndPath(Base.ModID,info.Texture.Base);
        MODEL_SingleTexture(info.getID(), ResourceLocation.withDefaultNamespace("block/cube_all"),"all",T);
        if(info.Info!=null) {
            BlockInfo i = info.Info;
            if (i.ExtraBlocks.CreateSlab){
                String id = info.getID()+"_slab";
                MODEL_SingleTexture(id            , ResourceLocation.withDefaultNamespace("block/st_slab"      ),"all",T);
                MODEL_SingleTexture(id+"_top"  , ResourceLocation.withDefaultNamespace("block/st_slab_top"  ),"all",T);
                MODEL_SingleTexture(id+"_front", ResourceLocation.withDefaultNamespace("block/st_slab_front"),"all",T);
                MODEL_SingleTexture(id+"_back" , ResourceLocation.withDefaultNamespace("block/st_slab_back" ),"all",T);
                MODEL_SingleTexture(id+"_right", ResourceLocation.withDefaultNamespace("block/st_slab_right"),"all",T);
                MODEL_SingleTexture(id+"_left" , ResourceLocation.withDefaultNamespace("block/st_slab_left" ),"all",T);
            }
        }
    }

    /*======================================================================*/

    private Block getBlock(String ID){
        return Resources.REGISTERED_BLOCKS.get(ID).get();
    }

    public void REGISTERBS(STBlock info){
        this.simpleBlock(getBlock(info.getID()),GetModel(info.getID()));
        if(info.Info!=null) {
            BlockInfo i = info.Info;
            if (i.ExtraBlocks.CreateSlab){
                String id = info.getID()+"_slab";
                this.getVariantBuilder(getBlock(id))
                        .partialState().with(STSlabBlock.TYPE, STSlabType.BOTTOM).modelForState().modelFile(GetModel(id)).addModel()
                        .partialState().with(STSlabBlock.TYPE, STSlabType.TOP   ).modelForState().modelFile(GetModel(id+"_top"   )).addModel()
                        .partialState().with(STSlabBlock.TYPE, STSlabType.FRONT ).modelForState().modelFile(GetModel(id+"_front" )).addModel()
                        .partialState().with(STSlabBlock.TYPE, STSlabType.BACK  ).modelForState().modelFile(GetModel(id+"_back"  )).addModel()
                        .partialState().with(STSlabBlock.TYPE, STSlabType.RIGHT ).modelForState().modelFile(GetModel(id+"_right" )).addModel()
                        .partialState().with(STSlabBlock.TYPE, STSlabType.LEFT  ).modelForState().modelFile(GetModel(id+"_left"  )).addModel();
            }
        }
    }

    @Override
    protected void registerStatesAndModels() {
        Resources.BLOCKS.forEach(info -> {
            /* Регистрация моделей */
            REGISTERMODEL(info);
            /* Регистрация blockstate */
            REGISTERBS(info);
        });
    }
}
