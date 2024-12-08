package woowz_brigadir.lib.survivaltools.resources;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import woowz_brigadir.lib.survivaltools.Base;

import java.util.concurrent.CompletableFuture;

@Mod.EventBusSubscriber(modid = Base.ModID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class MDataGenerator {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event){
        DataGenerator DG = event.getGenerator();
        PackOutput PO = DG.getPackOutput();
        ExistingFileHelper EFH = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> LP = event.getLookupProvider();

        /* Установка языка */
        DG.addProvider(event.includeClient(), new MLanguageProvider(PO,false));
        DG.addProvider(event.includeClient(), new MLanguageProvider(PO,true));

        /* Генерация моделек */
        DG.addProvider(event.includeClient(),new MBlockModelProvider(PO,EFH));
        DG.addProvider(event.includeClient(),new MItemModelProvider(PO,EFH));

        /* Генерация blockstates */
        DG.addProvider(event.includeClient(),new MBlockStateProvider(PO,EFH));
    }
}
