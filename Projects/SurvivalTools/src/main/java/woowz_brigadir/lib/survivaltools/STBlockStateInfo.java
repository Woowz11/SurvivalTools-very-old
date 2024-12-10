package woowz_brigadir.lib.survivaltools;

import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import woowz_brigadir.lib.survivaltools.blockstateproperties.STBlockDirectionRotation;

public class STBlockStateInfo {
    public static STBlockDirectionRotation getHorizontalDirection_SDR(BlockPlaceContext bpc, boolean ThatTop) {
        Direction dir = bpc.getHorizontalDirection().getOpposite();
        return (dir==Direction.NORTH?(ThatTop?STBlockDirectionRotation.TOP_B:STBlockDirectionRotation.BOTTOM_B):(dir==Direction.SOUTH?(ThatTop?STBlockDirectionRotation.TOP_F:STBlockDirectionRotation.BOTTOM_F):(dir==Direction.EAST?(ThatTop?STBlockDirectionRotation.TOP_L:STBlockDirectionRotation.BOTTOM_L):(ThatTop?STBlockDirectionRotation.TOP_R:STBlockDirectionRotation.BOTTOM_R))));
    }

    public static VoxelShape BlockBoxTwo(double b1x, double b1y, double b1z, double b1w, double b1i, double b1j, double b2x, double b2y, double b2z, double b2w, double b2i, double b2j){
        return Shapes.join(Shapes.box(b1x/16,b1y/16,b1z/16,b1w/16,b1i/16,b1j/16),Shapes.box(b2x/16,b2y/16,b2z/16,b2w/16,b2i/16,b2j/16), BooleanOp.OR);
    }
}
