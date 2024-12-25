package woowz.lib.survivaltools.data;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.util.NonNullConsumer;
import woowz.lib.survivaltools.customcomponents.datastorage.DataStorage;
import woowz.lib.survivaltools.customcomponents.datastorage.PlayerDataStorage;
import woowz.lib.survivaltools.data.providers.PlayerDataProvider;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PlayerData {
    public PlayerDataStorage info = new PlayerDataStorage();
    public static PlayerDataStorage clientinfo = new PlayerDataStorage();
    public static Map<String,PlayerDataStorage> clientinfos = new HashMap<>();

    /*======================================================================*/

    /* Вызывать каждый раз когда нужно получить или редактировать информацию */
    public static void Run(Player player, NonNullConsumer<PlayerData> func){
        player.getCapability(PlayerDataProvider.PLAYER_DATA).ifPresent(func);
    }

    public void copyFrom(PlayerData old){
        DataStorage.copyFrom(info,old.info);
    }

    public void saveNBTData(CompoundTag tag){
        PlayerDataStorage.saveNBTData(info,tag);
    }

    public void loadNBTData(CompoundTag tag){
        PlayerDataStorage.loadNBTData(info,tag);
    }
}
