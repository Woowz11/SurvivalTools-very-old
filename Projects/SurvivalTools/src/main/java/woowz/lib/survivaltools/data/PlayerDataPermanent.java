package woowz.lib.survivaltools.data;

import com.mojang.logging.LogUtils;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.util.NonNullConsumer;
import woowz.lib.survivaltools.data.providers.PlayerDataPermanentProvider;

public class PlayerDataPermanent {
    public int DebugOverlayID = -1; /* Отладочный оверлей */

    /*======================================================================*/

    /* Вызывать каждый раз когда нужно получить или редактировать информацию */
    public static void Run(Player player, NonNullConsumer<PlayerDataPermanent> func){
        if(player!=null) {
            player.getCapability(PlayerDataPermanentProvider.PLAYER_DATA_PERMANENT).ifPresent(func);
        }else{
            LogUtils.getLogger().error("Can't work with PLAYERPERMANENTDATA because player is null!");
        }
    }
    public static void Run(CommandSourceStack css, NonNullConsumer<PlayerDataPermanent> func){
        Run(css.getPlayer(),func);
    }

    public void copyFrom(PlayerDataPermanent MPD){
        DebugOverlayID = MPD.DebugOverlayID;
    }

    public void saveNBTData(CompoundTag tag){
        tag.putInt("debugoverlayid",DebugOverlayID);
    }

    public void loadNBTData(CompoundTag tag){
        DebugOverlayID = tag.getInt("debugoverlayid");
    }
}
