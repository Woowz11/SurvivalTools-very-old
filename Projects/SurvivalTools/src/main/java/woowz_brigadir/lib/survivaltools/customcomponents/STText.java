package woowz_brigadir.lib.survivaltools.customcomponents;

import net.minecraft.network.chat.Component;

import java.util.function.Function;

public class STText {
    public static Component From(String id){
        return Component.translatable(id);
    }
    public static Component From(String id,String this1, String tothat1,String this2, String tothat2){
        String result = Component.translatable(id).getString();
        result = result.replace(this1,tothat1).replace(this2,tothat2);
        return Component.literal(result);
    }
    public static Component From(String id,String this1, String tothat1){
        return From(id,this1,tothat1,"","");
    }

    public static Component Edit(Component comp, Function<String,String> edit){
        String result = edit.apply(comp.getString());
        return Component.literal(result);
    }

    public static Component AddToStart(Component comp, String what){
        return Edit(comp,str -> {return what+str;});
    }

    public static Component AddToEnd(Component comp, String what){
        return Edit(comp,str -> {return str+what;});
    }

    public static Component MakeGreen(Component comp){
        return AddToStart(comp,"§a");
    }
}
