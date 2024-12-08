package woowz_brigadir.lib.survivaltools.customcomponents.stobjects;

import woowz_brigadir.lib.survivaltools.customcomponents.ID_R_E;

public class STBlock extends STObject {
    public STBlock(ID_R_E name, String texturebase){
        super(name,texturebase);
    }
    public STBlock(ID_R_E name){
        super(name,"block/test");
    }
}
