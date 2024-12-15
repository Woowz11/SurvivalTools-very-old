package woowz.lib.survivaltools.customcomponents;

import woowz.lib.survivaltools.data.DataInfo;
import woowz.lib.survivaltools.enums.*;

public class BodyPart {
    public final BodyPartType PartType;
    public BodyPart(BodyPartType type){
        PartType = type;
    }

    /* Состояние кости */
    /* Голова     - Череп
     * Туловище   - Рёбра
     * Рука, нога - Кость
     * */
    public BoneStateType BoneState = BoneStateType.Normal;
    /* Боль */
    public float Pain = DataInfo.Min;
    /* Кол-во крови */
    public float BloodAmount = DataInfo.Max;
    /* Внутреннее кровотечение */
    public float InternalBleeding = DataInfo.Min;
    /* Кол-во кислорода */
    public float Oxygen = DataInfo.Max;
    /* Давление в человеке */
    public float Pressure = DataInfo.Normal;
    /* Влажность */
    public float Wet = DataInfo.Min;
    /* Загрязнённость */
    public float Dirty = DataInfo.Min;
    /* Травма */
    public TraumaType Trauma = TraumaType.None;
    /* Травма кожи */
    public SkinTraumaType SkinTrauma = SkinTraumaType.None;
    /* Кровотечение */
    public BleedingType Bleeding = BleedingType.None;

    public float TemperatureInside = DataInfo.DefaultHumanTemperatureInside;
    public float TemperatureSkin = DataInfo.DefaultHumanTemperatureSkin;
    public float TemperatureOutside = DataInfo.DefaultHumanTemperatureOutside;

    /* Укусил клещ? */
    public boolean TickBite = false;
}
