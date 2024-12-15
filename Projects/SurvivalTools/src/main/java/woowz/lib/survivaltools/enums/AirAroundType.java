package woowz.lib.survivaltools.enums;

import woowz.lib.survivaltools.ST;

import java.util.HashMap;
import java.util.Map;

public enum AirAroundType {
    None,     /* Ваакум */
    Air,      /* Воздух */
    NoBreath, /* Газ не дешаемый */
    Liquid,   /* В жидкости */
    Solid;    /* Завален */

    private static Map<Integer,AirAroundType> Enums = new HashMap<Integer,AirAroundType>() {{
        put(-1,Air);
        put(0,None);
        put(1,NoBreath);
        put(2,Liquid);
        put(3,Solid);
    }};

    public static int ToInt(AirAroundType e){
        return ST.RevertMap(Enums).getOrDefault(e,-1);
    }

    public static AirAroundType FromInt(int i){
        return Enums.getOrDefault(i,Air);
    }
}
