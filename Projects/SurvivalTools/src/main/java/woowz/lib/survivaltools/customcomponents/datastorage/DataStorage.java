package woowz.lib.survivaltools.customcomponents.datastorage;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;

import java.lang.reflect.Field;

public class DataStorage {
    public DataStorage() {}

    /* Записать */
    public static void Encode(FriendlyByteBuf buffer, DataStorage target){

    }

    /* Прочесть */
    public static DataStorage Decode(FriendlyByteBuf buffer){
        DataStorage result = new DataStorage();
        return result;
    }

    /* Клонированние данных из X в Y */
    public static <DS extends DataStorage> void copyFrom(DS target,DS old){
        Field[] fields = old.getClass().getDeclaredFields();
        for(Field f : fields){
            f.setAccessible(true);
            try{
                Field tf = target.getClass().getDeclaredField(f.getName());
                tf.setAccessible(true);
                tf.set(target,f.get(old));
            } catch (NoSuchFieldException | IllegalAccessException e){
                e.printStackTrace();
            }
        }
    }

    /* Записать (NBT) */
    public static void saveNBTData(DataStorage target, CompoundTag tag){

    }

    /* Прочесть (NBT) */
    public static void loadNBTData(DataStorage target,CompoundTag tag){

    }
}
