package net.hioenurs.simplemod.item.custom;

import net.hioenurs.simplemod.block.custom.BlockMillBed;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;


public class BlockMillBedItem extends BlockItem {
    public BlockMillBedItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    protected boolean placeBlock(BlockPlaceContext context, BlockState state) {
        Level level = context.getLevel();
        BlockPos footPos = context.getClickedPos();
        Direction facing = context.getHorizontalDirection();
        BlockPos headPos = footPos.relative(facing);

        // Check if both spaces are empty/replaceable before placing
        if (level.getBlockState(headPos).canBeReplaced(context) && level.getWorldBorder().isWithinBounds(headPos)) {

            // 1. Place the Foot half using the correct BlockMillBed properties
            BlockState footState = state.setValue(BlockMillBed.FACING, facing).setValue(BlockMillBed.PART, BedPart.FOOT);
            level.setBlock(footPos, footState, 3);

            // 2. Place the Head half one block forward
            BlockState headState = state.setValue(BlockMillBed.FACING, facing).setValue(BlockMillBed.PART, BedPart.HEAD);
            level.setBlock(headPos, headState, 3);

            return true;
        }

        return false;
    }
}
