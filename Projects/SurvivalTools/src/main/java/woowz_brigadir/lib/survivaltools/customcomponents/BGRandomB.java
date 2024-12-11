package woowz_brigadir.lib.survivaltools.customcomponents;

public class BGRandomB {
    public final String BlockID;
    public final double Chance; /* 0 -> 100 */
    public BGRandomB(String id, double chance){
        BlockID = id;
        Chance = (chance==-1?50:Math.clamp(chance,0,100));
    }
    public BGRandomB(String id){
        this(id,-1);
    }
}