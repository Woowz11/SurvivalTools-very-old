package woowz_brigadir.lib.survivaltools;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import woowz_brigadir.lib.survivaltools.register.MBLOCKS;
import woowz_brigadir.lib.survivaltools.register.MITEMS;

@Mod(Base.ModID)
public class Base {

    public static final String ModID = "st";

    public Base() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();

        /* Регистрация предметов */
        MITEMS.REGISTER(bus);
        /* Регистрация блоков */
        MBLOCKS.REGISTER(bus);
    }
}
