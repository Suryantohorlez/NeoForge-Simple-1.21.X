package net.hioenurs.simplemod.util;

import net.hioenurs.simplemod.SimpleMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {


    public static class Blocks {

        public static final TagKey<Block> NEEDS_NORMAN_TOOL = createTag("needs_norman_tool");
        public static final TagKey<Block> INCORRECT_FOR_NORMAN_TOOL = createTag("incorrect_for_norman_tool");

        public static final TagKey<Block> NEEDS_MAYAN_TOOL = createTag("needs_norman_tool");
        public static final TagKey<Block> INCORRECT_FOR_MAYAN_TOOL = createTag("incorrect_for_norman_tool");

        public static final TagKey<Block> NEEDS_BYZANTINE_TOOL = createTag("needs_norman_tool");
        public static final TagKey<Block> INCORRECT_FOR_BYZANTINE_TOOL = createTag("incorrect_for_norman_tool");

        public static final TagKey<Block> METAL_DETECTOR_VALUABLES = createTag("metal_detector_valuables");
        public static final TagKey<Block> LAVA_DETECTOR_VALUABLES = createTag("lava_detector_valuables");
        public static final TagKey<Block> WATER_DETECTOR_VALUABLES = createTag("water_detector_valuables");

        private static TagKey<Block> createTag(String name) {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID, name));
        }
    }

    public static class Items {
        private static TagKey<Item> createTag(String name) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID, name));
        }
    }

}
