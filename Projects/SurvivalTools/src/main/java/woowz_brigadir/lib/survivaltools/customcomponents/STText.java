package woowz_brigadir.lib.survivaltools.customcomponents;

import net.minecraft.network.chat.Component;

public class STText {
    public static Component From(String id){
        return Component.translatable(id);
    }

    public static Component From(String id,String this1, String tothat1){
        String result = Component.translatable(id).getString();
        result = result.replace(this1,tothat1);
        return Component.literal(result);
    }
}
