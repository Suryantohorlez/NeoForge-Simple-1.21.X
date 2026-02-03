package net.hioenurs.simplemod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.ItemAbility;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public class ModTreeBlocks extends RotatedPillarBlock {
    private final Supplier<Block> log;
    private final Supplier<Block> striplog;
    private final Supplier<Block> stripwood;
    private final Supplier<Block> wood;

    public ModTreeBlocks(Properties properties, Supplier<Block> log, Supplier<Block> striplog,
                         Supplier<Block> wood, Supplier<Block> stripwood) {
        super(properties);
        this.log = log;
        this.striplog = striplog;
        this.wood = wood;
        this.stripwood = stripwood;
    }

    @Override
    public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction){
        return true;
    }

    @Override
    public int getFlammability(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 5;
    }

    @Override
    public int getFireSpreadSpeed(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return 5;
    }

    @Override
    @Nullable
    public BlockState getToolModifiedState(BlockState state, UseOnContext context, ItemAbility itemAbility,
                                                     boolean simulate) {
        if(context.getItemInHand().getItem() instanceof AxeItem) {
            if(state.is(log.get())) {
                return striplog.get().defaultBlockState().setValue(AXIS, state.getValue(AXIS));
            }

            if(state.is(wood.get())) {
                return stripwood.get().defaultBlockState().setValue(AXIS, state.getValue(AXIS));
            }
        }

        return super.getToolModifiedState(state, context, itemAbility, simulate);
    }

}
