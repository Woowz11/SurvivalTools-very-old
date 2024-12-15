package woowz.lib.survivaltools;

import com.mojang.logging.LogUtils;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jline.utils.Log;
import woowz.lib.survivaltools.blockstateproperties.STBlockDirectionRotation;
import woowz.lib.survivaltools.customcomponents.datastorage.DataStorage;
import woowz.lib.survivaltools.customcomponents.datastorage.PlayerDataPermanentStorage;
import woowz.lib.survivaltools.customcomponents.datastorage.PlayerDataStorage;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ST {
    /* Получить поворот блока относительно игрока */
    public static STBlockDirectionRotation getHorizontalDirection_SDR(BlockPlaceContext bpc, boolean ThatTop) {
        Direction dir = bpc.getHorizontalDirection().getOpposite();
        return (dir==Direction.NORTH?(ThatTop?STBlockDirectionRotation.TOP_B:STBlockDirectionRotation.BOTTOM_B):(dir==Direction.SOUTH?(ThatTop?STBlockDirectionRotation.TOP_F:STBlockDirectionRotation.BOTTOM_F):(dir==Direction.EAST?(ThatTop?STBlockDirectionRotation.TOP_L:STBlockDirectionRotation.BOTTOM_L):(ThatTop?STBlockDirectionRotation.TOP_R:STBlockDirectionRotation.BOTTOM_R))));
    }

    /* Создать VoxelShape из двух Box */
    public static VoxelShape BlockBoxTwo(double b1x, double b1y, double b1z, double b1w, double b1i, double b1j, double b2x, double b2y, double b2z, double b2w, double b2i, double b2j){
        return Shapes.join(Shapes.box(b1x/16,b1y/16,b1z/16,b1w/16,b1i/16,b1j/16),Shapes.box(b2x/16,b2y/16,b2z/16,b2w/16,b2i/16,b2j/16), BooleanOp.OR);
    }

    /* Поменять местами keys и values */
    public static <K,V> Map<V,K> RevertMap(Map<K,V> map){
        Map<V,K> rmap = new HashMap<>();
        for(Map.Entry<K, V> entry : map.entrySet()){
            rmap.put(entry.getValue(),entry.getKey());
        }
        return rmap;
    }

    /* В строка */
    /*public static ByteBuf ToByteBuf(Object obj){
        if(obj instanceof Integer){
            return Unpooled.copyInt((int)obj);
        }else if(obj instanceof Float){
            return Unpooled.copyFloat((float)obj);
        }else if(obj instanceof Double){
            return Unpooled.copyDouble((double)obj);
        }else if(obj instanceof Long){
            return Unpooled.copyLong((long)obj);
        }else if(obj instanceof Boolean){
            return Unpooled.copyBoolean((boolean) obj);
        }else if(obj instanceof String){
            return Unpooled.wrappedBuffer(((String)obj).getBytes());
        }else if(obj instanceof Enum<?>){
            return Unpooled.wrappedBuffer(((Enum)obj).name().getBytes());
        }else if (obj instanceof PlayerDataStorage) {
            return DataStorage.toByteBuf((PlayerDataStorage)obj);
        }else if (obj instanceof PlayerDataPermanentStorage) {
            return DataStorage.toByteBuf((PlayerDataPermanentStorage)obj);
        }

        LogUtils.getLogger().warn("Not found convert ["+obj.getClass().getName()+"] to ByteBuf!");
        return Unpooled.EMPTY_BUFFER;
    }*/

    /* Из строки */
    /*public static <T> T FromByteBuf(ByteBuf buf, Class<T> clazz){
        if(clazz.equals(Integer.class)){
            return clazz.cast(buf.readInt());
        }else if(clazz.equals(Float.class)){
            return clazz.cast(buf.readFloat());
        }else if(clazz.equals(Double.class)){
            return clazz.cast(buf.readDouble());
        }else if(clazz.equals(Long.class)){
            return clazz.cast(buf.readLong());
        }else if(clazz.equals(Boolean.class)){
            return clazz.cast(buf.readBoolean());
        }else if(clazz.equals(String.class)){
            return clazz.cast(buf.toString(StandardCharsets.UTF_8));
        }else if(clazz.isEnum()){
            return clazz.cast(Enum.valueOf((Class<Enum>)clazz,buf.toString(StandardCharsets.UTF_8)));
        }else if (clazz.equals(PlayerDataStorage.class)) {
            return clazz.cast(DataStorage.fromByteBuf(buf,PlayerDataStorage.class));
        }else if (clazz.equals(PlayerDataPermanentStorage.class)) {
            return clazz.cast(DataStorage.fromByteBuf(buf,PlayerDataPermanentStorage.class));
        }

        LogUtils.getLogger().warn("Not found convert ByteBuf to ["+clazz.getName()+"]!");
        return (T)new Object();
    }*/

    /* Конвертировать список в массив */
    public static <T> T[] ListToArray(List<T> list){
        @SuppressWarnings("unchecked")
        T[] array = (T[]) new Object[list.size()];
        for(int i = 0; i < list.size(); i++){
            array[i] = list.get(i);
        }
        return array;
    }

    /* Конвертировать список в массив байтов */
    public static byte[] ListToByteArray(List<Byte> list){
        byte[] array = new byte[list.size()];
        for(int i = 0; i < list.size(); i++){
            array[i] = list.get(i).byteValue();
        }
        return array;
    }

    /* Удалить концовку */
    public static String RemoveEnd(String base, String end){
        String result = base;
        if(base.endsWith(end)){
            result = base.substring(0,base.length()-end.length());
        }
        return result;
    }

    /* Удалить из айди приписки _slab, _stairs */
    public static String RemoveFromIDSlabsStairsETC(String ID){
        return RemoveEnd(RemoveEnd(ID,"_stairs"),"_slab");
    }

    /* Элемент из ST */
    public static boolean ElementFromST(String ID){
        return ID.startsWith("st:");
    }

    /* Получить айди блока */
    public static String GetBlockID(Block block){
        return BuiltInRegistries.BLOCK.wrapAsHolder(block).getRegisteredName();
    }

    /* Блок из ST */
    public static boolean BlockFromST(String ID){
        return ElementFromST(ID);
    }
    public static boolean BlockFromST(Block block){return BlockFromST(GetBlockID(block));}

    /* Игрок в креативе */
    public static boolean InCreative(Player plr){
        return plr.isCreative()||plr.isSpectator();
    }

    /* Игрок в выживании */
    public static boolean InSurvival(Player plr){
        return !InCreative(plr);
    }
}
