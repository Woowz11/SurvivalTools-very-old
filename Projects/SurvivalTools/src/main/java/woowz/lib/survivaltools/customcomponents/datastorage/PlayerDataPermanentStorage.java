package woowz.lib.survivaltools.customcomponents.datastorage;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;

public class PlayerDataPermanentStorage extends DataStorage {
    public PlayerDataPermanentStorage(){}

    public int DebugOverlayID = -1; /* Отладочный оверлей */

    /*======================================================================*/

    /* Записать */
    public static void Encode(FriendlyByteBuf buffer, PlayerDataPermanentStorage target){
        buffer.writeInt(target.DebugOverlayID);
    }

    /* Прочесть */
    public static PlayerDataPermanentStorage Decode(FriendlyByteBuf buffer){
        PlayerDataPermanentStorage result = new PlayerDataPermanentStorage();
        result.DebugOverlayID = buffer.readInt();
        return result;
    }

    /* Записать (NBT) */
    public static void saveNBTData(PlayerDataPermanentStorage target, CompoundTag tag){
        tag.putInt("debugoverlayid",target.DebugOverlayID);
    }

    /* Прочесть (NBT) */
    public static void loadNBTData(PlayerDataPermanentStorage target, CompoundTag tag){
        target.DebugOverlayID = tag.getInt("debugoverlayid");
    }
}
