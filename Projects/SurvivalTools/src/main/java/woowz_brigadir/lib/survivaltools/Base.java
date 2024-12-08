package woowz_brigadir.lib.survivaltools;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Base.ModID)
public class Base {

    public static final String ModID = "st";

    public Base() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();

        Resources.REGISTERALL_DEFERRED(bus);
    }
}
