package net.hioenurs.simplemod.block.mockblocks;

import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.material.MapColor;

public class MockBlockMainChest extends Block {
    // In modern Minecraft, FACING property typically comes from HorizontalDirectionalBlock
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;

    public MockBlockMainChest() {
        // Properties are configured using a builder instead of separate methods
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.WOOD)
                .ignitedByLava()
                .instrument(net.minecraft.world.level.block.state.properties.NoteBlockInstrument.BASS)
                .strength(2.5F) // Standard chest strength
                .sound(SoundType.WOOD)
        );

        // Define the default state for the block
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    // Tells Minecraft to store properties (like FACING) on this block
    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    // Handles setting the facing direction automatically when a player places the block
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        // Try removing .getOpposite() if the arrow is backwards
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection());
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }
}

