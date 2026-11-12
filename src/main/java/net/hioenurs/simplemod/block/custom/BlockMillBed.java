package net.hioenurs.simplemod.block.custom;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.hioenurs.simplemod.entity.block_entity.MillBedBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class BlockMillBed extends BedBlock implements EntityBlock {
    // 1. Define a clean Codec for 1.21+ requirements
    public static final MapCodec<BlockMillBed> CODEC = RecordCodecBuilder.mapCodec(instance ->
            instance.group(
                    Codec.INT.fieldOf("height").forGetter(BlockMillBed::getBedHeight),
                    propertiesCodec()
            ).apply(instance, BlockMillBed::new)
    );

    private final VoxelShape bedShape;
    private final int bedHeight;

    // We pass DyeColor.RED as a dummy placeholder because BedBlock requires a color
    public BlockMillBed(int heightInPixels, Properties properties) {
        super(DyeColor.RED, properties);
        this.bedHeight = heightInPixels;
        this.bedShape = Block.box(0.0D, 0.0D, 0.0D, 16.0D, (double) heightInPixels, 16.0D);
    }

    // --- PASTE THE RIGHT CLICK LOGIC HERE ---
    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (level.isClientSide) {
            return InteractionResult.CONSUME;
        }

        BlockPos sleepPos = pos;
        if (state.getValue(PART) == BedPart.FOOT) {
            BlockPos headPos = pos.relative(state.getValue(FACING));
            BlockState headState = level.getBlockState(headPos);

            if (headState.is(this) && headState.getValue(PART) == BedPart.HEAD) {
                sleepPos = headPos;
            } else {
                return InteractionResult.PASS;
            }
        }

        // Vanilla logic will now work flawlessly because "this" extends BedBlock!
        player.startSleepInBed(sleepPos).ifLeft(problem -> {
            if (problem.getMessage() != null) {
                player.displayClientMessage(problem.getMessage(), true);
            }
        });

        return InteractionResult.SUCCESS;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return this.bedShape;
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    // NeoForge explicit overrides to guarantee alignment
    public boolean isBed(BlockState state, BlockGetter level, BlockPos pos, @org.jetbrains.annotations.Nullable net.minecraft.world.entity.Entity player) {
        return true;
    }

    @Override
    public @org.jetbrains.annotations.Nullable Direction getBedDirection(BlockState state, LevelReader level, BlockPos pos) {
        return state.getValue(FACING);
    }

    public int getBedHeight() {
        return this.bedHeight;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new MillBedBlockEntity(pos, state);
    }
}
