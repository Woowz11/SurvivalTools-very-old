package woowz_brigadir.lib.survivaltools.resources;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.model.generators.BlockModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import woowz_brigadir.lib.survivaltools.Base;
import woowz_brigadir.lib.survivaltools.Resources;

public class MBlockModelProvider extends BlockModelProvider {
    public MBlockModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Base.ModID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        Resources.BLOCKS.forEach(info -> {
            this.singleTexture(info.getID(), ResourceLocation.withDefaultNamespace("block/cube_all"),"all",ResourceLocation.fromNamespaceAndPath(Base.ModID,info.Texture.Base));
        });
    }
}
