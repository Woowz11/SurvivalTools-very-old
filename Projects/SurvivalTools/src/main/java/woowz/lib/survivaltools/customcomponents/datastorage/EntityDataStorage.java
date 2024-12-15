package woowz.lib.survivaltools.customcomponents.datastorage;

import woowz.lib.survivaltools.data.DataInfo;
import woowz.lib.survivaltools.enums.EntityRadiationType;

public class EntityDataStorage extends DataStorage {
    public EntityDataStorage() {}

    /* Радиактивность сущности */
    public float Radiation = DataInfo.Min;
    /* Тип принятия радиации */
    public EntityRadiationType EntityRadiation = EntityRadiationType.Accept;
}
