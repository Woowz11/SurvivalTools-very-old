package woowz_brigadir.lib.survivaltools.resources;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import woowz_brigadir.lib.survivaltools.Base;
import woowz_brigadir.lib.survivaltools.Resources;

public class MBlockStateProvider extends BlockStateProvider {

    public MBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Base.ModID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        Resources.BLOCKS.forEach(info -> {
            Block block = Resources.REGISTERED_BLOCKS.get(info.getID()).get();
            this.simpleBlock(block,this.models().cubeAll(info.getID(),ResourceLocation.fromNamespaceAndPath(Base.ModID,info.Texture.Base)));
        });
    }
}
