package net.hioenurs.simplemod.entity.block_entity;

import net.hioenurs.simplemod.entity.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class MillBedBlockEntity extends BlockEntity {
    public MillBedBlockEntity(BlockPos pos, BlockState state) {
        // We pass our custom block entity type to the super constructor
        super(ModEntities.MILL_BED.get(), pos, state);
    }

    // We purposefully leave out vanilla color/dye data fields here.
    // This provides just enough structural data to satisfy the client renderer
    // without triggering asset palette crashes.
}
