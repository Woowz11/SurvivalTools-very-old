package woowz_brigadir.lib.survivaltools.resources;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import woowz_brigadir.lib.survivaltools.Base;
import woowz_brigadir.lib.survivaltools.Resources;
import woowz_brigadir.lib.survivaltools.customcomponents.BlockInfo;

public class MBlockStateProvider extends BlockStateProvider {

    public MBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Base.ModID, exFileHelper);
    }

    private Block getBlock(String ID){
        return Resources.REGISTERED_BLOCKS.get(ID).get();
    }

    @Override
    protected void registerStatesAndModels() {
        Resources.BLOCKS.forEach(info -> {
            ResourceLocation T = ResourceLocation.fromNamespaceAndPath(Base.ModID,info.Texture.Base);
            this.simpleBlock(getBlock(info.getID()),this.models().cubeAll(info.getID(),T));
            if(info.Info!=null) {
                BlockInfo i = info.Info;
                if (i.ExtraBlocks.CreateSlab){
                    String id = info.getID()+"_slab";
                    this.slabBlock((SlabBlock)getBlock(id),this.models().slab(id,T,T,T),this.models().slabTop(id+"_top",T,T,T),this.models().cubeAll(info.getID(),T));
                }
            }
        });
    }
}
