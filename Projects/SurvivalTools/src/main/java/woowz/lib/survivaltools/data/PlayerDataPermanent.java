package woowz.lib.survivaltools.data;

import com.mojang.logging.LogUtils;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.util.NonNullConsumer;
import woowz.lib.survivaltools.customcomponents.datastorage.DataStorage;
import woowz.lib.survivaltools.customcomponents.datastorage.PlayerDataPermanentStorage;
import woowz.lib.survivaltools.customcomponents.datastorage.PlayerDataStorage;
import woowz.lib.survivaltools.data.providers.PlayerDataPermanentProvider;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PlayerDataPermanent {
    public PlayerDataPermanentStorage info = new PlayerDataPermanentStorage();
    public static PlayerDataPermanentStorage clientinfo  = new PlayerDataPermanentStorage();
    public static Map<String, PlayerDataPermanentStorage> clientinfos = new HashMap<>();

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

    public void copyFrom(PlayerDataPermanent old){
        DataStorage.copyFrom(info,old.info);
    }

    public void saveNBTData(CompoundTag tag){
        PlayerDataPermanentStorage.saveNBTData(info,tag);
    }

    public void loadNBTData(CompoundTag tag){
        PlayerDataPermanentStorage.loadNBTData(info,tag);
    }
}
