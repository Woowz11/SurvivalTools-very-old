package woowz_brigadir.lib.survivaltools.custom.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import woowz_brigadir.lib.survivaltools.STBlockStateInfo;
import woowz_brigadir.lib.survivaltools.blockstateproperties.STBlockDirectionRotation;

import javax.annotation.Nullable;

public class STStairsBlock extends Block implements SimpleWaterloggedBlock {
    public static final MapCodec<STStairsBlock> CODEC = simpleCodec(STStairsBlock::new);
    public static final EnumProperty<STBlockDirectionRotation> TYPE;
    public static final BooleanProperty WATERLOGGED;
    protected static final VoxelShape BOTTOM_B_COLLISION;
    protected static final VoxelShape BOTTOM_F_COLLISION;
    protected static final VoxelShape BOTTOM_R_COLLISION;
    protected static final VoxelShape BOTTOM_L_COLLISION;
    protected static final VoxelShape TOP_B_COLLISION;
    protected static final VoxelShape TOP_F_COLLISION;
    protected static final VoxelShape TOP_R_COLLISION;
    protected static final VoxelShape TOP_L_COLLISION;
    protected static final VoxelShape RIGHT_COLLISION;
    protected static final VoxelShape LEFT_COLLISION;
    protected static final VoxelShape FRONT_COLLISION;
    protected static final VoxelShape BACK_COLLISION;

    public MapCodec<? extends STStairsBlock> codec() {
        return CODEC;
    }

    public STStairsBlock(Properties BBP) {
        super(BBP);
        this.registerDefaultState((BlockState) ((BlockState) this.defaultBlockState().setValue(TYPE, STBlockDirectionRotation.BOTTOM_B)).setValue(WATERLOGGED, false));
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> sd) {
        sd.add(new Property[]{TYPE, WATERLOGGED});
    }

    protected VoxelShape getShape(BlockState state, BlockGetter bg, BlockPos pos, CollisionContext colcon) {
        STBlockDirectionRotation st = (STBlockDirectionRotation)state.getValue(TYPE);
        switch (st) {
            case TOP_B -> {
                return TOP_B_COLLISION;
            }
            case BOTTOM_B -> {
                return BOTTOM_B_COLLISION;
            }
            case TOP_F -> {
                return TOP_F_COLLISION;
            }
            case BOTTOM_F -> {
                return BOTTOM_F_COLLISION;
            }
            case TOP_R -> {
                return TOP_R_COLLISION;
            }
            case BOTTOM_R -> {
                return BOTTOM_R_COLLISION;
            }
            case TOP_L -> {
                return TOP_L_COLLISION;
            }
            case BOTTOM_L -> {
                return BOTTOM_L_COLLISION;
            }
            case RIGHT -> {
                return RIGHT_COLLISION;
            }
            case LEFT -> {
                return LEFT_COLLISION;
            }
            case FRONT -> {
                return FRONT_COLLISION;
            }
            default -> {
                return BACK_COLLISION;
            }
        }
    }

    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext bpc) {
        BlockPos pos = bpc.getClickedPos();
        FluidState fs = bpc.getLevel().getFluidState(pos);
        BlockState bs = (BlockState) ((BlockState) this.defaultBlockState().setValue(TYPE, STBlockDirectionRotation.BOTTOM_B)).setValue(WATERLOGGED, fs.getType() == Fluids.WATER);
        Direction dir = bpc.getClickedFace();
        BlockState result = null;
        switch (dir){
            case Direction.DOWN:
                result = (BlockState)bs.setValue(TYPE, STBlockStateInfo.getHorizontalDirection_SDR(bpc,true));
                break;
            case Direction.UP:
                result = (BlockState)bs.setValue(TYPE, STBlockStateInfo.getHorizontalDirection_SDR(bpc,false));
                break;
            case Direction.NORTH:
                result = (BlockState) bs.setValue(TYPE, STBlockDirectionRotation.BACK);
                break;
            case Direction.SOUTH:
                result = (BlockState) bs.setValue(TYPE, STBlockDirectionRotation.FRONT);
                break;
            case Direction.EAST:
                result = (BlockState) bs.setValue(TYPE, STBlockDirectionRotation.LEFT);
                break;
            case Direction.WEST:
                result = (BlockState) bs.setValue(TYPE, STBlockDirectionRotation.RIGHT);
                break;
        }
        return result;
    }

    protected FluidState getFluidState(BlockState bs) {
        return (Boolean) bs.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(bs);
    }

    public boolean placeLiquid(LevelAccessor la, BlockPos pos, BlockState ps, FluidState fs) {
        return true;
    }

    public boolean canPlaceLiquid(@Nullable Player plr, BlockGetter bg, BlockPos pos, BlockState bs, Fluid f) {
        return true;
    }

    protected BlockState updateShape(BlockState bs, Direction dir, BlockState bs2, LevelAccessor la, BlockPos pos, BlockPos pos2) {
        if ((Boolean) bs.getValue(WATERLOGGED)) {
            la.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(la));
        }

        return super.updateShape(bs, dir, bs2, la, pos, pos2);
    }

    protected boolean isPathfindable(BlockState bs, PathComputationType pct) {
        switch (pct) {
            case LAND -> {
                return false;
            }
            case WATER -> {
                return bs.getFluidState().is(FluidTags.WATER);
            }
            case AIR -> {
                return false;
            }
            default -> {
                return false;
            }
        }
    }

    static {
        TYPE = EnumProperty.create("type", STBlockDirectionRotation.class);;
        WATERLOGGED = BlockStateProperties.WATERLOGGED;
        BOTTOM_B_COLLISION = STBlockStateInfo.BlockBoxTwo(0,0,0,16,8,16,0,8,8,16,16,16);
        BOTTOM_F_COLLISION = STBlockStateInfo.BlockBoxTwo(0,0,0,16,8,16,0,8,0,16,16,8 );
        BOTTOM_R_COLLISION = STBlockStateInfo.BlockBoxTwo(0,0,0,16,8,16,8,8,0,16,16,16);
        BOTTOM_L_COLLISION = STBlockStateInfo.BlockBoxTwo(0,0,0,16,8,16,0,8,0,8 ,16,16);

        TOP_B_COLLISION    = STBlockStateInfo.BlockBoxTwo(0,8,0,16,16,16,0,0,8,16,8,16);
        TOP_F_COLLISION    = STBlockStateInfo.BlockBoxTwo(0,8,0,16,16,16,0,0,0,16,8,8 );
        TOP_R_COLLISION    = STBlockStateInfo.BlockBoxTwo(0,8,0,16,16,16,8,0,0,16,8,16);
        TOP_L_COLLISION    = STBlockStateInfo.BlockBoxTwo(0,8,0,16,16,16,0,0,0,8 ,8,16);

        RIGHT_COLLISION    = STBlockStateInfo.BlockBoxTwo(8,0,0,16,16,16,0,0,8,8 ,16,16);
        LEFT_COLLISION     = STBlockStateInfo.BlockBoxTwo(0,0,0,8 ,16,16,8,0,0,16,16,8 );
        FRONT_COLLISION    = STBlockStateInfo.BlockBoxTwo(0,0,0,16,16,8 ,8,0,8,16,16,16);
        BACK_COLLISION     = STBlockStateInfo.BlockBoxTwo(0,0,8,16,16,16,0,0,0,8 ,16,8 );
    }
}