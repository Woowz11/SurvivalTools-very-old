package woowz.lib.survivaltools.data;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.common.util.NonNullConsumer;
import woowz.lib.survivaltools.customcomponents.datastorage.EntityDataStorage;
import woowz.lib.survivaltools.data.providers.EntityDataProvider;

public class EntityData {
    public EntityDataStorage info = new EntityDataStorage();

    /*======================================================================*/

    /* Вызывать каждый раз когда нужно получить или редактировать информацию */
    public static void Run(Entity ent, NonNullConsumer<EntityData> func){
        ent.getCapability(EntityDataProvider.ENTITY_DATA).ifPresent(func);
    }

    public void copyFrom(EntityData old){
        info.copyFrom(info,old.info);
    }

    public void saveNBTData(CompoundTag tag){
        info.saveNBTData(info,tag);
    }

    public void loadNBTData(CompoundTag tag){
        info.loadNBTData(info,tag);
    }
}
