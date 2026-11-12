package net.hioenurs.simplemod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.StainedGlassPaneBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

public class PaintedStainedGlassPaneBlock extends StainedGlassPaneBlock {

    public static final BooleanProperty ROS_N = BooleanProperty.create("ros_n");
    public static final BooleanProperty ROS_E = BooleanProperty.create("ros_e");
    public static final BooleanProperty ROS_S = BooleanProperty.create("ros_s");
    public static final BooleanProperty ROS_W = BooleanProperty.create("ros_w");
    public static final BooleanProperty ROS_U = BooleanProperty.create("ros_u");
    public static final BooleanProperty ROS_D = BooleanProperty.create("ros_d");

    private final DyeColor color;

    public PaintedStainedGlassPaneBlock(DyeColor color, Properties props) {
        super(color, props);
        this.color = color;
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(NORTH, false).setValue(EAST, false)
                .setValue(SOUTH, false).setValue(WEST, false)
                .setValue(WATERLOGGED, false)
                .setValue(ROS_N, false).setValue(ROS_E, false)
                .setValue(ROS_S, false).setValue(ROS_W, false)
                .setValue(ROS_U, false).setValue(ROS_D, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(ROS_N, ROS_E, ROS_S, ROS_W, ROS_U, ROS_D);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return updateAll(ctx.getLevel(), ctx.getClickedPos(), super.getStateForPlacement(ctx));
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        // Inherit waterlogged logic from super, then apply Rosetta logic
        BlockState updated = super.updateShape(state, direction, neighborState, level, pos, neighborPos);
        return updateAll(level, pos, updated);
    }

    private BlockState updateAll(LevelAccessor level, BlockPos pos, BlockState state) {
        return state
                .setValue(ROS_N, isSame(level, pos.north()))
                .setValue(ROS_S, isSame(level, pos.south()))
                .setValue(ROS_E, isSame(level, pos.east()))
                .setValue(ROS_W, isSame(level, pos.west()))
                .setValue(ROS_U, isSame(level, pos.above()))
                .setValue(ROS_D, isSame(level, pos.below()));
    }

    private boolean isSame(LevelAccessor level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        return state.getBlock() instanceof PaintedStainedGlassPaneBlock pane && pane.color == this.color;
    }
}