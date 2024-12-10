package woowz_brigadir.lib.survivaltools.resources;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import woowz_brigadir.lib.survivaltools.Base;
import woowz_brigadir.lib.survivaltools.Resources;
import woowz_brigadir.lib.survivaltools.customcomponents.BlockInfo;

public class MItemModelProvider extends ItemModelProvider {

    public MItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Base.ModID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        Resources.ITEMS.forEach(info -> {
            this.singleTexture(info.getID(), ResourceLocation.withDefaultNamespace("item/generated"),"layer0",ResourceLocation.fromNamespaceAndPath(Base.ModID,info.Texture.Base));
        });

        Resources.BLOCKS.forEach(info -> {
            this.withExistingParent(info.getID(),ResourceLocation.fromNamespaceAndPath(Base.ModID,"block/"+info.getID()));
            if(info.BInfo!=null) {
                BlockInfo i = info.BInfo;
                if (i.ExtraBlocks.CreateSlab){
                    this.withExistingParent(info.getID()+"_slab",ResourceLocation.fromNamespaceAndPath(Base.ModID,"block/"+info.getID()+"_slab"));
                }
                if (i.ExtraBlocks.CreateStairs){
                    this.withExistingParent(info.getID()+"_stairs",ResourceLocation.fromNamespaceAndPath(Base.ModID,"block/"+info.getID()+"_stairs"));
                }
            }
        });
    }
}
