package woowz_brigadir.lib.survivaltools.customcomponents.stobjects;

import woowz_brigadir.lib.survivaltools.customcomponents.ID_R_E;

public class STObject {
    public final ID_R_E Name;
    public final String TextureBase;

    public STObject(ID_R_E name, String texturebase){
        this.Name = name;
        this.TextureBase = texturebase;
    }
    public STObject(ID_R_E name){
        this.Name = name;
        this.TextureBase = "test";
    }

    public String getID(){
        return this.Name.ID;
    }
}
