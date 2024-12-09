package woowz_brigadir.lib.survivaltools.customcomponents.stobjects;

import woowz_brigadir.lib.survivaltools.customcomponents.BlockInfo;
import woowz_brigadir.lib.survivaltools.customcomponents.ID_R_E;
import woowz_brigadir.lib.survivaltools.customcomponents.TextureInfo;

public class STBlock extends STObject {
    public final boolean ThatDebug;
    public final BlockInfo Info;

    private static final String BaseTexturePosition = "block/debug/new";

    public STBlock(ID_R_E name, TextureInfo texture, BlockInfo info){
        super(name,texture); ThatDebug = true; Info = info;
    }
    public STBlock(ID_R_E name, BlockInfo info){
        super(name,new TextureInfo(BaseTexturePosition)); ThatDebug = true; Info = info;
    }
    public STBlock(ID_R_E name, TextureInfo texture){
        super(name,texture); ThatDebug = true; Info = null;
    }
    public STBlock(ID_R_E name){
        super(name,new TextureInfo(BaseTexturePosition)); ThatDebug = true; Info = null;
    }
}
