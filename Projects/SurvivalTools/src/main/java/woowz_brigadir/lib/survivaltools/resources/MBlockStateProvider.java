package woowz_brigadir.lib.survivaltools.resources;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ModelBuilder;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import woowz_brigadir.lib.survivaltools.Base;
import woowz_brigadir.lib.survivaltools.Resources;
import woowz_brigadir.lib.survivaltools.blockstateproperties.STBlockDirection;
import woowz_brigadir.lib.survivaltools.blockstateproperties.STBlockDirectionRotation;
import woowz_brigadir.lib.survivaltools.custom.block.STSlabBlock;
import woowz_brigadir.lib.survivaltools.custom.block.STStairsBlock;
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
        CustomModels.put(ID,this.models().singleTexture(ID,RL,TK,T));
    }

    public void REGISTERMODEL(STBlock info){
        ResourceLocation T = ResourceLocation.fromNamespaceAndPath(Base.ModID,info.Texture.Base);
        MODEL_SingleTexture(info.getID(), ResourceLocation.withDefaultNamespace("block/cube_all"),"all",T);
        if(info.BInfo!=null) {
            BlockInfo i = info.BInfo;
            if (i.ExtraBlocks.CreateSlab){
                MODEL_SingleTexture(info.getID()+"_slab"     , ResourceLocation.withDefaultNamespace("block/st_slab"     ),"all",T);
                MODEL_SingleTexture(info.getID()+"_slab_side", ResourceLocation.withDefaultNamespace("block/st_slab_side"),"all",T);
            }
            if (i.ExtraBlocks.CreateSlab) {
                MODEL_SingleTexture(info.getID()+"_stairs",ResourceLocation.withDefaultNamespace("block/st_stairs"),"all",T);
                MODEL_SingleTexture(info.getID()+"_stairs_side",ResourceLocation.withDefaultNamespace("block/st_stairs_side"),"all",T);
            }
        }
    }

    /*======================================================================*/

    private Block getBlock(String ID){
        return Resources.REGISTERED_BLOCKS.get(ID).get();
    }

    public void REGISTERBS(STBlock info){
        this.simpleBlock(getBlock(info.getID()),GetModel(info.getID()));
        if(info.BInfo!=null) {
            BlockInfo i = info.BInfo;
            if (i.ExtraBlocks.CreateSlab){
                String id = info.getID()+"_slab";
                ModelFile MF_Slab     = GetModel(id);
                ModelFile MF_SlabSide = GetModel(id+"_side");
                this.getVariantBuilder(getBlock(id))
                        .partialState().with(STSlabBlock.TYPE, STBlockDirection.BOTTOM).modelForState().modelFile(MF_Slab    ).uvLock(true).addModel()
                        .partialState().with(STSlabBlock.TYPE, STBlockDirection.TOP   ).modelForState().modelFile(MF_Slab    ).uvLock(true).rotationX(180).addModel()
                        .partialState().with(STSlabBlock.TYPE, STBlockDirection.RIGHT ).modelForState().modelFile(MF_SlabSide).uvLock(true).rotationY(270).addModel()
                        .partialState().with(STSlabBlock.TYPE, STBlockDirection.LEFT  ).modelForState().modelFile(MF_SlabSide).uvLock(true).rotationY(90 ).addModel()
                        .partialState().with(STSlabBlock.TYPE, STBlockDirection.FRONT ).modelForState().modelFile(MF_SlabSide).uvLock(true).rotationY(180).addModel()
                        .partialState().with(STSlabBlock.TYPE, STBlockDirection.BACK  ).modelForState().modelFile(MF_SlabSide).uvLock(true).addModel();
            }
            if (i.ExtraBlocks.CreateStairs){
                String id = info.getID()+"_stairs";
                ModelFile MF_Stairs     = GetModel(id);
                ModelFile MF_StairsSide = GetModel(id+"_side");
                this.getVariantBuilder(getBlock(id))
                        .partialState().with(STStairsBlock.TYPE, STBlockDirectionRotation.BOTTOM_B).modelForState().modelFile(MF_Stairs    ).uvLock(true).addModel()
                        .partialState().with(STStairsBlock.TYPE, STBlockDirectionRotation.BOTTOM_F).modelForState().modelFile(MF_Stairs    ).uvLock(true).rotationY(180).addModel()
                        .partialState().with(STStairsBlock.TYPE, STBlockDirectionRotation.BOTTOM_R).modelForState().modelFile(MF_Stairs    ).uvLock(true).rotationY(270).addModel()
                        .partialState().with(STStairsBlock.TYPE, STBlockDirectionRotation.BOTTOM_L).modelForState().modelFile(MF_Stairs    ).uvLock(true).rotationY(90 ).addModel()
                        .partialState().with(STStairsBlock.TYPE, STBlockDirectionRotation.TOP_B   ).modelForState().modelFile(MF_Stairs    ).uvLock(true).rotationX(180).rotationY(180).addModel()
                        .partialState().with(STStairsBlock.TYPE, STBlockDirectionRotation.TOP_F   ).modelForState().modelFile(MF_Stairs    ).uvLock(true).rotationX(180).addModel()
                        .partialState().with(STStairsBlock.TYPE, STBlockDirectionRotation.TOP_R   ).modelForState().modelFile(MF_Stairs    ).uvLock(true).rotationX(180).rotationY(90 ).addModel()
                        .partialState().with(STStairsBlock.TYPE, STBlockDirectionRotation.TOP_L   ).modelForState().modelFile(MF_Stairs    ).uvLock(true).rotationX(180).rotationY(270).addModel()
                        .partialState().with(STStairsBlock.TYPE, STBlockDirectionRotation.RIGHT   ).modelForState().modelFile(MF_StairsSide).uvLock(true).addModel()
                        .partialState().with(STStairsBlock.TYPE, STBlockDirectionRotation.LEFT    ).modelForState().modelFile(MF_StairsSide).uvLock(true).rotationY(180).addModel()
                        .partialState().with(STStairsBlock.TYPE, STBlockDirectionRotation.FRONT   ).modelForState().modelFile(MF_StairsSide).uvLock(true).rotationY(270).addModel()
                        .partialState().with(STStairsBlock.TYPE, STBlockDirectionRotation.BACK    ).modelForState().modelFile(MF_StairsSide).uvLock(true).rotationY(90 ).addModel();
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
