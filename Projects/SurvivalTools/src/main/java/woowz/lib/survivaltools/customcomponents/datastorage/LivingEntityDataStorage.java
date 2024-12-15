package woowz.lib.survivaltools.customcomponents.datastorage;

import woowz.lib.survivaltools.data.DataInfo;
import woowz.lib.survivaltools.enums.AirAroundType;

public class LivingEntityDataStorage extends DataStorage {
    public LivingEntityDataStorage(){}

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
}
