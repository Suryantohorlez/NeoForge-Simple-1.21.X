package net.hioenurs.simplemod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.piglin.PiglinAi;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class ModBushTwoBlock extends Block implements BonemealableBlock {
    public static final EnumProperty<DoubleBlockHalf> HALF = BlockStateProperties.DOUBLE_BLOCK_HALF;
    private static int maxAge = 7;
    public static IntegerProperty AGE =  IntegerProperty.create("age", 0, maxAge);
    private final VoxelShape[] topShapes;
    private final VoxelShape[] bottomShapes;
    private final Supplier<ItemLike> CROP_ITEM;
    private final Block[] farmBlocks;

    public ModBushTwoBlock(Properties properties, int maxAge, VoxelShape[] topShapess, VoxelShape[] bottomShape,
                           Supplier<ItemLike> CROP_ITEM, Block[] farmBlocks) {
        super(properties);
        setMaxAge(maxAge);
        this.topShapes = topShapess;
        this.bottomShapes = bottomShape;
        this.CROP_ITEM = CROP_ITEM;
        this.farmBlocks = farmBlocks;
        this.registerDefaultState(this.stateDefinition.any().setValue(AGE, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(HALF,AGE);
    }

    @Override
    public boolean isRandomlyTicking(BlockState state) {
        return state.getValue(AGE) < maxAge;
    }

    public void setMaxAge(int maxAge) {
        this.maxAge = maxAge;
    }

    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        boolean answer = false;
        for(Block b : farmBlocks){
            if(b == state.getBlock()){
                answer = true;
            }
        }

        return answer;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (state.getValue(HALF) == DoubleBlockHalf.LOWER) {
            int age = state.getValue(AGE);
            if (age < maxAge && random.nextFloat() < 0.2f) {
                int newAge = age + 1;
                level.setBlock(pos, state.setValue(AGE, newAge), 2);
                BlockPos topPos = pos.above();
                BlockState topState = level.getBlockState(topPos);
                if (topState.is(this)) {
                    level.setBlock(topPos, topState.setValue(AGE, newAge), 2);
                }
            }
        }
    }

    public IntegerProperty getAgeProperty() {
        return AGE;
    }

    public int getMaxAge() {
        return maxAge;
    }

    protected ItemLike getBaseSeedId() {
        return CROP_ITEM.get();
    }

    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        return new ItemStack(this.getBaseSeedId());
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        int age = state.getValue(AGE);
        if (state.getValue(HALF) == DoubleBlockHalf.LOWER) {
            return bottomShapes[Math.min(age, maxAge)];
        } else {
            return topShapes[Math.min(age, maxAge)];
        }
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockPos pos = context.getClickedPos();
        Level level = context.getLevel();

        if (pos.getY() < level.getMaxBuildHeight() - 1 && level.getBlockState(pos.above()).canBeReplaced(context)) {
            return this.defaultBlockState().setValue(HALF, DoubleBlockHalf.LOWER).setValue(AGE, 0);
        }
        return null;
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer,
                            ItemStack stack) {
        level.setBlock(pos.above(), this.defaultBlockState().setValue(HALF, DoubleBlockHalf.UPPER).setValue(AGE, 0), 3);
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        // Spawn break particles & piglin anger logic
        this.spawnDestroyParticles(level, player, pos, state);
        if (state.is(BlockTags.GUARDED_BY_PIGLINS)) {
            PiglinAi.angerNearbyPiglins(player, false);
        }
        level.gameEvent(GameEvent.BLOCK_DESTROY, pos, GameEvent.Context.of(player, state));

        // Handle double-block with HALF property
        DoubleBlockHalf half = state.getValue(HALF);
        BlockPos otherPos = (half == DoubleBlockHalf.LOWER) ? pos.above() : pos.below();
        BlockState otherState = level.getBlockState(otherPos);
        if (otherState.is(this) && otherState.getValue(HALF) != half) {
            level.setBlock(otherPos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
            level.levelEvent(player, 2001, otherPos, Block.getId(otherState));
        }

        return state;
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader levelReader, BlockPos blockPos, BlockState blockState) {
        return blockState.getValue(AGE) < maxAge;
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource randomSource, BlockPos blockPos, BlockState blockState) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel serverLevel, RandomSource randomSource, BlockPos blockPos, BlockState blockState) {
        if (blockState.getValue(HALF) == DoubleBlockHalf.LOWER) {
            int age = blockState.getValue(AGE);
            if (age < maxAge) {
                int newAge = age + 1;
                serverLevel.setBlock(blockPos, blockState.setValue(AGE, newAge), 2);
                BlockPos topPos = blockPos.above();
                BlockState topState = serverLevel.getBlockState(topPos);
                if (topState.is(this)) {
                    serverLevel.setBlock(topPos, topState.setValue(AGE, newAge), 2);
                }
            }
        } else if (blockState.getValue(HALF) == DoubleBlockHalf.UPPER) {
            int age = blockState.getValue(AGE);
            if (age < maxAge) {
                int newAge = age + 1;
                serverLevel.setBlock(blockPos, blockState.setValue(AGE, newAge), 2);
                BlockPos bottomPos = blockPos.below();
                BlockState bottomState = serverLevel.getBlockState(bottomPos);
                if (bottomState.is(this)) {
                    serverLevel.setBlock(bottomPos, bottomState.setValue(AGE, newAge), 2);
                }
            }
        }
    }

    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (state.getValue(HALF) == DoubleBlockHalf.LOWER) {
            int age = state.getValue(AGE);
            if (age == maxAge) {
                popResource(level, pos, new ItemStack(CROP_ITEM.get()));
                level.setBlock(pos, state.setValue(AGE, 0), 2);
                BlockPos topPos = pos.above();
                BlockState topState = level.getBlockState(topPos);
                if (topState.is(this)) {
                    level.setBlock(topPos, topState.setValue(AGE, 0), 2);
                }
                return InteractionResult.sidedSuccess(level.isClientSide);
            }
        }
        return InteractionResult.PASS;
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos blockpos = pos.below();
        BlockState belowBlockState = level.getBlockState(blockpos);
        return this.mayPlaceOn(belowBlockState, level, blockpos);
    }
}
