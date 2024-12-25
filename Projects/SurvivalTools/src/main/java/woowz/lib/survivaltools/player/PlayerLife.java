package woowz.lib.survivaltools.player;

import net.minecraft.world.entity.player.Player;
import woowz.lib.survivaltools.data.PlayerData;

public class PlayerLife {
    /* Респавн игрока */
    public static void RespawnPlayer(Player player,boolean BuildMode){
        PlayerData.Run(player,data->{
            data.info.Height = 1-(float)Math.random()/6;
        });
    }

    /* Вызывается каждый кадр у игрока если он в выживании */
    public static void LifeSurvival(Player player){

    }

    /* Вызывается каждый кадр у игрока в любом случае */
    public static void Life(Player player,boolean BuildMode){

    }
}
