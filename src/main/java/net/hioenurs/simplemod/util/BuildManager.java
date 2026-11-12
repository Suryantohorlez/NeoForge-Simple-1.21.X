package net.hioenurs.simplemod.util;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class BuildManager {



    /**
     * Internal record to store processed block data from strings/states.
     */
    public record SimpleBlockInfo(String id, BlockState state, BlockPos worldPos) {}

    private record BuildJob(
            ServerLevel level,
            List<SimpleBlockInfo> blockQueue,
            int currentIndex
    ) {}

    private static final List<BuildJob> ACTIVE_JOBS = new ArrayList<>();
    private static int tickCounter = 0;

    /**
     * Call this from your Item's useOn method.
     */
    public static void startBuild(ServerLevel level, StructureTemplate template, BlockPos origin, Rotation rotation) {
        // Define the settings with the chosen rotation
        StructurePlaceSettings settings = new StructurePlaceSettings()
                .setRotation(rotation)
                .setIgnoreEntities(false); // Change to true if you don't want mobs

        // Use the Reflection helper to get the 36 blocks
        List<StructureTemplate.Palette> palettes = getPrivatePalettes(template);
        if (palettes.isEmpty()) return;

        List<StructureTemplate.StructureBlockInfo> rawInfos = palettes.get(0).blocks();
        List<SimpleBlockInfo> processedBlocks = new ArrayList<>();

        for (StructureTemplate.StructureBlockInfo info : rawInfos) {
            // calculateRelativePosition takes the NBT local pos (e.g. 0,1,0)
            // and rotates it around (0,0,0) based on the 'rotation'
            BlockPos rotatedOffset = StructureTemplate.calculateRelativePosition(settings, info.pos());

            // Offset it by our clicked origin (the bottom-left anchor)
            BlockPos worldPos = rotatedOffset.offset(origin);

            // Rotate the block state itself (so stairs face the right way)
            BlockState rotatedState = info.state().rotate(rotation);

            String id = BuiltInRegistries.BLOCK.getKey(rotatedState.getBlock()).toString();
            processedBlocks.add(new SimpleBlockInfo(id, rotatedState, worldPos));
        }

        // Sort by Y for bottom-up building
        processedBlocks.sort(Comparator.comparingInt((SimpleBlockInfo b) -> b.worldPos().getY())
                .thenComparingInt(b -> b.worldPos().getX())
                .thenComparingInt(b -> b.worldPos().getZ()));

        ACTIVE_JOBS.add(new BuildJob(level, processedBlocks, 0));
    }

    @SuppressWarnings("unchecked")
    private static List<StructureTemplate.Palette> getPrivatePalettes(StructureTemplate template) {
        try {
            // In development (IntelliJ), the field is usually named 'palettes'
            // If it fails, we look for the intermediate 'f_74483_' name
            Field field;
            try {
                field = StructureTemplate.class.getDeclaredField("palettes");
            } catch (NoSuchFieldException e) {
                field = StructureTemplate.class.getDeclaredField("f_74483_"); // SRG name for palettes
            }

            field.setAccessible(true); // This makes it public at runtime!
            return (List<StructureTemplate.Palette>) field.get(template);
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static void printStructureInfo(StructureTemplate template, BlockPos origin) {
        StructurePlaceSettings settings = new StructurePlaceSettings();

        // 1. Get the raw block info from the NBT
        List<StructureTemplate.StructureBlockInfo> infos = template.filterBlocks(origin, settings, Blocks.AIR);

        System.out.println("--- NBT Structure Info Dump ---");
        System.out.println("Structure Size: " + template.getSize());
        System.out.println("Total Blocks Found: " + infos.size());

        for (StructureTemplate.StructureBlockInfo info : infos) {
            // Get the string ID (e.g., minecraft:oak_stairs)
            String blockId = BuiltInRegistries.BLOCK.getKey(info.state().getBlock()).toString();

            // Get the position relative to your click (or 0,0,0)
            BlockPos pos = info.pos();

            // Get the state (this includes things like 'facing=north', 'half=bottom', etc.)
            String stateInfo = info.state().toString();

            // Print it all out!
            System.out.println(String.format("Block: [%s] | Pos: %s | State: %s", blockId, pos, stateInfo));
        }
        System.out.println("--- End of Dump ---");
    }

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        if (ACTIVE_JOBS.isEmpty()) return;

        tickCounter++;
        if (tickCounter >= 2) {
            tickCounter = 0;
            for (int i = ACTIVE_JOBS.size() - 1; i >= 0; i--) {
                BuildJob job = ACTIVE_JOBS.get(i);
                if (job.currentIndex < job.blockQueue.size()) {
                    SimpleBlockInfo block = job.blockQueue.get(job.currentIndex);

                    job.level.setBlock(block.worldPos(), block.state(), 3);
                    job.level.playSound(null, block.worldPos(), block.state().getSoundType().getPlaceSound(), SoundSource.BLOCKS, 1.0f, 1.0f);
                    job.level.levelEvent(2001, block.worldPos(), Block.getId(block.state()));

                    ACTIVE_JOBS.set(i, new BuildJob(job.level, job.blockQueue, job.currentIndex + 1));
                } else {
                    ACTIVE_JOBS.remove(i);
                }
            }
        }
    }
}