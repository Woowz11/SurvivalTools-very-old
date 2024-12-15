package woowz.lib.survivaltools.data;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.common.util.NonNullConsumer;
import woowz.lib.survivaltools.data.providers.LivingEntityDataProvider;
import woowz.lib.survivaltools.enums.AirAroundType;

public class LivingEntityData {
    /* Тип воздуха вокруг */
    public AirAroundType AirAround = AirAroundType.Air;

    public float Oxygen = DataInfo.Normal;  /* Кислород (общий) */
    public boolean CanBreath = true;        /* Сущность может дышать? */
    public float GlobalTemperatureInside = DataInfo.DefaultHumanTemperatureInside;
    public float GlobalTemperatureSkin = DataInfo.DefaultHumanTemperatureSkin;
    public float GlobalTemperatureOutside = DataInfo.DefaultHumanTemperatureOutside;
    public float GlobalPain = DataInfo.Min; /* Боль (общая) */
    public float GlobalWet  = DataInfo.Min; /* Сырость (общая) */
    public float BrainLife  = DataInfo.Max; /* Жизнь мозга (если будет очень низко, то у сущности умирает мозг) */
    public float LifeForce  = DataInfo.Max; /* Жизненная сила (если будет очень низко то сущность умирает) */

    /*======================================================================*/

    /* Вызывать каждый раз когда нужно получить или редактировать информацию */
    public static void Run(LivingEntity ent, NonNullConsumer<LivingEntityData> func){
        ent.getCapability(LivingEntityDataProvider.LENTITY_DATA).ifPresent(func);
    }

    public void copyFrom(LivingEntityData MPD){
        AirAround = MPD.AirAround;
    }

    public void saveNBTData(CompoundTag tag){
        tag.putInt("airaround",AirAroundType.ToInt(AirAround));
    }

    public void loadNBTData(CompoundTag tag){
        AirAround = AirAroundType.FromInt(tag.getInt("airaround"));
    }
}
