package woowz.lib.survivaltools;

import net.minecraft.client.Minecraft;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.fml.LogicalSide;
import woowz.lib.survivaltools.blockstateproperties.STBlockDirectionRotation;
import woowz.lib.survivaltools.data.GlobalData;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class ST {
    /* Майнкрафт */
    public static final Minecraft minecraft = Minecraft.getInstance();

    /* Вызов происходит на стороне клиента? */
    public static boolean IsClient(Level l){
        if(l==null){return true;};
        return l.isClientSide;
    }
    public static boolean IsClient(Player l){
        return IsClient(l.level());
    }
    public static boolean IsClient(LogicalSide l){
        return l.isClient();
    }

    /* Вызов происходит на стороне сервера? */
    public static boolean IsServer(Level l){
        return !IsClient(l);
    }
    public static boolean IsServer(Player l){
        return !IsClient(l.level());
    }
    public static boolean IsServer(LogicalSide l){
        return !IsClient(l);
    }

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

    /* Эта строка является True */
    public static boolean IsTrue(String str){
        return str=="true"||str=="True"||str=="1"||str=="1.0";
    }

    /* Сейчас на сервере режим стройки? */
    public static boolean InBuildMode(Player player){
        AtomicBoolean result = new AtomicBoolean(false);
        if(IsClient(player)){
            result.set(GlobalData.clientinfo.BuildMode);
        }else{
            GlobalData.Run(player, globaldata -> {
                result.set(globaldata.info.BuildMode);
            });
        }
        return result.get();
    }
    public static boolean InBuildMode(TickEvent.PlayerTickEvent event){
        return InBuildMode(event.player);
    }

    /* Сейчас на сервере режим публичного сервера? */
    public static boolean InHostMode(Player player){
        return !InBuildMode(player);
    }
    public static boolean InHostMode(TickEvent.PlayerTickEvent event){
        return !InBuildMode(event);
    }
}
