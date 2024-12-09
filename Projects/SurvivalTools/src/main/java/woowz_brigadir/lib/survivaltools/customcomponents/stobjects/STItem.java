package woowz_brigadir.lib.survivaltools.customcomponents.stobjects;

import woowz_brigadir.lib.survivaltools.customcomponents.ID_R_E;
import woowz_brigadir.lib.survivaltools.customcomponents.TextureInfo;

public class STItem extends STObject {

    private static final String BaseTexturePosition = "item/debug/new";

    public STItem(ID_R_E name, TextureInfo texture){
        super(name,texture);
    }
    public STItem(ID_R_E name){
        super(name,new TextureInfo(BaseTexturePosition));
    }
}
