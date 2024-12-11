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
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import woowz_brigadir.lib.survivaltools.blockstateproperties.STBlockDirection;
import woowz_brigadir.lib.survivaltools.customcomponents.stobjects.STBlock;

import javax.annotation.Nullable;

public class STSlabBlock extends STBlockBase implements SimpleWaterloggedBlock {
    public static final MapCodec<STSlabBlock> CODEC = simpleCodec(STSlabBlock::new);
    public static final EnumProperty<STBlockDirection> TYPE;
    public static final BooleanProperty WATERLOGGED;
    protected static final VoxelShape BOTTOM_COLLISION;
    protected static final VoxelShape TOP_COLLISION;
    protected static final VoxelShape RIGHT_COLLISION;
    protected static final VoxelShape LEFT_COLLISION;
    protected static final VoxelShape FRONT_COLLISION;
    protected static final VoxelShape BACK_COLLISION;

    public MapCodec<? extends STSlabBlock> codec() {
        return CODEC;
    }

    public STSlabBlock(BlockBehaviour.Properties BBP) {
        super(BBP);
        this.registerDefaultState((BlockState) ((BlockState) this.defaultBlockState().setValue(TYPE, STBlockDirection.BOTTOM)).setValue(WATERLOGGED, false));
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> sd) {
        sd.add(new Property[]{TYPE, WATERLOGGED});
    }

    protected VoxelShape getShape(BlockState state, BlockGetter bg, BlockPos pos, CollisionContext colcon) {
        STBlockDirection st = (STBlockDirection)state.getValue(TYPE);
        switch (st) {
            case TOP -> {
                return TOP_COLLISION;
            }
            case BOTTOM -> {
                return BOTTOM_COLLISION;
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
        BlockState bs = (BlockState) ((BlockState) this.defaultBlockState().setValue(TYPE, STBlockDirection.BOTTOM)).setValue(WATERLOGGED, fs.getType() == Fluids.WATER);
        Direction dir = bpc.getClickedFace();
        BlockState result = null;
        switch (dir){
            case Direction.DOWN:
                result = (BlockState) bs.setValue(TYPE, STBlockDirection.TOP);
                break;
            case Direction.UP:
                result = (BlockState) bs.setValue(TYPE, STBlockDirection.BOTTOM);
                break;
            case Direction.NORTH:
                result = (BlockState) bs.setValue(TYPE, STBlockDirection.BACK);
                break;
            case Direction.SOUTH:
                result = (BlockState) bs.setValue(TYPE, STBlockDirection.FRONT);
                break;
            case Direction.EAST:
                result = (BlockState) bs.setValue(TYPE, STBlockDirection.LEFT);
                break;
            case Direction.WEST:
                result = (BlockState) bs.setValue(TYPE, STBlockDirection.RIGHT);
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
        TYPE = EnumProperty.create("type", STBlockDirection.class);;
        WATERLOGGED = BlockStateProperties.WATERLOGGED;
        BOTTOM_COLLISION = Block.box(0.0, 0.0, 0.0, 16.0, 8.0 , 16.0);
        TOP_COLLISION    = Block.box(0.0, 8.0, 0.0, 16.0, 16.0, 16.0);
        RIGHT_COLLISION  = Block.box(8.0, 0.0, 0.0, 16.0, 16.0, 16.0);
        LEFT_COLLISION   = Block.box(0.0, 0.0, 0.0, 8.0 , 16.0, 16.0);
        FRONT_COLLISION  = Block.box(0.0, 0.0, 0.0, 16.0, 16.0, 8.0 );
        BACK_COLLISION   = Block.box(0.0, 0.0, 8.0, 16.0, 16.0, 16.0);
    }
}