package woowz.lib.survivaltools.register;

import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.fml.common.Mod;
import woowz.lib.survivaltools.Base;
import woowz.lib.survivaltools.ST;
import woowz.lib.survivaltools.data.GlobalData;
import woowz.lib.survivaltools.data.PlayerDataPermanent;
import woowz.lib.survivaltools.data.sync.ModPacket2;
import woowz.lib.survivaltools.data.sync.ModSync;
import woowz.lib.survivaltools.player.PlayerLife;

@Mod.EventBusSubscriber(modid = Base.ModID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class MEVENTS {
    /* Вызов каждый кадр у игрока */
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event){
        if(event.side == LogicalSide.SERVER){
            /* Обновление переменных у игроков */
            GlobalData.Run(event.player,globaldata -> {
                if(!globaldata.BuildMode&&ST.InSurvival(event.player)){
                    PlayerLife.LifeSurvival(event.player);
                }
                PlayerLife.Life(event.player,globaldata.BuildMode);
            });

            /*PlayerDataPermanent.Run(event.player,data -> {
                ModSync.sendToPlayer(new ModPacket(data.DebugOverlayID),(ServerPlayer)event.player);
            });*/
            //ModSync.sendToPlayer(new ModPacket(),(ServerPlayer)event.player);
            if(event.player instanceof ServerPlayer) {
                PlayerDataPermanent.Run(event.player,data -> {
                    ModSync.sendToPlayer((ServerPlayer) event.player, new ModPacket2(data.DebugOverlayID));
                });
            }
        }
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event){
        //ModSync.sendToPlayer(new ModPacket2(228));
    }
}
