package net.hioenurs.simplemod.block.entity;

import net.hioenurs.simplemod.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class PanelEntity extends BlockEntity {

    // Mirroring old Millénaire variables
    public int panelType = 1;
    public BlockPos buildingPos = BlockPos.ZERO;

    // Fixed constructor signature to accept exactly what the registry system expects
    public PanelEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.PANEL_ENTITY.get(), pos, state);
    }

    // Save data to the world file
    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("PanelType", this.panelType);
        if (this.buildingPos != null) {
            tag.putLong("BuildingPos", this.buildingPos.asLong());
        }
    }

    // Load data when the chunk loads
    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.panelType = tag.getInt("PanelType");
        if (tag.contains("BuildingPos")) {
            this.buildingPos = BlockPos.of(tag.getLong("BuildingPos"));
        }
    }
}
