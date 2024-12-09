package woowz_brigadir.lib.survivaltools.customcomponents.stobjects;

import woowz_brigadir.lib.survivaltools.customcomponents.ID_R_E;
import woowz_brigadir.lib.survivaltools.customcomponents.TextureInfo;

public class STItem extends STObject {
    public STItem(ID_R_E name, TextureInfo texture){
        super(name,texture);
    }
    public STItem(ID_R_E name){
        super(name,new TextureInfo("item/debug/new"));
    }
}
