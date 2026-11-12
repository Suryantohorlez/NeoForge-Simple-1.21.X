package net.hioenurs.simplemod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class ChimneyBlock extends Block {

    public static final BooleanProperty SMOKING = BlockStateProperties.LIT;
    protected static final VoxelShape THIN = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 15.0D, 16.0D);
    protected static final VoxelShape MEDIUM = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 15.0D, 16.0D);
    protected static final VoxelShape BIG = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 15.0D, 16.0D);

    public int voxelnumber;

    /*
    TODO: make smoke particles come out of the top, check for oven or something like it below
     */
    public ChimneyBlock(Properties properties, int voxelnumber) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(SMOKING, true));
        this.voxelnumber = voxelnumber;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(SMOKING);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide) {
            // Toggle the boolean value
            boolean currentState = state.getValue(SMOKING);
            level.setBlock(pos, state.setValue(SMOKING, !currentState), 3);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        super.animateTick(state, level, pos, random);
        // Only render if the block state is set to SMOKING
        if (!state.getValue(SMOKING)) {
            return;
        }

        // 1. Cozy/Standard Campfire Smoke (Spawns 1-2 particles EVERY TICK for thickness)
        int particleCount = random.nextInt(2) + 1; // Spawns 1 or 2 per tick
        for (int i = 0; i < particleCount; i++) {
            double x = pos.getX() + 0.5D + (random.nextDouble() - 0.5D) * 0.3D;
            double y = pos.getY() + 1.0D;
            double z = pos.getZ() + 0.5D + (random.nextDouble() - 0.5D) * 0.3D;

            // Slow, gentle upward drift (campfire default is ~0.07D)
            double xSpeed = (random.nextDouble() - 0.5D) * 0.005D;
            double ySpeed = 0.07D;
            double zSpeed = (random.nextDouble() - 0.5D) * 0.005D;

            level.addParticle(
                    ParticleTypes.CAMPFIRE_COSY_SMOKE,
                    x, y, z,
                    xSpeed, ySpeed, zSpeed
            );
        }
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        if (voxelnumber == 1) {
            return THIN;
        } else if (voxelnumber == 2) {
            return MEDIUM;
        } else {
            return BIG;
        }
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        if (direction == Direction.UP && !state.canSurvive(level, pos)) {
            level.scheduleTick(pos, this, 1);
        }
        return super.updateShape(state, direction, neighborState, level, pos, neighborPos);
    }
}
