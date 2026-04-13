package net.hioenurs.simplemod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.StainedGlassPaneBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.*;
import org.jetbrains.annotations.Nullable;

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

        this.registerDefaultState(this.defaultBlockState()
                .setValue(NORTH, false)
                .setValue(EAST, false)
                .setValue(SOUTH, false)
                .setValue(WEST, false)
                .setValue(ROS_N, false)
                .setValue(ROS_E, false)
                .setValue(ROS_S, false)
                .setValue(ROS_W, false)
                .setValue(ROS_U, false)
                .setValue(ROS_D, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(ROS_N, ROS_E, ROS_S, ROS_W, ROS_U, ROS_D);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return updateAll(ctx.getLevel(), ctx.getClickedPos(), defaultBlockState());
    }

    @Override
    public void neighborChanged(BlockState state, Level level, BlockPos pos,
                                Block block, BlockPos fromPos, boolean isMoving) {
        if (!level.isClientSide) {
            level.setBlock(pos, updateAll(level, pos, state), 2);
        }
    }

    private BlockState updateAll(LevelAccessor level, BlockPos pos, BlockState state) {

        boolean north = connectsTo(level, pos.north());
        boolean south = connectsTo(level, pos.south());
        boolean east  = connectsTo(level, pos.east());
        boolean west  = connectsTo(level, pos.west());

        boolean sameN = same(level, pos.north());
        boolean sameS = same(level, pos.south());
        boolean sameE = same(level, pos.east());
        boolean sameW = same(level, pos.west());
        boolean sameU = same(level, pos.above());
        boolean sameD = same(level, pos.below());

        return state
                // vanilla geometry
                .setValue(NORTH, north)
                .setValue(SOUTH, south)
                .setValue(EAST, east)
                .setValue(WEST, west)

                // rosetta logic
                .setValue(ROS_N, sameN)
                .setValue(ROS_S, sameS)
                .setValue(ROS_E, sameE)
                .setValue(ROS_W, sameW)
                .setValue(ROS_U, sameU)
                .setValue(ROS_D, sameD);
    }

    private boolean same(LevelAccessor level, BlockPos pos) {
        return level.getBlockState(pos).getBlock() instanceof PaintedStainedGlassPaneBlock pane
                && pane.color == this.color;
    }

    // IMPORTANT: still connect to solid blocks visually
    private boolean connectsTo(LevelAccessor level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        return state.isFaceSturdy(level, pos, Direction.UP) || same(level, pos);
    }
}