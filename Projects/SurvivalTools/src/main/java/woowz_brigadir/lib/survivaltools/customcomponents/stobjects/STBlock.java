package woowz_brigadir.lib.survivaltools.customcomponents.stobjects;

import woowz_brigadir.lib.survivaltools.customcomponents.ID_R_E;
import woowz_brigadir.lib.survivaltools.customcomponents.TextureInfo;

public class STBlock extends STObject {
    public STBlock(ID_R_E name, TextureInfo texture){
        super(name,texture);
    }
    public STBlock(ID_R_E name){
        super(name,new TextureInfo("block/debug/new"));
    }
}
