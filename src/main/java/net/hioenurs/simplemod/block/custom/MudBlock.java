package net.hioenurs.simplemod.block.custom;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

import java.util.function.Supplier;

public class MudBlock extends Block {
    public static final MapCodec<MudBlock> CODEC = simpleCodec(MudBlock::new);
    private final Supplier<Block> nextStage;

    // Accepts a Supplier<Block> to guarantee lazy execution
    public MudBlock(Supplier<Block> nextStage, Properties properties) {
        super(properties);
        this.nextStage = nextStage;
    }

    public MudBlock(Properties properties) {
        super(properties);
        this.nextStage = null;
    }

    @Override
    protected MapCodec<? extends Block> codec() {
        return CODEC;
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return this.nextStage != null;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (this.nextStage != null && random.nextFloat() < 0.20f) {
            level.setBlockAndUpdate(pos, this.nextStage.get().defaultBlockState());
        }
    }
}
