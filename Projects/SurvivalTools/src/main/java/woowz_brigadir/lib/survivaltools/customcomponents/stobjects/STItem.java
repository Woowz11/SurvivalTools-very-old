package woowz_brigadir.lib.survivaltools.customcomponents.stobjects;

import woowz_brigadir.lib.survivaltools.customcomponents.ID_R_E;

public class STItem extends STObject {
    public STItem(ID_R_E name, String texturebase){
        super(name,texturebase);
    }
    public STItem(ID_R_E name){
        super(name,"item/test");
    }
}
