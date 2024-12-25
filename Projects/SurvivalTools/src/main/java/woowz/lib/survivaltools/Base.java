package woowz.lib.survivaltools;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import woowz.lib.survivaltools.data.sync.ModSync;

import java.lang.reflect.InvocationTargetException;

@Mod(Base.ModID)
public class Base {

    public static final String ModID = "st";

    public Base() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();

        Resources.REGISTERALL_DEFERRED(bus);

        bus.addListener(this::commonSetup);
    }

    private void commonSetup(FMLCommonSetupEvent event){
        ModSync.register();
    }
}
