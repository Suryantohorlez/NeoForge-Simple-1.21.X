package net.hioenurs.simplemod.datagen;

import net.hioenurs.simplemod.block.ModBlocks;
import net.hioenurs.simplemod.block.custom.ModBushTwoBlock;
import net.hioenurs.simplemod.block.custom.ModCropBlock;
import net.hioenurs.simplemod.item.ModItems;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    protected ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {

        dropSelf(ModBlocks.BISMUTH_BLOCK.get());
        dropSelf(ModBlocks.BISMUTH_STAIRS.get());
        add(ModBlocks.BISMUTH_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.BISMUTH_SLAB.get()));
        dropSelf(ModBlocks.BISMUTH_PRESSURE_PLATE.get());
        dropSelf(ModBlocks.BISMUTH_BUTTON.get());
        dropSelf(ModBlocks.BISMUTH_FENCE.get());
        dropSelf(ModBlocks.BISMUTH_FENCE_GATE.get());
        dropSelf(ModBlocks.BISMUTH_WALL.get());
        dropSelf(ModBlocks.BISMUTH_TRAPDOOR.get());
        add(ModBlocks.BISMUTH_DOOR.get(),
                block -> createDoorTable(ModBlocks.BISMUTH_DOOR.get()));
        dropSelf(ModBlocks.BISMUTH_LAMP.get());

        //Custom trees
        dropSelf(ModBlocks.MALUS_LOG.get());
        dropSelf(ModBlocks.MALUS_WOOD.get());
        dropSelf(ModBlocks.MALUS_STRIPPED_LOG.get());
        dropSelf(ModBlocks.MALUS_STRIPPED_WOOD.get());
        dropSelf(ModBlocks.RED_MALUS_LEAVES.get());
        dropSelf(ModBlocks.GREEN_MALUS_LEAVES.get());
        dropSelf(ModBlocks.YELLOW_MALUS_LEAVES.get());
        dropSelf(ModBlocks.HALF_MALUS_LEAVES.get());
        dropSelf(ModBlocks.CIDER_MALUS_LEAVES.get());
        dropSelf(ModBlocks.RED_MALUS_SAPLING.get());
        dropSelf(ModBlocks.GREEN_MALUS_SAPLING.get());
        dropSelf(ModBlocks.YELLOW_MALUS_SAPLING.get());
        dropSelf(ModBlocks.HALF_MALUS_SAPLING.get());
        dropSelf(ModBlocks.CIDER_MALUS_SAPLING.get());

        //millenaire
        dropSelf(ModBlocks.THATCH_BED.get());
        dropSelf(ModBlocks.CHARPOY_BED.get());
        dropSelf(ModBlocks.DIRT_PATH_BRICK.get());
        dropSelf(ModBlocks.DIRT_PATH_GRAVEL.get());
        dropSelf(ModBlocks.DIRT_PATH_GRAVEL_STONE.get());
        dropSelf(ModBlocks.DIRT_PATH_MILL_DIRT.get());
        dropSelf(ModBlocks.DIRT_PATH_SNOW.get());
        dropSelf(ModBlocks.DIRT_PATH_SANDSTONE.get());
        dropSelf(ModBlocks.DIRT_PATH_STONE.get());
        dropSelf(ModBlocks.DIRT_PATH_BRICK_SLAB.get());
        dropSelf(ModBlocks.DIRT_PATH_GRAVEL_SLAB.get());
        dropSelf(ModBlocks.DIRT_PATH_GRAVEL_STONE_SLAB.get());
        dropSelf(ModBlocks.DIRT_PATH_MILL_DIRT_SLAB.get());
        dropSelf(ModBlocks.DIRT_PATH_SNOW_SLAB.get());
        dropSelf(ModBlocks.DIRT_PATH_SANDSTONE_SLAB.get());
        dropSelf(ModBlocks.DIRT_PATH_STONE_SLAB.get());
        dropSelf(ModBlocks.GRAY_TILES.get());
        dropSelf(ModBlocks.GRAY_TILES_WALL.get());
        dropSelf(ModBlocks.GRAY_TILES_STAIRS.get());
        dropSelf(ModBlocks.GRAY_TILES_SLAB.get());
        dropSelf(ModBlocks.GREEN_TILES.get());
        dropSelf(ModBlocks.GREEN_TILES_WALL.get());
        dropSelf(ModBlocks.GREEN_TILES_STAIRS.get());
        dropSelf(ModBlocks.GREEN_TILES_SLAB.get());
        dropSelf(ModBlocks.BROWN_TILES.get());
        dropSelf(ModBlocks.BROWN_TILES_WALL.get());
        dropSelf(ModBlocks.BROWN_TILES_STAIRS.get());
        dropSelf(ModBlocks.BROWN_TILES_SLAB.get());
        dropSelf(ModBlocks.WAXED_WET_MUDBRICK.get());
        dropSelf(ModBlocks.WAXED_DRIED_MUDBRICK.get());
        dropSelf(ModBlocks.WAXED_DRYING_MUDBRICK.get());
        dropSelf(ModBlocks.WAXED_MUDBRICK.get());
        dropSelf(ModBlocks.MUDBRICK.get());
        dropSelf(ModBlocks.WET_MUDBRICK.get());
        dropSelf(ModBlocks.DRIED_MUDBRICK.get());
        dropSelf(ModBlocks.DRYING_MUDBRICK.get());
        add(ModBlocks.MUDBRICK_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.MUDBRICK_SLAB.get()));
        dropSelf(ModBlocks.MUDBRICK_STAIRS.get());
        dropSelf(ModBlocks.MUDBRICK_WALL.get());
        dropSelf(ModBlocks.WET_MUDBRICK.get());
        dropSelf(ModBlocks.PLAIN_TIMBER_FRAME.get());
        dropSelf(ModBlocks.TIMBER_FRAME_STAIRS.get());
        add(ModBlocks.TIMBER_FRAME_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.TIMBER_FRAME_SLAB.get()));
        dropSelf(ModBlocks.CROSS_TIMBER_FRAME.get());
        dropSelf(ModBlocks.THATCH.get());
        dropSelf(ModBlocks.THATCH_STAIRS.get());
        add(ModBlocks.THATCH_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.THATCH_SLAB.get()));
        dropSelf(ModBlocks.GOLD_ORNAMENT.get());
        dropSelf(ModBlocks.BYZANTINE_TILES.get());
        dropSelf(ModBlocks.BYZANTINE_TILES_STAIRS.get());
        add(ModBlocks.BYZANTINE_TILES_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.BYZANTINE_TILES_SLAB.get()));
        dropSelf(ModBlocks.BYZANTINE_MOSAIC.get());
        dropSelf(ModBlocks.BYZANTINE_FRESCO.get());
        dropSelf(ModBlocks.LIGHT_BLUE_CHISELED_CONCRETE.get());
        dropSelf(ModBlocks.LIGHT_BLUE_CONCRETE_BRICK.get());
        dropSelf(ModBlocks.LIGHT_BLUE_PAINTED_BRICK.get());
        dropSelf(ModBlocks.LIGHT_BLUE_PAINTED_WALL.get());
        dropSelf(ModBlocks.LIGHT_BLUE_PAINTED_STAIRS.get());
        dropSelf(ModBlocks.LIGHT_BLUE_DECORATED_BRICK.get());
        add(ModBlocks.LIGHT_BLUE_PAINTED_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.LIGHT_BLUE_PAINTED_SLAB.get()));
        dropSelf(ModBlocks.MILL_DIRT_WALL.get());
        dropSelf(ModBlocks.SILVER_PAINTED_BRICK.get());
        dropSelf(ModBlocks.SILVER_DECORATED_BRICK.get());
        dropSelf(ModBlocks.SILVER_PAINTED_STAIRS.get());
        dropSelf(ModBlocks.SILVER_PAINTED_WALL.get());
        add(ModBlocks.SILVER_PAINTED_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.SILVER_PAINTED_SLAB.get()));
        dropSelf(ModBlocks.RED_PAINTED_BRICK.get());
        dropSelf(ModBlocks.RED_DECORATED_BRICK.get());
        dropSelf(ModBlocks.RED_PAINTED_STAIRS.get());
        dropSelf(ModBlocks.RED_PAINTED_WALL.get());
        add(ModBlocks.RED_PAINTED_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.RED_PAINTED_SLAB.get()));
        dropSelf(ModBlocks.WHITE_PAINTED_BRICK.get());
        dropSelf(ModBlocks.WHITE_PAINTED_STAIRS.get());
        dropSelf(ModBlocks.WHITE_DECORATED_BRICK.get());
        dropSelf(ModBlocks.WHITE_PAINTED_WALL.get());
        add(ModBlocks.WHITE_PAINTED_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.WHITE_PAINTED_SLAB.get()));
        dropSelf(ModBlocks.CYAN_PAINTED_BRICK.get());
        dropSelf(ModBlocks.CYAN_PAINTED_STAIRS.get());
        dropSelf(ModBlocks.CYAN_PAINTED_WALL.get());
        dropSelf(ModBlocks.CYAN_DECORATED_BRICK.get());
        add(ModBlocks.CYAN_PAINTED_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.CYAN_PAINTED_SLAB.get()));
        dropSelf(ModBlocks.BLACK_PAINTED_BRICK.get());
        dropSelf(ModBlocks.BLACK_PAINTED_STAIRS.get());
        dropSelf(ModBlocks.BLACK_PAINTED_WALL.get());
        dropSelf(ModBlocks.BLACK_DECORATED_BRICK.get());
        add(ModBlocks.BLACK_PAINTED_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.BLACK_PAINTED_SLAB.get()));
        dropSelf(ModBlocks.YELLOW_PAINTED_BRICK.get());
        dropSelf(ModBlocks.YELLOW_PAINTED_STAIRS.get());
        dropSelf(ModBlocks.YELLOW_PAINTED_WALL.get());
        dropSelf(ModBlocks.YELLOW_DECORATED_BRICK.get());
        add(ModBlocks.YELLOW_PAINTED_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.YELLOW_PAINTED_SLAB.get()));
        dropSelf(ModBlocks.GREEN_PAINTED_BRICK.get());
        dropSelf(ModBlocks.GREEN_PAINTED_STAIRS.get());
        dropSelf(ModBlocks.GREEN_PAINTED_WALL.get());
        dropSelf(ModBlocks.GREEN_DECORATED_BRICK.get());
        add(ModBlocks.GREEN_PAINTED_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.GREEN_PAINTED_SLAB.get()));
        dropSelf(ModBlocks.GREEN_TILES.get());
        dropSelf(ModBlocks.GREEN_TILES_STAIRS.get());
        add(ModBlocks.GREEN_TILES_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.GREEN_TILES_SLAB.get()));
        dropSelf(ModBlocks.BROWN_PAINTED_BRICK.get());
        dropSelf(ModBlocks.BROWN_PAINTED_STAIRS.get());
        dropSelf(ModBlocks.BROWN_PAINTED_WALL.get());
        dropSelf(ModBlocks.BROWN_DECORATED_BRICK.get());
        add(ModBlocks.BROWN_PAINTED_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.BROWN_PAINTED_SLAB.get()));
        dropSelf(ModBlocks.BROWN_TILES.get());
        dropSelf(ModBlocks.BROWN_TILES_STAIRS.get());
        add(ModBlocks.BROWN_TILES_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.BROWN_TILES_SLAB.get()));
        dropSelf(ModBlocks.PINK_PAINTED_BRICK.get());
        dropSelf(ModBlocks.PINK_PAINTED_STAIRS.get());
        dropSelf(ModBlocks.PINK_PAINTED_WALL.get());
        dropSelf(ModBlocks.PINK_DECORATED_BRICK.get());
        add(ModBlocks.PINK_PAINTED_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.PINK_PAINTED_SLAB.get()));
        dropSelf(ModBlocks.GRAY_PAINTED_BRICK.get());
        dropSelf(ModBlocks.GRAY_PAINTED_STAIRS.get());
        dropSelf(ModBlocks.GRAY_PAINTED_WALL.get());
        dropSelf(ModBlocks.GRAY_DECORATED_BRICK.get());
        add(ModBlocks.GRAY_PAINTED_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.GRAY_PAINTED_SLAB.get()));
        dropSelf(ModBlocks.GRAY_TILES.get());
        dropSelf(ModBlocks.GRAY_TILES_STAIRS.get());
        add(ModBlocks.GRAY_TILES_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.GRAY_TILES_SLAB.get()));
        dropSelf(ModBlocks.BLUE_PAINTED_BRICK.get());
        dropSelf(ModBlocks.BLUE_PAINTED_STAIRS.get());
        dropSelf(ModBlocks.BLUE_PAINTED_WALL.get());
        dropSelf(ModBlocks.BLUE_DECORATED_BRICK.get());
        add(ModBlocks.BLUE_PAINTED_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.BLUE_PAINTED_SLAB.get()));
        dropSelf(ModBlocks.ORANGE_PAINTED_BRICK.get());
        dropSelf(ModBlocks.ORANGE_PAINTED_STAIRS.get());
        dropSelf(ModBlocks.ORANGE_PAINTED_WALL.get());
        dropSelf(ModBlocks.ORANGE_DECORATED_BRICK.get());
        add(ModBlocks.ORANGE_PAINTED_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.ORANGE_PAINTED_SLAB.get()));
        dropSelf(ModBlocks.PURPLE_PAINTED_BRICK.get());
        dropSelf(ModBlocks.PURPLE_PAINTED_STAIRS.get());
        dropSelf(ModBlocks.PURPLE_PAINTED_WALL.get());
        dropSelf(ModBlocks.PURPLE_DECORATED_BRICK.get());
        add(ModBlocks.PURPLE_PAINTED_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.PURPLE_PAINTED_SLAB.get()));
        dropSelf(ModBlocks.LIME_PAINTED_BRICK.get());
        dropSelf(ModBlocks.LIME_PAINTED_STAIRS.get());
        dropSelf(ModBlocks.LIME_PAINTED_WALL.get());
        dropSelf(ModBlocks.LIME_DECORATED_BRICK.get());
        add(ModBlocks.LIME_PAINTED_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.LIME_PAINTED_SLAB.get()));
        dropSelf(ModBlocks.MAGENTA_PAINTED_BRICK.get());
        dropSelf(ModBlocks.MAGENTA_PAINTED_STAIRS.get());
        dropSelf(ModBlocks.MAGENTA_PAINTED_WALL.get());
        dropSelf(ModBlocks.MAGENTA_DECORATED_BRICK.get());
        add(ModBlocks.MAGENTA_PAINTED_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.MAGENTA_PAINTED_SLAB.get()));
        dropSelf(ModBlocks.SMOOTH_MUDBRICK.get());
        dropSelf(ModBlocks.DECORATED_MUDBRICK.get());
        dropSelf(ModBlocks.ORNAMENTED_MUDBRICK.get());
        dropSelf(ModBlocks.CARVED_OCHRE_SANDSTONE.get());
        dropSelf(ModBlocks.CARVED_OCHRE_SANDSTONE_STAIRS.get());
        dropSelf(ModBlocks.CARVED_OCHRE_SANDSTONE_WALL.get());
        add(ModBlocks.CARVED_OCHRE_SANDSTONE_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.CARVED_OCHRE_SANDSTONE_SLAB.get()));
        dropSelf(ModBlocks.CARVED_SANDSTONE.get());
        dropSelf(ModBlocks.CARVED_SANDSTONE_STAIRS.get());
        dropSelf(ModBlocks.CARVED_SANDSTONE_WALL.get());
        add(ModBlocks.CARVED_SANDSTONE_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.CARVED_SANDSTONE_SLAB.get()));
        dropSelf(ModBlocks.CARVED_RED_SANDSTONE.get());
        dropSelf(ModBlocks.CARVED_RED_SANDSTONE_STAIRS.get());
        dropSelf(ModBlocks.CARVED_RED_SANDSTONE_WALL.get());
        add(ModBlocks.CARVED_RED_SANDSTONE_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.CARVED_RED_SANDSTONE_SLAB.get()));
        dropSelf(ModBlocks.BYZANTINE_STONE_TILES.get());
        dropSelf(ModBlocks.BYZANTINE_SANDSTONE_TILES.get());
        dropSelf(ModBlocks.BYZANTINE_STONE_TILES_ORNAMENT.get());
        dropSelf(ModBlocks.BYZANTINE_SANDSTONE_TILES_ORNAMENT.get());
        dropSelf(ModBlocks.ALCHEMIST_EXPLOSIVE.get());
        dropSelf(ModBlocks.SOD_ACACIA_PLANKS.get());
        dropSelf(ModBlocks.SOD_BIRCH_PLANKS.get());
        dropSelf(ModBlocks.SOD_DARK_OAK_PLANKS.get());
        dropSelf(ModBlocks.SOD_OAK_PLANKS.get());
        dropSelf(ModBlocks.SOD_JUNGLE_PLANKS.get());
        dropSelf(ModBlocks.SOD_SPRUCE_PLANKS.get());
        dropSelf(ModBlocks.SOD_MALUS_PLANKS.get());
        dropSelf(ModBlocks.SOD_CRIMSON_PLANKS.get());
        dropSelf(ModBlocks.SOD_WARPED_PLANKS.get());
        dropSelf(ModBlocks.SOD_BAMBOO_PLANKS.get());
        dropSelf(ModBlocks.SOD_MANGROVE_PLANKS.get());
        dropSelf(ModBlocks.ICE_BRICK.get());
        dropSelf(ModBlocks.SNOW_BRICK.get());
        dropSelf(ModBlocks.SNOW_WALL.get());
        dropSelf(ModBlocks.INUIT_CARVING.get());
        dropSelf(ModBlocks.INUIT_FIRE_PIT.get());
        dropSelf(ModBlocks.CARVED_INDIAN_WINDOW.get());
        dropSelf(ModBlocks.DARK_WOODEN_BARS.get());
        dropSelf(ModBlocks.WOODEN_BARS.get());
        dropSelf(ModBlocks.CARVED_INDIAN_FRAME.get());
        dropWhenSilkTouch(ModBlocks.PAPER_WALL.get());
        dropWhenSilkTouch(ModBlocks.WHITE_STAINED_GLASS_PANE_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.BLACK_STAINED_GLASS_PANE_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.BROWN_STAINED_GLASS_PANE_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.CYAN_STAINED_GLASS_PANE_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.GRAY_STAINED_GLASS_PANE_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.GREEN_STAINED_GLASS_PANE_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.LIGHT_BLUE_STAINED_GLASS_PANE_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.LIGHT_GRAY_STAINED_GLASS_PANE_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.LIME_STAINED_GLASS_PANE_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.MAGENTA_STAINED_GLASS_PANE_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.ORANGE_STAINED_GLASS_PANE_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.PINK_STAINED_GLASS_PANE_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.PURPLE_STAINED_GLASS_PANE_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.RED_STAINED_GLASS_PANE_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.BLUE_STAINED_GLASS_PANE_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.YELLOW_STAINED_GLASS_PANE_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.YELLOW_RED_STAINED_GLASS_PANE_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.RED_BLUE_SQUARE_STAINED_GLASS_PANE_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.ROSETTA_STAINED_GLASS_PANE_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.GREEN_BLUE_SQUARE_STAINED_GLASS_PANE_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.WHITE_STAINED_GLASS_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.BLACK_STAINED_GLASS_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.BROWN_STAINED_GLASS_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.CYAN_STAINED_GLASS_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.GRAY_STAINED_GLASS_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.GREEN_STAINED_GLASS_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.LIGHT_BLUE_STAINED_GLASS_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.LIGHT_GRAY_STAINED_GLASS_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.LIME_STAINED_GLASS_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.MAGENTA_STAINED_GLASS_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.ORANGE_STAINED_GLASS_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.PINK_STAINED_GLASS_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.PURPLE_STAINED_GLASS_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.BLUE_STAINED_GLASS_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.GREEN_BLUE_SQUARE_STAINED_GLASS_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.RED_STAINED_GLASS_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.YELLOW_STAINED_GLASS_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.YELLOW_RED_STAINED_GLASS_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.RED_BLUE_SQUARE_STAINED_GLASS_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_CENTER.get());
        dropWhenSilkTouch(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS.get());
        dropWhenSilkTouch(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_LEFT_BOTTOM_CORNER.get());
        dropWhenSilkTouch(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_LEFT_TOP_CORNER.get());
        dropWhenSilkTouch(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_LEFT.get());
        dropWhenSilkTouch(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_RIGHT_TOP_CORNER.get());
        dropWhenSilkTouch(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_RIGHT.get());
        dropWhenSilkTouch(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_RIGHT_BOTTOM_CORNER.get());
        dropWhenSilkTouch(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_TOP.get());
        dropWhenSilkTouch(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_BOTTOM.get());


        LootItemCondition.Builder riceCondition = checkCropLootTable((ModCropBlock) ModBlocks.MILLENAIRE_RICE_CROP.get(), 1);
        dropCrop(ModBlocks.MILLENAIRE_RICE_CROP.get(), ModItems.MILLENAIRE_RICE.get(), ModItems.MILLENAIRE_RICE.get(),
                riceCondition);

        LootItemCondition.Builder tumericCondition = checkCropLootTable((ModCropBlock) ModBlocks.TURMERIC_CROP.get(), 1);
        dropCrop(ModBlocks.TURMERIC_CROP.get(), ModItems.TURMERIC.get(), ModItems.TURMERIC.get(),
                tumericCondition);

        LootItemCondition.Builder maizeCondition = checkCropLootTable((ModCropBlock) ModBlocks.MAIZE_CROP.get(), 1);
        dropCrop(ModBlocks.MAIZE_CROP.get(), ModItems.MAIZE.get(), ModItems.MAIZE.get(),
                maizeCondition);

        LootItemCondition.Builder wineCondition = checkCropTwoBlockLootTable((ModBushTwoBlock) ModBlocks.WINE_CROP.get(), 1);
        dropCrop(ModBlocks.WINE_CROP.get(), ModItems.GRAPES.get(), ModItems.GRAPES.get(),
                wineCondition);


    }

    //helper methods
    protected LootTable.Builder createMultipleOreDrops(Block pblock, Item item, float minDrops, float maxDrops) {
        HolderLookup.RegistryLookup<Enchantment> registryLookup = this. registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(pblock, LootItem.lootTableItem(item)
                .apply(SetItemCountFunction.setCount(UniformGenerator.between(minDrops, maxDrops)))
                .apply(ApplyBonusCount.addOreBonusCount(registryLookup.getOrThrow(Enchantments.FORTUNE))));
    }


    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }

    // the crop method
    protected LootItemCondition.Builder checkCropLootTable(ModCropBlock block, int maxAge) {
        LootItemCondition.Builder lootItemConditionBuilder = LootItemBlockStatePropertyCondition.
                hasBlockStateProperties(block).setProperties(StatePropertiesPredicate.Builder.properties()
                        .hasProperty(block.getAgeProperty(), maxAge));

        return lootItemConditionBuilder;
    }

    protected LootItemCondition.Builder checkCropTwoBlockLootTable(ModBushTwoBlock block, int maxAge) {
        LootItemCondition.Builder lootItemConditionBuilder = LootItemBlockStatePropertyCondition.
                hasBlockStateProperties(block).setProperties(StatePropertiesPredicate.Builder.properties()
                        .hasProperty(block.getAgeProperty(), maxAge));

        return lootItemConditionBuilder;
    }

    protected void dropCrop(Block block, Item crop, Item seed, LootItemCondition.Builder loot) {
        this.add(block, this.createCropDrops(block, crop, seed, loot));
    }

}
