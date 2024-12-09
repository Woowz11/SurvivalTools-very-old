package woowz_brigadir.lib.survivaltools.resources;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.model.generators.BlockModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import woowz_brigadir.lib.survivaltools.Base;
import woowz_brigadir.lib.survivaltools.Resources;
import woowz_brigadir.lib.survivaltools.customcomponents.BlockInfo;

public class MBlockModelProvider extends BlockModelProvider {
    public MBlockModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Base.ModID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        Resources.BLOCKS.forEach(info -> {
            this.singleTexture(info.getID(), ResourceLocation.withDefaultNamespace("block/cube_all"),"all",ResourceLocation.fromNamespaceAndPath(Base.ModID,info.Texture.Base));
            if(info.Info!=null) {
                BlockInfo i = info.Info;
                if (i.ExtraBlocks.CreateSlab){
                    this.slab(info.getID()+"_slab",ResourceLocation.fromNamespaceAndPath(Base.ModID,info.Texture.Base),ResourceLocation.fromNamespaceAndPath(Base.ModID,info.Texture.Base),ResourceLocation.fromNamespaceAndPath(Base.ModID,info.Texture.Base));
                    this.slabTop(info.getID()+"_slab_top",ResourceLocation.fromNamespaceAndPath(Base.ModID,info.Texture.Base),ResourceLocation.fromNamespaceAndPath(Base.ModID,info.Texture.Base),ResourceLocation.fromNamespaceAndPath(Base.ModID,info.Texture.Base));
                }
            }
        });
    }
}
