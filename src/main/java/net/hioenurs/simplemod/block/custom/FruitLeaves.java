package net.hioenurs.simplemod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;

import java.util.List;
import java.util.function.Supplier;

public class FruitLeaves extends LeavesBlock implements BonemealableBlock {
    private static final int MAX_AGE = 2;
    private static final IntegerProperty ageProperty = IntegerProperty.create("age", 0, MAX_AGE);
    private static final IntegerProperty variantProperty = IntegerProperty.create("variant", 0, 10);

    private final List<Supplier<Item>> fruitTypes;

    public FruitLeaves(Properties properties, int maxAge, List<Supplier<Item>> fruitTypes, int defaultVariant) {
        super(properties);
        if (fruitTypes.isEmpty()) {
            throw new IllegalArgumentException("fruit types can not be empty!");
        }
        if (defaultVariant < 0 || defaultVariant >= fruitTypes.size()) {
            throw new IllegalArgumentException("default variant index out of range!");
        }

        //this.MAX_AGE = maxAge;
        //this.ageProperty = IntegerProperty.create("age", 0, MAX_AGE);
        //this.variantProperty = IntegerProperty.create("variant", 0, fruitTypes.size() - 1);
        this.fruitTypes = fruitTypes;

        this.registerDefaultState(this.stateDefinition.any()
                .setValue(ageProperty, 0)
                .setValue(variantProperty, defaultVariant)
                .setValue(DISTANCE, 7)
                .setValue(PERSISTENT, false)
                .setValue(WATERLOGGED, false)
        );
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(DISTANCE, PERSISTENT, WATERLOGGED, ageProperty, variantProperty);
    }

    private boolean isConnectedToTrunk(BlockState state) {
        return state.getValue(DISTANCE) < 7;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if(!isPartOfSameTree(level, pos, state)) {
            if(state.getValue(ageProperty) != 0) {
                level.setBlock(pos, state.setValue(ageProperty, 0), 2);
            }
            return;
        }
        if (!isMaxAge(state) && random.nextFloat() < 0.25F) {
            int newage = getAge(state) + 1;
            level.setBlock(pos, state.setValue(ageProperty, newage), 2);
        }
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return !isMaxAge(state);
    }

    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        return !this.isMaxAge(state) && isPartOfSameTree(level, pos, state);
    }

    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        if(isPartOfSameTree(level, pos, state)) {
            int newage = Math.min(MAX_AGE, getAge(state) + 1);
            level.setBlock(pos, state.setValue(ageProperty, newage), 2);
        }
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (getAge(state) == MAX_AGE) {
            if (!level.isClientSide) {
                int variant = state.getValue(variantProperty);
                Item fruit = fruitTypes.get(variant).get();
                popResource(level, pos, new ItemStack(fruit, 1));
                level.setBlock(pos, state.setValue(ageProperty, 0), 2);
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
        return InteractionResult.PASS;
    }

    private int getAge(BlockState state) {
        return state.getValue(ageProperty);
    }

    private boolean isMaxAge(BlockState state) {
        return this.getAge(state) >= MAX_AGE;
    }

    /**
     * Checks 6 adjacent blocks to ensure all touching fruit leaves are the same variant.
     */

    private boolean isPartOfSameTree(LevelReader level, BlockPos pos, BlockState state) {
        int thisVariant = state.getValue(variantProperty);

        for (BlockPos neighborPos : new BlockPos[] {
                pos.above(), pos.below(),
                pos.north(), pos.south(),
                pos.east(), pos.west()
        }) {
            BlockState neighborState = level.getBlockState(neighborPos);

            if (neighborState.getBlock() instanceof FruitLeaves) {
                if (neighborState.getValue(variantProperty) != thisVariant) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(ageProperty,0)
                .setValue(variantProperty, this.defaultBlockState().getValue(variantProperty));
    }

    //update distance like vanilla leaves to prevent floating leaves

    @Override
    protected BlockState updateShape(BlockState state, Direction facing, BlockState facingState, LevelAccessor level, BlockPos currentPos, BlockPos facingPos) {
        int distance = 7;
        if (facingState.getBlock() instanceof FruitLeaves) {
            distance = Math.min(facingState.getValue(DISTANCE) + 1, 7);
        } else if (facingState.isSolidRender(level, facingPos)) {
            distance = 1;
        }
        return state.setValue(DISTANCE, distance);
    }
}
