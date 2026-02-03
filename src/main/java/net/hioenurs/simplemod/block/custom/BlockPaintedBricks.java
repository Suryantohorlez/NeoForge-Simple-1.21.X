package net.hioenurs.simplemod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class BlockPaintedBricks extends Block {

    public static final BooleanProperty TOP = BooleanProperty.create("top");
    public static final BooleanProperty BOTTOM = BooleanProperty.create("bottom");

    private DyeColor color;

    public BlockPaintedBricks(DyeColor color) {
        super(Properties.of().strength(1.5f, 10.0f).requiresCorrectToolForDrops());
        this.color = color;
        this.registerDefaultState(this.defaultBlockState()
                .setValue(TOP, false)
                .setValue(BOTTOM, false));
    }

    public DyeColor getColor() {
        return this.color;
    }

    public void setColor(DyeColor color) {
        this.color = color;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(TOP, BOTTOM);
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState();
    }

    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        super.onPlace(state, level, pos, newState, isMoving);
        if (!level.isClientSide) {
            updateColumn(level, pos);
        }
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (!level.isClientSide()) {
            level.scheduleTick(pos, this, 1);
        }
        return super.updateShape(state, direction, neighborState, level, pos, neighborPos);
    }

    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        updateColumn(level, pos);
    }

    private void updateColumn(Level level, BlockPos centerPos) {
        DyeColor color = this.getColor();

        //Step 1: Walk downward to find bottom block
        BlockPos.MutableBlockPos current = centerPos.mutable();
        while (isSameColorBlock(level.getBlockState(current.below()), color)) {
            current.move(Direction.DOWN);
        }

        //Step 2: Walk upward and collect column
        List<BlockPos> column = new ArrayList<>();
        while (isSameColorBlock(level.getBlockState(current), color)) {
            column.add(current.immutable());
            current.move(Direction.UP);
        }

        //Step 3: Update decorated bricks only
        for (int i = 0; i < column.size(); i++) {
            BlockPos pos = column.get(i);
            BlockState state = level.getBlockState(pos);
            BlockState updated = state;

            boolean isTop = i == column.size() - 1;
            boolean isBottom = i == 0;
            boolean isDecorated = state.getBlock() instanceof BlockPaintedBricks;

            if (!isDecorated) {
                continue; // skip plain painted bricks
            }
            if (column.size() == 1) {
                // check edge case
                BlockState below = level.getBlockState(pos.below());
                boolean hasDifferenColorBelow = isOtherColorBrick(below, color);
                if(hasDifferenColorBelow) {
                    updated = state.setValue(BOTTOM, false).setValue(TOP, true);
                } else {
                    updated = state.setValue(BOTTOM, true).setValue(TOP, true);
                }
            } else if (isBottom) {
                updated = state.setValue(BOTTOM, true).setValue(TOP, false);
            } else  if (isTop) {
                updated = state.setValue(BOTTOM, false).setValue(TOP, true);
            } else {
                updated = state.setValue(BOTTOM, false).setValue(TOP, false);
            }

            if (!state.equals(updated)) {
                level.setBlock(pos, updated, Block.UPDATE_ALL);
            }
        }
    }

    private boolean isSameColorBlock(BlockState state, DyeColor targetColor) {
        Block block = state.getBlock();
        return (block instanceof BlockPaintedBricks brick && brick.getColor() == targetColor) ||
                (block instanceof ColoredBricks bricks && bricks.getColor() == targetColor) ||
                (block instanceof ColoredWall wall && wall.getColor() == targetColor) ||
                (block instanceof ColoredSlab slab && slab.getColor() == targetColor) ||
                (block instanceof ColoredStairs stairs && stairs.getColor() == targetColor);
    }

    private boolean isOtherColorBrick(BlockState state, DyeColor color) {
        Block block = state.getBlock();
        if (block instanceof BlockPaintedBricks brick) return brick.getColor() != color;
        if (block instanceof ColoredBricks bricks) return bricks.getColor() != color;
        if (block instanceof ColoredWall wall) return wall.getColor() != color;
        if (block instanceof ColoredSlab slab) return slab.getColor() != color;
        if (block instanceof ColoredStairs stairs) return stairs.getColor() != color;
        return false;
    }
}
