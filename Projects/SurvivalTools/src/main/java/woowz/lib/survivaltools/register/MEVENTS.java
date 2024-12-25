package woowz.lib.survivaltools.register;

import com.mojang.logging.LogUtils;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.PlayerList;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.fml.common.Mod;
import woowz.lib.survivaltools.Base;
import woowz.lib.survivaltools.ST;
import woowz.lib.survivaltools.customcomponents.datastorage.PlayerDataPermanentStorage;
import woowz.lib.survivaltools.customcomponents.datastorage.PlayerDataStorage;
import woowz.lib.survivaltools.data.GlobalData;
import woowz.lib.survivaltools.data.PlayerData;
import woowz.lib.survivaltools.data.PlayerDataPermanent;
import woowz.lib.survivaltools.data.sync.actions.MStCPlayerDataStorage;
import woowz.lib.survivaltools.data.sync.ModSync;
import woowz.lib.survivaltools.player.PlayerLife;

import java.util.HashMap;
import java.util.Map;

@Mod.EventBusSubscriber(modid = Base.ModID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class MEVENTS {
    /* Вызов каждый кадр у игрока */
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event){
        if(ST.IsServer(event.side)){
            /* Обновление переменных у игроков */
            boolean inhosting = ST.InHostMode(event);
            if(inhosting && ST.InSurvival(event.player)){
                PlayerLife.LifeSurvival(event.player);
            }
            PlayerLife.Life(event.player,!inhosting);

            if(event.player instanceof ServerPlayer) {
                GlobalData.Run(((ServerPlayer) event.player).server, gdata -> {
                    PlayerDataPermanent.Run(event.player, pdata -> {
                        PlayerData.Run(event.player, data -> {
                            Map<String, PlayerDataStorage> pds = new HashMap<>();
                            Map<String, PlayerDataPermanentStorage> pdps = new HashMap<>();
                            String plrname = event.player.getDisplayName().getString();
                            pds.put(plrname,data.info);
                            pdps.put(plrname,pdata.info);
                            PlayerList plrs = ((ServerPlayer) event.player).server.getPlayerList();
                            for(ServerPlayer plr : plrs.getPlayers()){
                                String plrname_ = plr.getDisplayName().getString();
                                if(plrname_!=plrname){
                                    PlayerDataPermanent.Run(plr, pdata_ -> {
                                        PlayerData.Run(plr, data_ -> {
                                            pds.put(plrname_,data_.info);
                                            pdps.put(plrname_,pdata_.info);
                                        });
                                    });
                                }
                            }
                            ModSync.ServerToClient((ServerPlayer) event.player, new MStCPlayerDataStorage(pds,pdps,gdata.info));
                        });
                    });
                });
            }
        }
    }

    /* Спавн игрока */
    @SubscribeEvent
    public static void onPlayerSpawn(PlayerEvent.PlayerRespawnEvent event){
        if(ST.IsServer(event.getEntity())){
            boolean inbuildmode = ST.InBuildMode(event.getEntity());
            PlayerLife.RespawnPlayer(event.getEntity(),inbuildmode);
        }
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {

    }
}
