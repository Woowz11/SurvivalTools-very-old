package woowz_brigadir.lib.survivaltools.customcomponents.stobjects;

import woowz_brigadir.lib.survivaltools.RE;
import woowz_brigadir.lib.survivaltools.customcomponents.BlockInfo;
import woowz_brigadir.lib.survivaltools.customcomponents.ID_R_E;
import woowz_brigadir.lib.survivaltools.customcomponents.TextureInfo;

public class STBlock extends STObject {
    public final BlockInfo Info;

    private static final String BaseTexturePosition = "block/debug/new";

    public STBlock(ID_R_E name, TextureInfo texture, BlockInfo info){
        super(name,texture); Info = info;
    }
    public STBlock(ID_R_E name, BlockInfo info){
        super(name,new TextureInfo(BaseTexturePosition)); Info = info;
    }
    public STBlock(ID_R_E name, TextureInfo texture){
        super(name,texture); Info = new BlockInfo(null);
    }
    public STBlock(ID_R_E name){
        super(name,new TextureInfo(BaseTexturePosition)); Info = new BlockInfo(null);
    }
}
