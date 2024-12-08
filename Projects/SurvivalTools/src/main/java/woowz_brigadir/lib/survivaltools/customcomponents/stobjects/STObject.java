package woowz_brigadir.lib.survivaltools.customcomponents.stobjects;

import woowz_brigadir.lib.survivaltools.customcomponents.ID_R_E;

public class STObject {
    public final ID_R_E Name;

    public STObject(ID_R_E name){
        this.Name = name;
    }

    public String GetID(){
        return this.Name.ID;
    }
}
