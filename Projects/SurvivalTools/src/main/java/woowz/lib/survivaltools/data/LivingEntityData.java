package woowz.lib.survivaltools.data;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.common.util.NonNullConsumer;
import woowz.lib.survivaltools.customcomponents.datastorage.LivingEntityDataStorage;
import woowz.lib.survivaltools.data.providers.LivingEntityDataProvider;

public class LivingEntityData {
    public LivingEntityDataStorage info = new LivingEntityDataStorage();

    /*======================================================================*/

    /* Вызывать каждый раз когда нужно получить или редактировать информацию */
    public static void Run(LivingEntity ent, NonNullConsumer<LivingEntityData> func){
        ent.getCapability(LivingEntityDataProvider.LENTITY_DATA).ifPresent(func);
    }

    public void copyFrom(LivingEntityData old){
        info.copyFrom(info,old.info);
    }

    public void saveNBTData(CompoundTag tag){
        info.saveNBTData(info,tag);
    }

    public void loadNBTData(CompoundTag tag){
        info.loadNBTData(info,tag);
    }
}
