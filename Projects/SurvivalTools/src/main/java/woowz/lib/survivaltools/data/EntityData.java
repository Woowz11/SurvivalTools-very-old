package woowz.lib.survivaltools.data;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.common.util.NonNullConsumer;
import woowz.lib.survivaltools.data.providers.EntityDataProvider;
import woowz.lib.survivaltools.enums.EntityRadiationType;

public class EntityData {
    /* Радиактивность сущности */
    public float Radiation = DataInfo.Min;
    /* Тип принятия радиации */
    public EntityRadiationType EntityRadiation = EntityRadiationType.Accept;

    /*======================================================================*/

    /* Вызывать каждый раз когда нужно получить или редактировать информацию */
    public static void Run(Entity ent, NonNullConsumer<EntityData> func){
        ent.getCapability(EntityDataProvider.ENTITY_DATA).ifPresent(func);
    }

    public void copyFrom(EntityData MPD){

    }

    public void saveNBTData(CompoundTag tag){

    }

    public void loadNBTData(CompoundTag tag){

    }
}
