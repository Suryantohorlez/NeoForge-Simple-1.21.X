package net.hioenurs.simplemod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.phys.BlockHitResult;

import java.util.Map;

public class ShoutPanelBlock extends Block {
    public ShoutPanelBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide() && level instanceof ServerLevel serverLevel) {
            var structureManager = serverLevel.structureManager();

            // Grabs a primitive Map of any active structure layout occupying these exact coordinates
            Map<Structure, ?> structuresAtPos = structureManager.getAllStructuresAt(pos);

            if (!structuresAtPos.isEmpty()) {
                // Get the first structure entry from the Map keys
                Structure structure = structuresAtPos.keySet().iterator().next();
                var registry = serverLevel.registryAccess().registryOrThrow(Registries.STRUCTURE);

                // Get its system resource path (e.g. "minecraft:village_plains")
                String structureName = registry.getKey(structure) != null
                        ? registry.getKey(structure).toString()
                        : "Unknown Structure";

                String message = String.format("[Shout Panel] I am inside '%s' at Coordinates: X=%d, Y=%d, Z=%d!",
                        structureName, pos.getX(), pos.getY(), pos.getZ());

                player.sendSystemMessage(Component.literal(message));
            } else {
                player.sendSystemMessage(Component.literal("[Shout Panel] I'm not in a structure!"));
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.CONSUME;
    }
}