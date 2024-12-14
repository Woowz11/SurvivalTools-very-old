package woowz.lib.survivaltools.enums;

import org.codehaus.plexus.util.CachedMap;
import woowz.lib.survivaltools.ST;

import java.util.HashMap;
import java.util.Map;

/* Тип сервера / проекта */
public enum ProjectTypes{
    Empty,
    ExtraBackrooms,
    WVirus,
    GateToHell,
    LithiumUniverse;

    private static Map<Integer,ProjectTypes> Enums = new HashMap<Integer,ProjectTypes>() {{
        put(-1,Empty);
        put(0,ExtraBackrooms);
        put(1,WVirus);
        put(2,GateToHell);
        put(3,LithiumUniverse);
    }};

    public static int ToInt(ProjectTypes pt){
        return ST.RevertMap(Enums).getOrDefault(pt,-1);
    }

    public static ProjectTypes FromInt(int i){
        return Enums.getOrDefault(i,Empty);
    }
}
