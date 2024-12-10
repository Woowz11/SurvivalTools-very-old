package woowz_brigadir.lib.survivaltools.customcomponents.stobjects;

import woowz_brigadir.lib.survivaltools.customcomponents.ID_R_E;
import woowz_brigadir.lib.survivaltools.customcomponents.TextureInfo;

public class STObject {
    public final ID_R_E Name;
    public final TextureInfo Texture;

    private static final String BaseTexturePosition = "new";

    public STObject(ID_R_E name, TextureInfo texture){
        this.Name = name;
        this.Texture = (texture==null?new TextureInfo(BaseTexturePosition):texture);
    }
    public STObject(ID_R_E name){
        this(name,null);
    }

    public String getID(){
        return this.Name.ID;
    }
}
