package woowz.lib.survivaltools.data;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.common.util.NonNullConsumer;
import woowz.lib.survivaltools.data.providers.EntityDataProvider;

public class EntityData {
    private int Test;

    public int GetTest(){
        return Test;
    }

    public void MathTest(int v){
        Test += v;
    }

    /*======================================================================*/

    /* Вызывать каждый раз когда нужно получить или редактировать информацию */
    public static void Run(Entity ent, NonNullConsumer<EntityData> func){
        ent.getCapability(EntityDataProvider.ENTITY_DATA).ifPresent(func);
    }

    public void copyFrom(EntityData MPD){
        Test = MPD.Test;
    }

    public void saveNBTData(CompoundTag tag){
        tag.putInt("test",Test);
    }

    public void loadNBTData(CompoundTag tag){
        Test = tag.getInt("test");
    }
}
