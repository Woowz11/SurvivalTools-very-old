package woowz_brigadir.lib.survivaltools.register;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;
import woowz_brigadir.lib.survivaltools.Base;
import woowz_brigadir.lib.survivaltools.Resources;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class MDATAPACK extends DatapackBuiltinEntriesProvider {
    public static void REGISTERBIOME(BootstrapContext<Biome> context, String ID){
        context.register(ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(Base.ModID,ID)),new Biome.BiomeBuilder().build());
    }
    public static void REGISTERDIMENSION(BootstrapContext<LevelStem> context, String ID){
        context.register(ResourceKey.create(Registries.LEVEL_STEM,ResourceLocation.fromNamespaceAndPath(Base.ModID,ID)), new LevelStem(context.lookup(Registries.DIMENSION_TYPE).getOrThrow(ResourceKey.create(Registries.DIMENSION_TYPE,ResourceLocation.fromNamespaceAndPath(Base.ModID,ID+"_type"))),null));
    }

    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.BIOME, (context) -> {
                Resources.BIOMES.forEach(id -> {
                    REGISTERBIOME(context,id);
                });
            })
            .add(Registries.LEVEL_STEM, (context) -> {
                Resources.DIMENSIONS.forEach(id -> {
                    REGISTERDIMENSION(context,id);
                });
            });

    public MDATAPACK(PackOutput output, CompletableFuture<HolderLookup.Provider> reg){
        super(output,reg,BUILDER, Set.of(Base.ModID));
    }
}
