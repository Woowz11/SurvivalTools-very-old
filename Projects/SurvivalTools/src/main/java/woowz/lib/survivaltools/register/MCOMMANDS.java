package woowz.lib.survivaltools.register;

import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import woowz.lib.survivaltools.Base;
import woowz.lib.survivaltools.Resources;

@Mod.EventBusSubscriber(modid = Base.ModID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class MCOMMANDS {
    @SubscribeEvent
    public static void registerCommands(RegisterCommandsEvent event){
        Resources.COMMANDS.forEach(register -> {
            register.accept(event.getDispatcher());
        });
    }
}
