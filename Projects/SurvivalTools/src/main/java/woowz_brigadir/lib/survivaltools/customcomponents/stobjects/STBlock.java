package woowz_brigadir.lib.survivaltools.customcomponents.stobjects;

import woowz_brigadir.lib.survivaltools.customcomponents.BlockInfo;
import woowz_brigadir.lib.survivaltools.customcomponents.ID_R_E;
import woowz_brigadir.lib.survivaltools.customcomponents.ItemInfo;
import woowz_brigadir.lib.survivaltools.customcomponents.TextureInfo;

public class STBlock extends STItem {
    public final BlockInfo BInfo;

    private static final String BaseTexturePosition = "block/debug/new";

    public STBlock(ID_R_E name, TextureInfo texture, BlockInfo info, ItemInfo iinfo){
        super(name,texture==null?new TextureInfo(BaseTexturePosition):texture,iinfo); BInfo = (info==null?new BlockInfo(null):info);
    }
    public STBlock(ID_R_E name, TextureInfo texture, BlockInfo info){
        this(name,texture,info,null);
    }
    public STBlock(ID_R_E name, BlockInfo info){
        this(name,null,info,null);
    }
    public STBlock(ID_R_E name, TextureInfo texture){
        this(name,texture,null,null);
    }
    public STBlock(ID_R_E name){
        this(name,null,null,null);
    }
}
