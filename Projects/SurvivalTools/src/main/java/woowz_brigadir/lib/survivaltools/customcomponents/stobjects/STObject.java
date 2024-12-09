package woowz_brigadir.lib.survivaltools.customcomponents.stobjects;

import woowz_brigadir.lib.survivaltools.customcomponents.ID_R_E;
import woowz_brigadir.lib.survivaltools.customcomponents.TextureInfo;

public class STObject {
    public final ID_R_E Name;
    public final TextureInfo Texture;

    public STObject(ID_R_E name, TextureInfo texture){
        this.Name = name;
        this.Texture = texture;
    }
    public STObject(ID_R_E name){
        this.Name = name;
        this.Texture = new TextureInfo("test");
    }

    public String getID(){
        return this.Name.ID;
    }
}
