package woowz.lib.survivaltools.data;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.util.NonNullConsumer;
import woowz.lib.survivaltools.data.providers.PlayerDataPermanentProvider;

public class PlayerDataPermanent {
    private int Test;

    public int GetTest(){
        return Test;
    }

    public void MathTest(int v){
        Test += v;
    }

    /*======================================================================*/

    /* Вызывать каждый раз когда нужно получить или редактировать информацию */
    public static void Run(Player player, NonNullConsumer<PlayerDataPermanent> func){
        player.getCapability(PlayerDataPermanentProvider.PLAYER_DATA_PERMANENT).ifPresent(func);
    }

    public void copyFrom(PlayerDataPermanent MPD){
        Test = MPD.Test;
    }

    public void saveNBTData(CompoundTag tag){
        tag.putInt("test",Test);
    }

    public void loadNBTData(CompoundTag tag){
        Test = tag.getInt("test");
    }
}
