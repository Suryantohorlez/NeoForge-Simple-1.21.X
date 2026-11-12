package net.hioenurs.simplemod.util;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

import java.util.*;

public class StructureUtils {
    public static List<StructureTemplate.StructureBlockInfo> getBlocksFromNBT(ServerLevel level, ResourceLocation structureLocation) {
        StructureTemplateManager manager = level.getStructureManager();
        Optional<StructureTemplate> templateOpt = manager.get(structureLocation);

        if (templateOpt.isPresent()) {
            StructureTemplate template = templateOpt.get();
            StructurePlaceSettings settings = new StructurePlaceSettings();

            // Get all blocks
            List<StructureTemplate.StructureBlockInfo> blockInfos = template.filterBlocks(BlockPos.ZERO, settings, Blocks.AIR);

            // CRITICAL: Sort by Y so it builds bottom-to-top
            List<StructureTemplate.StructureBlockInfo> mutableList = new ArrayList<>(blockInfos);
            mutableList.sort(Comparator.comparingInt(info -> info.pos().getY()));

            return mutableList;
        }
        return Collections.emptyList();
    }
}
