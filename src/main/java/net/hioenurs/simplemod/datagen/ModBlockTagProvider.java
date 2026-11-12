package net.hioenurs.simplemod.datagen;

import net.hioenurs.simplemod.SimpleMod;
import net.hioenurs.simplemod.block.ModBlocks;
import net.hioenurs.simplemod.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                               @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, SimpleMod.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.LOGS_THAT_BURN)
                .add(ModBlocks.MALUS_LOG.get())
                .add(ModBlocks.MALUS_STRIPPED_LOG.get())
                .add(ModBlocks.MALUS_WOOD.get())
                .add(ModBlocks.MALUS_STRIPPED_WOOD.get());

        tag(BlockTags.LEAVES)
                .add(ModBlocks.YELLOW_MALUS_LEAVES.get())
                .add(ModBlocks.HALF_MALUS_LEAVES.get())
                .add(ModBlocks.GREEN_MALUS_LEAVES.get())
                .add(ModBlocks.RED_MALUS_LEAVES.get())
                .add(ModBlocks.CIDER_MALUS_LEAVES.get());

        tag(ModTags.Blocks.METAL_DETECTOR_VALUABLES)
                .add(ModBlocks.BISMUTH_BLOCK.get())
                .addTag(Tags.Blocks.ORES);

        tag(ModTags.Blocks.LAVA_DETECTOR_VALUABLES)
                .add(Blocks.LAVA);

        tag(ModTags.Blocks.WATER_DETECTOR_VALUABLES)
                .add(Blocks.WATER);

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.MUDBRICK.get())
                .add(ModBlocks.MUDBRICK_SLAB.get())
                .add(ModBlocks.MUDBRICK_STAIRS.get())
                .add(ModBlocks.MUDBRICK_WALL.get())
                .add(ModBlocks.WET_MUDBRICK.get())
                .add(ModBlocks.DRIED_MUDBRICK.get())
                .add(ModBlocks.DRYING_MUDBRICK.get())
                .add(ModBlocks.WAXED_WET_MUDBRICK.get())
                .add(ModBlocks.WAXED_DRIED_MUDBRICK.get())
                .add(ModBlocks.WAXED_DRYING_MUDBRICK.get())
                .add(ModBlocks.WAXED_MUDBRICK.get())
                .add(ModBlocks.CARVED_OCHRE_SANDSTONE_WALL.get())
                .add(ModBlocks.CARVED_OCHRE_SANDSTONE.get())
                .add(ModBlocks.CARVED_OCHRE_SANDSTONE_STAIRS.get())
                .add(ModBlocks.CARVED_OCHRE_SANDSTONE_SLAB.get())
                .add(ModBlocks.CARVED_RED_SANDSTONE.get())
                .add(ModBlocks.CARVED_RED_SANDSTONE_SLAB.get())
                .add(ModBlocks.CARVED_RED_SANDSTONE_STAIRS.get())
                .add(ModBlocks.CARVED_RED_SANDSTONE_WALL.get())
                .add(ModBlocks.CARVED_SANDSTONE.get())
                .add(ModBlocks.CARVED_SANDSTONE_SLAB.get())
                .add(ModBlocks.CARVED_SANDSTONE_STAIRS.get())
                .add(ModBlocks.CARVED_SANDSTONE_WALL.get());

        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.BISMUTH_BLOCK.get());

        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.BISMUTH_BLOCK.get());
        tag(BlockTags.FENCES)
                .add(ModBlocks.BISMUTH_FENCE.get());
        tag(BlockTags.FENCE_GATES)
                .add(ModBlocks.BISMUTH_FENCE_GATE.get());
        tag(BlockTags.WALLS)
                .add(ModBlocks.BISMUTH_WALL.get())
                //millenaire walls
                .add(ModBlocks.MUDBRICK_WALL.get())
                .add(ModBlocks.BLACK_PAINTED_WALL.get())
                .add(ModBlocks.BLUE_PAINTED_WALL.get())
                .add(ModBlocks.BROWN_PAINTED_WALL.get())
                .add(ModBlocks.CYAN_PAINTED_WALL.get())
                .add(ModBlocks.GRAY_PAINTED_WALL.get())
                .add(ModBlocks.GREEN_PAINTED_WALL.get())
                .add(ModBlocks.LIGHT_BLUE_PAINTED_WALL.get())
                .add(ModBlocks.LIME_PAINTED_WALL.get())
                .add(ModBlocks.MAGENTA_PAINTED_WALL.get())
                .add(ModBlocks.ORANGE_PAINTED_WALL.get())
                .add(ModBlocks.PINK_PAINTED_WALL.get())
                .add(ModBlocks.PURPLE_PAINTED_WALL.get())
                .add(ModBlocks.RED_PAINTED_WALL.get())
                .add(ModBlocks.SILVER_PAINTED_WALL.get())
                .add(ModBlocks.WHITE_PAINTED_WALL.get())
                .add(ModBlocks.YELLOW_PAINTED_WALL.get())
                .add(ModBlocks.CARVED_SANDSTONE_WALL.get())
                .add(ModBlocks.CARVED_RED_SANDSTONE_WALL.get())
                .add(ModBlocks.CARVED_OCHRE_SANDSTONE_WALL.get())
                .add(ModBlocks.SNOW_WALL.get())
                .add(ModBlocks.GRAY_TILES_WALL.get())
                .add(ModBlocks.GREEN_TILES_WALL.get())
                .add(ModBlocks.BROWN_TILES_WALL.get());

        tag(BlockTags.BEDS)
                .add(ModBlocks.CHARPOY_BED.get())
                .add(ModBlocks.THATCH_BED.get());

        tag(ModTags.Blocks.NEEDS_NORMAN_TOOL)
                .addTag(BlockTags.NEEDS_IRON_TOOL);

        tag(ModTags.Blocks.INCORRECT_FOR_NORMAN_TOOL)
            .addTag(BlockTags.INCORRECT_FOR_IRON_TOOL)
            .remove(ModTags.Blocks.NEEDS_NORMAN_TOOL);

        tag(ModTags.Blocks.NEEDS_MAYAN_TOOL)
                .addTag(BlockTags.NEEDS_IRON_TOOL);

        tag(ModTags.Blocks.INCORRECT_FOR_MAYAN_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_IRON_TOOL)
                .remove(ModTags.Blocks.NEEDS_MAYAN_TOOL);

        tag(ModTags.Blocks.NEEDS_BYZANTINE_TOOL)
                .addTag(BlockTags.NEEDS_IRON_TOOL);

        tag(ModTags.Blocks.INCORRECT_FOR_BYZANTINE_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_IRON_TOOL)
                .remove(ModTags.Blocks.NEEDS_BYZANTINE_TOOL);
    }
}
