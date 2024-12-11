package woowz_brigadir.lib.survivaltools.customcomponents;

public class ID_R_E {
    public final String ID;
    public final String Rus;
    public final String Eng;
    public ID_R_E(String ID_, String Rus_, String Eng_){
        this.ID = ID_; this.Rus = Rus_; this.Eng = Eng_;
    }
    public ID_R_E(String ID_, String Rus_){
        this.ID = ID_; this.Rus = Rus_; this.Eng = "";
    }
    public ID_R_E(String ID_){
        this.ID = ID_; this.Rus = ""; this.Eng = "";
    }

    public String toString(){
        return ID+" | "+Rus+" | "+Eng;
    }

    public ID_R_E cloneWithoutLang(String ID_){
        return new ID_R_E(ID_);
    }
    public ID_R_E cloneWithoutLang(){
        return new ID_R_E(ID);
    }

    public ID_R_E Add(boolean AtEnd, String rus, String eng){
        return new ID_R_E(ID,AtEnd?Rus+rus:rus+Rus,AtEnd?Eng+eng:eng+Eng);
    }
}
