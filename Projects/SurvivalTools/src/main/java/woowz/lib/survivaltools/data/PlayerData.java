package woowz.lib.survivaltools.data;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.util.NonNullConsumer;
import woowz.lib.survivaltools.customcomponents.datastorage.DataStorage;
import woowz.lib.survivaltools.customcomponents.datastorage.PlayerDataPermanentStorage;
import woowz.lib.survivaltools.customcomponents.datastorage.PlayerDataStorage;
import woowz.lib.survivaltools.data.providers.PlayerDataProvider;

public class PlayerData {
    public PlayerDataStorage info = new PlayerDataStorage();
    public static PlayerDataStorage clientinfo = new PlayerDataStorage();

    /*======================================================================*/

    /* Вызывать каждый раз когда нужно получить или редактировать информацию */
    public static void Run(Player player, NonNullConsumer<PlayerData> func){
        player.getCapability(PlayerDataProvider.PLAYER_DATA).ifPresent(func);
    }

    public void copyFrom(PlayerData old){
        DataStorage.copyFrom(info,old.info);
    }

    public void saveNBTData(CompoundTag tag){
        PlayerDataPermanentStorage.saveNBTData(info,tag);
    }

    public void loadNBTData(CompoundTag tag){
        PlayerDataStorage.loadNBTData(info,tag);
    }
}
