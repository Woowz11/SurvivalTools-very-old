package woowz.lib.survivaltools.data;

import net.minecraft.nbt.CompoundTag;

public class MPlayerData {
    private int Test;

    public int GetTest(){
        return Test;
    }

    public void MathTest(int v){
        Test += v;
    }

    public void copyFrom(MPlayerData MPD){
        Test = MPD.Test;
    }

    public void saveNBTData(CompoundTag tag){
        tag.putInt("test",Test);
    }

    public void loadNBTData(CompoundTag tag){
        Test = tag.getInt("test");
    }
}
