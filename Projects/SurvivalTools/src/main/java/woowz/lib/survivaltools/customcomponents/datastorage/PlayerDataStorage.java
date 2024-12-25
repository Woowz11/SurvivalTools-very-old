package woowz.lib.survivaltools.customcomponents.datastorage;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import woowz.lib.survivaltools.customcomponents.BodyPart;
import woowz.lib.survivaltools.data.DataInfo;
import woowz.lib.survivaltools.enums.*;

public class PlayerDataStorage extends DataStorage {
    public PlayerDataStorage(){}

    public PoseType Pose = PoseType.Stand;   /* Поза */

    public float Food   = DataInfo.Normal;   /* Голодание */
    public float Water  = DataInfo.Normal;   /* Жажда */
    public float VitaminA = DataInfo.Normal; /* Витамин A */
    public float VitaminB = DataInfo.Normal; /* Витамин B */
    public float VitaminC = DataInfo.Normal; /* Витамин C */
    public float VitaminD = DataInfo.Normal; /* Витамин D */
    public float VitaminE = DataInfo.Normal; /* Витамин E */
    public float Poo = DataInfo.Min;         /* Желание сходить по большому */
    public float Pee = DataInfo.Min;         /* Желание сходить по маленькому */
    public float Vomit = DataInfo.Min;       /* Тошнота */
    public float Toxic = DataInfo.Min;       /* Отравление */
    public float Energy = DataInfo.Max;      /* Энергия */
    public float DayEnergy = DataInfo.Max;   /* Дневная энергия */
    public float Muscles = DataInfo.Normal;  /* Мускулистость */
    public float Fat = DataInfo.Min;         /* Жир */
    public float Stress = DataInfo.Min;      /* Стресс */
    public float Mental = DataInfo.Max;      /* Психологическое состояние */
    public PsychoTypes PsychoType = PsychoTypes.NotSelected; /* Тип психа, если психологическое состояние будет очень низко */
    public SpawnDiseaseType SpawnDisease = SpawnDiseaseType.NotSelected; /* Болезнь при спавне */
    public DiabetesType Diabetes = DiabetesType.None; /* Стадия диабета */
    public float SugarOnBlood = DataInfo.Normal;      /* Кол-во сахара в крови */
    public float IronOnBlood = DataInfo.Normal;       /* Кол-во железа в крови */
    public boolean BrokenSpine  = false;              /* Сломан позвоночник */
    public boolean BrokenNeck   = false;              /* Сломана шея */
    public HeartbeatType Heartbeat = HeartbeatType.Normal; /* Сердцебиение */
    public float IntestinalPollution = DataInfo.Min;  /* Загрязнённость кишков (чем больше, тем больше шанс получения аппендицита и других болезней) */
    public AppendicitisType Appendicitis = AppendicitisType.Normal; /* Аппендицит */
    public AllergyType Allergy = AllergyType.None;    /* Аллергия */
    public FearType Fear       = FearType.None;       /* Страх */
    public float Laziness = DataInfo.Min;             /* Ленивость */
    public float Weight = DataInfo.Min;               /* Вес инвенторя */
    public float Height = 1;                          /* Высота игрока */

    public float Nicotine         = DataInfo.Min;                 /* Кол-во никотина */
    public SmokerTypes SmokerType = SmokerTypes.None;             /* Тип курильщика */
    public float Intoxication     = DataInfo.Min;                 /* Опьянение */
    public AlcoholismTypes AlcoholismType = AlcoholismTypes.None; /* Тип алкоголизма */
    public float Drug = DataInfo.Min;                             /* Кол-во наркотических средств */
    public float DrugDeath = DataInfo.Min;                        /* Кол-во убивающих наркотических средств */
    public DrugAddictType DrugAddict = DrugAddictType.None;       /* Тип наркомана */
    public float MedicinesInBlood    = DataInfo.Min;              /* Кол-во лекарств в крови (если есть много таблеток плохо будет) */

    public BodyPart Head     = new BodyPart(BodyPartType.Head    ); /* Голова */
    public BodyPart Torso    = new BodyPart(BodyPartType.Torso   ); /* Туловище */
    public BodyPart ArmRight = new BodyPart(BodyPartType.ArmRight); /* Рука правая */
    public BodyPart ArmLeft  = new BodyPart(BodyPartType.ArmLeft ); /* Рука левая */
    public BodyPart LegRight = new BodyPart(BodyPartType.LegRight); /* Нога правая */
    public BodyPart LegLeft  = new BodyPart(BodyPartType.LegLeft ); /* Нога левая */

    /*======================================================================*/

    /* Записать */
    public static void Encode(FriendlyByteBuf buffer,  PlayerDataStorage target){
        buffer.writeFloat(target.Food);
        buffer.writeFloat(target.Water);
        buffer.writeEnum(target.Allergy);
        buffer.writeFloat(target.Height);
        /*buffer.writeFloat(target.VitaminA);
        buffer.writeFloat(target.VitaminB);
        buffer.writeFloat(target.VitaminC);
        buffer.writeFloat(target.VitaminD);
        buffer.writeFloat(target.VitaminE);*/
        /* ... */
    }

    /* Прочесть */
    public static PlayerDataStorage Decode(FriendlyByteBuf buffer){
        PlayerDataStorage result = new PlayerDataStorage();
        result.Food    = buffer.readFloat();
        result.Water   = buffer.readFloat();
        result.Allergy = buffer.readEnum(AllergyType.class);
        result.Height = buffer.readFloat();
        return result;
    }

    /* Записать (NBT) */
    public static void saveNBTData(PlayerDataStorage target, CompoundTag tag){
        tag.putFloat("height", target.Height);
    }

    /* Прочесть (NBT) */
    public static void loadNBTData(PlayerDataStorage target, CompoundTag tag){
        target.Height = tag.getFloat("height");
    }
}
