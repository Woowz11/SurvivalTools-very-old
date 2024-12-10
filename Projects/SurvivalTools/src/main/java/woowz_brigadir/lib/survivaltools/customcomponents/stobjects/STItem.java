package woowz_brigadir.lib.survivaltools.customcomponents.stobjects;

import woowz_brigadir.lib.survivaltools.customcomponents.ID_R_E;
import woowz_brigadir.lib.survivaltools.customcomponents.ItemInfo;
import woowz_brigadir.lib.survivaltools.customcomponents.TextureInfo;

public class STItem extends STObject {
    public final ItemInfo IInfo;

    private static final String BaseTexturePosition = "item/debug/new";

    public STItem(ID_R_E name, TextureInfo texture, ItemInfo info){
        super(name,texture==null?new TextureInfo(BaseTexturePosition):texture); IInfo = (info==null?new ItemInfo():info);
    }
    public STItem(ID_R_E name, TextureInfo texture){
        this(name,texture,null);
    }
    public STItem(ID_R_E name){
        this(name,null,null);
    }
}
