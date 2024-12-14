package woowz.lib.survivaltools;

import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import woowz.lib.survivaltools.blockstateproperties.STBlockDirectionRotation;

import java.util.HashMap;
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
