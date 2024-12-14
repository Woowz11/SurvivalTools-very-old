package woowz.lib.survivaltools.register;

import net.minecraft.network.chat.Component;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.fml.common.Mod;
import woowz.lib.survivaltools.Base;
import woowz.lib.survivaltools.data.GlobalData;
import woowz.lib.survivaltools.data.PlayerData;
import woowz.lib.survivaltools.data.PlayerDataPermanent;

@Mod.EventBusSubscriber(modid = Base.ModID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class MEVENTS {
    /* Вызов каждый кадр у игрока */
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event){
        /*if(event.side == LogicalSide.SERVER){
            PlayerData.Run(event.player,data -> {
                data.MathTest(1);
                event.player.sendSystemMessage(Component.literal("TEST -> "+data.GetTest()));
            });
            PlayerDataPermanent.Run(event.player, data -> {
                data.MathTest(1);
                event.player.sendSystemMessage(Component.literal("TEST (PERMANENT) -> "+data.GetTest()));
            });
        }*/
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event){
        /*if(event.side == LogicalSide.SERVER){
            GlobalData.Run(event.getServer(), data -> {
                data.MathTest(1);
                event.getServer().sendSystemMessage(Component.literal("TEST (GLOBAL) -> "+data.GetTest()));
            });
        }*/
    }
}
