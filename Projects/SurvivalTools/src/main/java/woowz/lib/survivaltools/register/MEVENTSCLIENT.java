package woowz.lib.survivaltools.register;

import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import woowz.lib.survivaltools.Base;
import woowz.lib.survivaltools.data.sync.ModPacket;
import woowz.lib.survivaltools.data.sync.ModSync;

@Mod.EventBusSubscriber(modid = Base.ModID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class MEVENTSCLIENT {
    @SubscribeEvent
    public static void clientTick(TickEvent.ClientTickEvent event){
        if(Minecraft.getInstance().player!=null){
            ModSync.sendToServer(new ModPacket(666));
        }
    }
}
