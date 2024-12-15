package woowz.lib.survivaltools.register;

import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.fml.common.Mod;
import woowz.lib.survivaltools.Base;
import woowz.lib.survivaltools.ST;
import woowz.lib.survivaltools.data.GlobalData;
import woowz.lib.survivaltools.data.PlayerData;
import woowz.lib.survivaltools.data.PlayerDataPermanent;
import woowz.lib.survivaltools.data.sync.MServerToClient;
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
                boolean buildmode = globaldata.info.BuildMode;
                if(!buildmode&&ST.InSurvival(event.player)){
                    PlayerLife.LifeSurvival(event.player);
                }
                PlayerLife.Life(event.player,buildmode);
            });

            if(event.player instanceof ServerPlayer) {
                PlayerDataPermanent.Run(event.player, pdata -> {
                    PlayerData.Run(event.player, data -> {
                        ModSync.ServerToClient((ServerPlayer) event.player, new MServerToClient(data.info,pdata.info));
                    });
                });
            }
        }
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {}
}
