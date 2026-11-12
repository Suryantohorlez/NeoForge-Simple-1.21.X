package net.hioenurs.simplemod.item;

import net.hioenurs.simplemod.SimpleMod;
import net.hioenurs.simplemod.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SimpleMod.MODID);

    public static final Supplier<CreativeModeTab> METALS_TAB = CREATIVE_MODE_TAB.register("metals_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.BRONZE_INGOT.get()))
                    .title(Component.translatable("creativetab.simplemod.metals"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.ADAMANTIUM_INGOT);
                        output.accept(ModItems.RAW_ADAMANTIUM);
                        output.accept(ModItems.AZERITE_SHARD);
                        output.accept(ModItems.RAW_AZERITE);
                        output.accept(ModItems.BISMUTH_INGOT);
                        output.accept(ModItems.BISMUTH_NUGGET);
                        output.accept(ModItems.RAW_BISMUTH);
                        output.accept(ModItems.BRASS_INGOT);
                        output.accept(ModItems.BRASS_NUGGET);
                        output.accept(ModItems.BRONZE_INGOT);
                        output.accept(ModItems.BRONZE_NUGGET);
                        output.accept(ModItems.COPPER_NUGGET);
                        output.accept(ModItems.FEL_IRON_INGOT);
                        output.accept(ModItems.RAW_FEL_IRON);
                        output.accept(ModItems.KHAZAD_STEEL_INGOT);
                        output.accept(ModItems.MITHRIL_INGOT);
                        output.accept(ModItems.MITHRIL_NUGGET);
                        output.accept(ModItems.RAW_MITHRIL);
                        output.accept(ModItems.SHANOR_INGOT);
                        output.accept(ModItems.SILVER_INGOT);
                        output.accept(ModItems.RAW_SILVER);
                        output.accept(ModItems.STEEL_INGOT);
                        output.accept(ModItems.STEEL_NUGGET);
                        output.accept(ModItems.THORIUM_INGOT);
                        output.accept(ModItems.RAW_THORIUM);
                        output.accept(ModItems.TIN_INGOT);
                        output.accept(ModItems.TIN_NUGGET);
                        output.accept(ModItems.RAW_TIN);
                        output.accept(ModItems.ZINC_INGOT);
                        output.accept(ModItems.ZINC_NUGGET);
                        output.accept(ModItems.RAW_ZINC);
                        output.accept(ModBlocks.CHIMNEY_BLOCK);
                    })
                    .build());

    public static final Supplier<CreativeModeTab> MILLENAIRE_TAB = CREATIVE_MODE_TAB.register("millenaire_tab",
            () -> CreativeModeTab.builder()
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID, "metals_tab"))
                    .icon(() -> new ItemStack(ModBlocks.MUDBRICK.get()))
                    .title(Component.translatable("creativetab.simplemod.millenaire"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.AYRAN);
                        output.accept(ModItems.BALCHE);
                        output.accept(ModItems.BOUDIN);
                        output.accept(ModItems.CALVA);
                        output.accept(ModItems.CHICKEN_CURRY);
                        output.accept(ModItems.CACAUHAA);
                        output.accept(ModItems.CIDER_APPLE);
                        output.accept(ModItems.CIDER);
                        output.accept(ModItems.BEAR_MEAT_COOKED);
                        output.accept(ModItems.SEA_FOOD_COOKED);
                        output.accept(ModItems.WOLF_MEAT_COOKED);
                        output.accept(ModItems.MILLENAIRE_CHERRIES);
                        output.accept(ModItems.CHERRY_BLOSSOM);
                        output.accept(ModItems.DENIER);
                        output.accept(ModItems.DENIER_ARGENT);
                        output.accept(ModItems.DENIER_OR);
                        output.accept(ModItems.FETA);
                        output.accept(ModItems.HELVA);
                        output.accept(ModItems.IKAYAKI);
                        output.accept(ModItems.INUIT_BEAR_STEW);
                        output.accept(ModItems.INUIT_MEAT_STEW);
                        output.accept(ModItems.INUIT_POTATO_STEW);
                        output.accept(ModItems.LOKUM);
                        output.accept(ModItems.MASA);
                        output.accept(ModItems.OLIVE_OIL);
                        output.accept(ModItems.OLIVES);
                        output.accept(ModItems.PIDE);
                        output.accept(ModItems.PISTACHIOS);
                        output.accept(ModItems.PURSE);
                        output.accept(ModItems.RASGULLA);
                        output.accept(ModItems.RAW_BEAR_MEAT);
                        output.accept(ModItems.RAW_SEA_FOOD);
                        output.accept(ModItems.RAW_WOLF_MEAT);
                        output.accept(ModItems.SAKE);
                        output.accept(ModItems.SIKILPAH);
                        output.accept(ModItems.SOUVLAKI);
                        output.accept(ModItems.TRIPES);
                        output.accept(ModItems.UDON);
                        output.accept(ModItems.VEG_CURRY);
                        output.accept(ModItems.WAH);
                        output.accept(ModItems.WINE_BASIC);
                        output.accept(ModItems.WINE_FANCY);
                        output.accept(ModItems.YOGURT);

                        output.accept(ModItems.SUMMONING_WAND);

                        output.accept(ModItems.NORMAN_AXE);
                        output.accept(ModItems.NORMAN_HOE);
                        output.accept(ModItems.NORMAN_PICKAXE);
                        output.accept(ModItems.NORMAN_SHOVEL);
                        output.accept(ModItems.NORMAN_SWORD);
                        output.accept(ModItems.MAYAN_AXE);
                        output.accept(ModItems.MAYAN_HOE);
                        output.accept(ModItems.MAYAN_PICKAXE);
                        output.accept(ModItems.MAYAN_SHOVEL);
                        output.accept(ModItems.MAYAN_MACE);
                        output.accept(ModItems.BYZANTINE_AXE);
                        output.accept(ModItems.BYZANTINE_HOE);
                        output.accept(ModItems.BYZANTINE_PICKAXE);
                        output.accept(ModItems.BYZANTINE_SHOVEL);
                        output.accept(ModItems.BYZANTINE_MACE);
                        output.accept(ModItems.SELJUK_SCIMITAR);
                        output.accept(ModItems.TACHI_SWORD);
                        output.accept(ModItems.INUIT_BOW);
                        output.accept(ModItems.SELJUK_BOW);
                        output.accept(ModItems.YUMI_BOW);
                        output.accept(ModItems.NORMAN_HELMET);
                        output.accept(ModItems.NORMAN_CHESTPLATE);
                        output.accept(ModItems.NORMAN_LEGGINGS);
                        output.accept(ModItems.NORMAN_BOOTS);
                        output.accept(ModItems.BYZANTINE_HELMET);
                        output.accept(ModItems.BYZANTINE_CHESTPLATE);
                        output.accept(ModItems.BYZANTINE_LEGGINGS);
                        output.accept(ModItems.BYZANTINE_BOOTS);
                        output.accept(ModItems.JAPANESE_BLUE_HELMET);
                        output.accept(ModItems.JAPANESE_BLUE_CHESTPLATE);
                        output.accept(ModItems.JAPANESE_BLUE_LEGGINGS);
                        output.accept(ModItems.JAPANESE_BLUE_BOOTS);
                        output.accept(ModItems.JAPANESE_RED_HELMET);
                        output.accept(ModItems.JAPANESE_RED_CHESTPLATE);
                        output.accept(ModItems.JAPANESE_RED_LEGGINGS);
                        output.accept(ModItems.JAPANESE_RED_BOOTS);
                        output.accept(ModItems.JAPANESE_GUARD_HELMET);
                        output.accept(ModItems.JAPANESE_GUARD_CHESTPLATE);
                        output.accept(ModItems.JAPANESE_GUARD_LEGGINGS);
                        output.accept(ModItems.JAPANESE_GUARD_BOOTS);
                        output.accept(ModItems.INUIT_FUR_HELMET);
                        output.accept(ModItems.INUIT_FUR_CHESTPLATE);
                        output.accept(ModItems.INUIT_FUR_LEGGINGS);
                        output.accept(ModItems.INUIT_FUR_BOOTS);
                        output.accept(ModItems.SELJUK_HELMET);
                        output.accept(ModItems.SELJUK_CHESTPLATE);
                        output.accept(ModItems.SELJUK_LEGGINGS);
                        output.accept(ModItems.SELJUK_BOOTS);
                        output.accept(ModItems.SELJUK_TURBAN);
                        output.accept(ModItems.MAYAN_QUEST_CROWN);

                        output.accept(ModItems.GRAPES);
                        output.accept(ModItems.MAIZE);
                        output.accept(ModItems.MILLENAIRE_RICE);
                        output.accept(ModItems.TURMERIC);

                        output.accept(ModItems.BRICK_MOULD);





                        output.accept(ModBlocks.MUDBRICK);
                        output.accept(ModBlocks.MUDBRICK_STAIRS);
                        output.accept(ModBlocks.MUDBRICK_SLAB);
                        output.accept(ModBlocks.MUDBRICK_WALL);

                        output.accept(ModBlocks.ALCHEMIST_EXPLOSIVE);

                        output.accept(ModBlocks.PLAIN_TIMBER_FRAME);
                        output.accept(ModBlocks.TIMBER_FRAME_STAIRS);
                        output.accept(ModBlocks.TIMBER_FRAME_SLAB);

                        output.accept(ModBlocks.CROSS_TIMBER_FRAME);

                        output.accept(ModBlocks.THATCH);
                        output.accept(ModBlocks.THATCH_STAIRS);
                        output.accept(ModBlocks.THATCH_SLAB);

                        output.accept(ModBlocks.GOLD_ORNAMENT);
                        output.accept(ModBlocks.BYZANTINE_FRESCO);
                        output.accept(ModBlocks.BYZANTINE_MOSAIC);
                        output.accept(ModBlocks.LIGHT_BLUE_CHISELED_CONCRETE);
                        output.accept(ModBlocks.LIGHT_BLUE_CONCRETE_BRICK);
                        output.accept(ModBlocks.MILL_DIRT_WALL);
                        output.accept(ModBlocks.SILVER_PAINTED_BRICK);
                        output.accept(ModBlocks.RED_PAINTED_BRICK);
                        output.accept(ModBlocks.WET_MUDBRICK);
                        output.accept(ModBlocks.DRYING_MUDBRICK);
                        output.accept(ModBlocks.DRIED_MUDBRICK);
                        output.accept(ModBlocks.WAXED_WET_MUDBRICK);
                        output.accept(ModBlocks.WAXED_DRYING_MUDBRICK);
                        output.accept(ModBlocks.WAXED_DRIED_MUDBRICK);
                        output.accept(ModBlocks.WAXED_MUDBRICK);
                        output.accept(ModBlocks.WHITE_PAINTED_BRICK);
                        output.accept(ModBlocks.YELLOW_PAINTED_BRICK);
                        output.accept(ModBlocks.CYAN_PAINTED_BRICK);
                        output.accept(ModBlocks.BLACK_PAINTED_BRICK);
                        output.accept(ModBlocks.GREEN_PAINTED_BRICK);
                        output.accept(ModBlocks.BROWN_PAINTED_BRICK);
                        output.accept(ModBlocks.LIGHT_BLUE_PAINTED_BRICK);
                        output.accept(ModBlocks.PINK_PAINTED_BRICK);
                        output.accept(ModBlocks.GRAY_PAINTED_BRICK);
                        output.accept(ModBlocks.BLUE_PAINTED_BRICK);
                        output.accept(ModBlocks.ORANGE_PAINTED_BRICK);
                        output.accept(ModBlocks.LIME_PAINTED_BRICK);
                        output.accept(ModBlocks.PURPLE_PAINTED_BRICK);
                        output.accept(ModBlocks.MAGENTA_PAINTED_BRICK);

                        output.accept(ModBlocks.BLACK_DECORATED_BRICK);
                        output.accept(ModBlocks.BLUE_DECORATED_BRICK);
                        output.accept(ModBlocks.BROWN_DECORATED_BRICK);
                        output.accept(ModBlocks.CYAN_DECORATED_BRICK);
                        output.accept(ModBlocks.GRAY_DECORATED_BRICK);
                        output.accept(ModBlocks.GREEN_DECORATED_BRICK);
                        output.accept(ModBlocks.LIGHT_BLUE_DECORATED_BRICK);
                        output.accept(ModBlocks.LIME_DECORATED_BRICK);
                        output.accept(ModBlocks.MAGENTA_DECORATED_BRICK);
                        output.accept(ModBlocks.ORANGE_DECORATED_BRICK);
                        output.accept(ModBlocks.PINK_DECORATED_BRICK);
                        output.accept(ModBlocks.PURPLE_DECORATED_BRICK);
                        output.accept(ModBlocks.RED_DECORATED_BRICK);
                        output.accept(ModBlocks.SILVER_DECORATED_BRICK);
                        output.accept(ModBlocks.WHITE_DECORATED_BRICK);
                        output.accept(ModBlocks.YELLOW_DECORATED_BRICK);

                        output.accept(ModBlocks.BLACK_PAINTED_STAIRS);
                        output.accept(ModBlocks.BLUE_PAINTED_STAIRS);
                        output.accept(ModBlocks.BROWN_PAINTED_STAIRS);
                        output.accept(ModBlocks.CYAN_PAINTED_STAIRS);
                        output.accept(ModBlocks.GRAY_PAINTED_STAIRS);
                        output.accept(ModBlocks.GREEN_PAINTED_STAIRS);
                        output.accept(ModBlocks.LIGHT_BLUE_PAINTED_STAIRS);
                        output.accept(ModBlocks.LIME_PAINTED_STAIRS);
                        output.accept(ModBlocks.MAGENTA_PAINTED_STAIRS);
                        output.accept(ModBlocks.ORANGE_PAINTED_STAIRS);
                        output.accept(ModBlocks.PINK_PAINTED_STAIRS);
                        output.accept(ModBlocks.PURPLE_PAINTED_STAIRS);
                        output.accept(ModBlocks.RED_PAINTED_STAIRS);
                        output.accept(ModBlocks.SILVER_PAINTED_STAIRS);
                        output.accept(ModBlocks.WHITE_PAINTED_STAIRS);
                        output.accept(ModBlocks.YELLOW_PAINTED_STAIRS);

                        output.accept(ModBlocks.BLACK_PAINTED_SLAB);
                        output.accept(ModBlocks.BLUE_PAINTED_SLAB);
                        output.accept(ModBlocks.BROWN_PAINTED_SLAB);
                        output.accept(ModBlocks.CYAN_PAINTED_SLAB);
                        output.accept(ModBlocks.GRAY_PAINTED_SLAB);
                        output.accept(ModBlocks.GREEN_PAINTED_SLAB);
                        output.accept(ModBlocks.LIGHT_BLUE_PAINTED_SLAB);
                        output.accept(ModBlocks.LIME_PAINTED_SLAB);
                        output.accept(ModBlocks.MAGENTA_PAINTED_SLAB);
                        output.accept(ModBlocks.ORANGE_PAINTED_SLAB);
                        output.accept(ModBlocks.PINK_PAINTED_SLAB);
                        output.accept(ModBlocks.PURPLE_PAINTED_SLAB);
                        output.accept(ModBlocks.RED_PAINTED_SLAB);
                        output.accept(ModBlocks.SILVER_PAINTED_SLAB);
                        output.accept(ModBlocks.WHITE_PAINTED_SLAB);
                        output.accept(ModBlocks.YELLOW_PAINTED_SLAB);

                        output.accept(ModBlocks.BLACK_PAINTED_WALL);
                        output.accept(ModBlocks.BLUE_PAINTED_WALL);
                        output.accept(ModBlocks.BROWN_PAINTED_WALL);
                        output.accept(ModBlocks.CYAN_PAINTED_WALL);
                        output.accept(ModBlocks.GRAY_PAINTED_WALL);
                        output.accept(ModBlocks.GREEN_PAINTED_WALL);
                        output.accept(ModBlocks.LIGHT_BLUE_PAINTED_WALL);
                        output.accept(ModBlocks.LIME_PAINTED_WALL);
                        output.accept(ModBlocks.MAGENTA_PAINTED_WALL);
                        output.accept(ModBlocks.ORANGE_PAINTED_WALL);
                        output.accept(ModBlocks.PINK_PAINTED_WALL);
                        output.accept(ModBlocks.PURPLE_PAINTED_WALL);
                        output.accept(ModBlocks.RED_PAINTED_WALL);
                        output.accept(ModBlocks.SILVER_PAINTED_WALL);
                        output.accept(ModBlocks.WHITE_PAINTED_WALL);
                        output.accept(ModBlocks.YELLOW_PAINTED_WALL);


                        output.accept(ModBlocks.SMOOTH_MUDBRICK);
                        output.accept(ModBlocks.DECORATED_MUDBRICK);
                        output.accept(ModBlocks.ORNAMENTED_MUDBRICK);
                        output.accept(ModBlocks.ICE_BRICK);
                        output.accept(ModBlocks.SNOW_BRICK);
                        output.accept(ModBlocks.SNOW_WALL);

                        output.accept(ModBlocks.SOD_ACACIA_PLANKS);
                        output.accept(ModBlocks.SOD_BAMBOO_PLANKS);
                        output.accept(ModBlocks.SOD_BIRCH_PLANKS);
                        output.accept(ModBlocks.SOD_CRIMSON_PLANKS);
                        output.accept(ModBlocks.SOD_DARK_OAK_PLANKS);
                        output.accept(ModBlocks.SOD_JUNGLE_PLANKS);
                        output.accept(ModBlocks.SOD_MALUS_PLANKS);
                        output.accept(ModBlocks.SOD_MANGROVE_PLANKS);
                        output.accept(ModBlocks.SOD_OAK_PLANKS);
                        output.accept(ModBlocks.SOD_SPRUCE_PLANKS);
                        output.accept(ModBlocks.SOD_WARPED_PLANKS);

                        output.accept(ModBlocks.GRAY_TILES);
                        output.accept(ModBlocks.GRAY_TILES_SLAB);
                        output.accept(ModBlocks.GRAY_TILES_STAIRS);
                        output.accept(ModBlocks.GRAY_TILES_WALL);
                        output.accept(ModBlocks.GREEN_TILES);
                        output.accept(ModBlocks.GREEN_TILES_SLAB);
                        output.accept(ModBlocks.GREEN_TILES_STAIRS);
                        output.accept(ModBlocks.GREEN_TILES_WALL);
                        output.accept(ModBlocks.BROWN_TILES);
                        output.accept(ModBlocks.BROWN_TILES_SLAB);
                        output.accept(ModBlocks.BROWN_TILES_STAIRS);
                        output.accept(ModBlocks.BROWN_TILES_WALL);

                        output.accept(ModBlocks.CARVED_SANDSTONE);
                        output.accept(ModBlocks.CARVED_SANDSTONE_STAIRS);
                        output.accept(ModBlocks.CARVED_SANDSTONE_SLAB);
                        output.accept(ModBlocks.CARVED_SANDSTONE_WALL);
                        output.accept(ModBlocks.CARVED_RED_SANDSTONE);
                        output.accept(ModBlocks.CARVED_RED_SANDSTONE_STAIRS);
                        output.accept(ModBlocks.CARVED_RED_SANDSTONE_SLAB);
                        output.accept(ModBlocks.CARVED_RED_SANDSTONE_WALL);
                        output.accept(ModBlocks.CARVED_OCHRE_SANDSTONE);
                        output.accept(ModBlocks.CARVED_OCHRE_SANDSTONE_STAIRS);
                        output.accept(ModBlocks.CARVED_OCHRE_SANDSTONE_SLAB);
                        output.accept(ModBlocks.CARVED_OCHRE_SANDSTONE_WALL);

                        output.accept(ModBlocks.DIRT_PATH_BRICK);
                        output.accept(ModBlocks.DIRT_PATH_GRAVEL);
                        output.accept(ModBlocks.DIRT_PATH_GRAVEL_STONE);
                        output.accept(ModBlocks.DIRT_PATH_MILL_DIRT);
                        output.accept(ModBlocks.DIRT_PATH_SNOW);
                        output.accept(ModBlocks.DIRT_PATH_SANDSTONE);
                        output.accept(ModBlocks.DIRT_PATH_STONE);

                        output.accept(ModBlocks.DIRT_PATH_BRICK_SLAB);
                        output.accept(ModBlocks.DIRT_PATH_GRAVEL_SLAB);
                        output.accept(ModBlocks.DIRT_PATH_GRAVEL_STONE_SLAB);
                        output.accept(ModBlocks.DIRT_PATH_MILL_DIRT_SLAB);
                        output.accept(ModBlocks.DIRT_PATH_SNOW_SLAB);
                        output.accept(ModBlocks.DIRT_PATH_SANDSTONE_SLAB);
                        output.accept(ModBlocks.DIRT_PATH_STONE_SLAB);

                        output.accept(ModBlocks.BYZANTINE_TILES);
                        output.accept(ModBlocks.BYZANTINE_STONE_TILES);
                        output.accept(ModBlocks.BYZANTINE_SANDSTONE_TILES);
                        output.accept(ModBlocks.BYZANTINE_STONE_TILES_ORNAMENT);
                        output.accept(ModBlocks.BYZANTINE_SANDSTONE_TILES_ORNAMENT);
                        output.accept(ModBlocks.BYZANTINE_TILES_STAIRS);
                        output.accept(ModBlocks.BYZANTINE_TILES_SLAB);

                        output.accept(ModBlocks.BLUE_STAINED_GLASS_WINDOWS);
                        output.accept(ModBlocks.BLUE_STAINED_GLASS_PANE_WINDOWS);
                        output.accept(ModBlocks.BLACK_STAINED_GLASS_WINDOWS);
                        output.accept(ModBlocks.BLACK_STAINED_GLASS_PANE_WINDOWS);
                        output.accept(ModBlocks.BROWN_STAINED_GLASS_WINDOWS);
                        output.accept(ModBlocks.BROWN_STAINED_GLASS_PANE_WINDOWS);
                        output.accept(ModBlocks.CYAN_STAINED_GLASS_WINDOWS);
                        output.accept(ModBlocks.CYAN_STAINED_GLASS_PANE_WINDOWS);
                        output.accept(ModBlocks.GRAY_STAINED_GLASS_WINDOWS);
                        output.accept(ModBlocks.GRAY_STAINED_GLASS_PANE_WINDOWS);
                        output.accept(ModBlocks.GREEN_STAINED_GLASS_WINDOWS);
                        output.accept(ModBlocks.GREEN_STAINED_GLASS_PANE_WINDOWS);
                        output.accept(ModBlocks.LIGHT_BLUE_STAINED_GLASS_WINDOWS);
                        output.accept(ModBlocks.LIGHT_BLUE_STAINED_GLASS_PANE_WINDOWS);
                        output.accept(ModBlocks.LIGHT_GRAY_STAINED_GLASS_WINDOWS);
                        output.accept(ModBlocks.LIGHT_GRAY_STAINED_GLASS_PANE_WINDOWS);
                        output.accept(ModBlocks.LIME_STAINED_GLASS_WINDOWS);
                        output.accept(ModBlocks.LIME_STAINED_GLASS_PANE_WINDOWS);
                        output.accept(ModBlocks.MAGENTA_STAINED_GLASS_WINDOWS);
                        output.accept(ModBlocks.MAGENTA_STAINED_GLASS_PANE_WINDOWS);
                        output.accept(ModBlocks.ORANGE_STAINED_GLASS_WINDOWS);
                        output.accept(ModBlocks.ORANGE_STAINED_GLASS_PANE_WINDOWS);
                        output.accept(ModBlocks.PINK_STAINED_GLASS_WINDOWS);
                        output.accept(ModBlocks.PINK_STAINED_GLASS_PANE_WINDOWS);
                        output.accept(ModBlocks.PURPLE_STAINED_GLASS_WINDOWS);
                        output.accept(ModBlocks.PURPLE_STAINED_GLASS_PANE_WINDOWS);
                        output.accept(ModBlocks.GREEN_BLUE_SQUARE_STAINED_GLASS_WINDOWS);
                        output.accept(ModBlocks.GREEN_BLUE_SQUARE_STAINED_GLASS_PANE_WINDOWS);
                        output.accept(ModBlocks.RED_STAINED_GLASS_WINDOWS);
                        output.accept(ModBlocks.RED_STAINED_GLASS_PANE_WINDOWS);
                        output.accept(ModBlocks.WHITE_STAINED_GLASS_WINDOWS);
                        output.accept(ModBlocks.WHITE_STAINED_GLASS_PANE_WINDOWS);
                        output.accept(ModBlocks.YELLOW_STAINED_GLASS_WINDOWS);
                        output.accept(ModBlocks.YELLOW_STAINED_GLASS_PANE_WINDOWS);
                        output.accept(ModBlocks.YELLOW_RED_STAINED_GLASS_WINDOWS);
                        output.accept(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_CENTER);
                        output.accept(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_LEFT_BOTTOM_CORNER);
                        output.accept(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_LEFT_TOP_CORNER);
                        output.accept(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_LEFT);
                        output.accept(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_RIGHT_BOTTOM_CORNER);
                        output.accept(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_RIGHT_TOP_CORNER);
                        output.accept(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_RIGHT);
                        output.accept(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_BOTTOM);
                        output.accept(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_TOP);
                        output.accept(ModBlocks.ROSETTA_STAINED_GLASS_PANE_WINDOWS);
                        output.accept(ModBlocks.YELLOW_RED_STAINED_GLASS_PANE_WINDOWS);
                        output.accept(ModBlocks.RED_BLUE_SQUARE_STAINED_GLASS_WINDOWS);
                        output.accept(ModBlocks.RED_BLUE_SQUARE_STAINED_GLASS_PANE_WINDOWS);

                        output.accept(ModBlocks.WOODEN_BARS);
                        output.accept(ModBlocks.DARK_WOODEN_BARS);
                        output.accept(ModBlocks.CARVED_INDIAN_WINDOW);
                        //output.accept(ModBlocks.CARVED_INDIAN_FRAME);
                        output.accept(ModBlocks.PAPER_WALL);

                        output.accept(ModItems.THATCH_BED_ITEM);
                        output.accept(ModItems.CHARPOY_BED_ITEM);

                        output.accept(ModBlocks.INUIT_CARVING);
                        output.accept(ModBlocks.INUIT_FIRE_PIT);
                        output.accept(ModBlocks.SHOUT);
                       // output.accept(ModBlocks.PANEL);
                    })
                    .build());

    public static final Supplier<CreativeModeTab> MILLENAIRE_BUILDING_TAB = CREATIVE_MODE_TAB.register("millenaire_building_tab",
            () -> CreativeModeTab.builder()
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID, "millenaire_tab"))
                    .icon(() -> new ItemStack(ModItems.DENIER_OR.get()))
                    .title(Component.translatable("creativetab.simplemod.millenaire_building"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.MOCK_PANEL);
                        output.accept(ModBlocks.MOCK_BLOCK_MAIN_CHEST);
                        output.accept(ModBlocks.MOCK_LOCKED_CHEST);
                        output.accept(Blocks.RED_BANNER);
                        output.accept(Blocks.BLACK_BANNER);
                        output.accept(ModBlocks.MOCK_PATH_POS);
                        output.accept(ModBlocks.MOCK_CRAFT_POS);
                        output.accept(ModBlocks.MOCK_DEFEND_POS);
                        output.accept(ModBlocks.MOCK_DRY_POS);
                        output.accept(ModBlocks.MOCK_FISH_POS);
                        output.accept(ModBlocks.MOCK_HEAL_POS);
                        output.accept(ModBlocks.MOCK_LEISURE_POS);
                        output.accept(ModBlocks.MOCK_SHELTER_POS);
                        output.accept(ModBlocks.MOCK_SLEEP_POS);
                        output.accept(ModBlocks.MOCK_STALL_POS);
                        output.accept(ModBlocks.MOCK_TRADE_POS);


                    })
                    .build());

    public static final Supplier<CreativeModeTab> DECO_BLOCKS_TAB = CREATIVE_MODE_TAB.register("deco_blocks_tab",
            () -> CreativeModeTab.builder()
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID, "millenaire_building_tab"))
                    .icon(() -> new ItemStack(ModBlocks.BISMUTH_BLOCK.get()))
                    .title(Component.translatable("creativetab.simplemod.deco_blocks"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.BISMUTH_BLOCK);
                        output.accept(ModBlocks.BISMUTH_BUTTON);
                        output.accept(ModBlocks.BISMUTH_DOOR);
                        output.accept(ModBlocks.BISMUTH_FENCE);
                        output.accept(ModBlocks.BISMUTH_FENCE_GATE);
                        output.accept(ModBlocks.BISMUTH_PRESSURE_PLATE);
                        output.accept(ModBlocks.BISMUTH_SLAB);
                        output.accept(ModBlocks.BISMUTH_STAIRS);
                        output.accept(ModBlocks.BISMUTH_TRAPDOOR);
                        output.accept(ModBlocks.BISMUTH_WALL);
                        output.accept(ModBlocks.BISMUTH_LAMP);
                        output.accept(ModBlocks.RED_MALUS_LEAVES);
                        output.accept(ModBlocks.GREEN_MALUS_LEAVES);
                        output.accept(ModBlocks.YELLOW_MALUS_LEAVES);
                        output.accept(ModBlocks.HALF_MALUS_LEAVES);
                        output.accept(ModBlocks.CIDER_MALUS_LEAVES);
                        output.accept(ModBlocks.MALUS_LOG);
                        output.accept(ModBlocks.MALUS_WOOD);
                        output.accept(ModBlocks.MALUS_STRIPPED_LOG);
                        output.accept(ModBlocks.MALUS_STRIPPED_WOOD);
                        output.accept(ModBlocks.RED_MALUS_SAPLING);
                        output.accept(ModBlocks.GREEN_MALUS_SAPLING);
                        output.accept(ModBlocks.YELLOW_MALUS_SAPLING);
                        output.accept(ModBlocks.HALF_MALUS_SAPLING);
                        output.accept(ModBlocks.CIDER_MALUS_SAPLING);

                        output.accept(ModItems.BEAVER_SPAWN_EGG);

                    })
                    .build());

    public static final Supplier<CreativeModeTab> STARDEW_VALLEY_TAB = CREATIVE_MODE_TAB.register("stardew_valley_tab",
            () -> CreativeModeTab.builder()
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID, "deco_blocks_tab"))
                    .icon(() -> new ItemStack(ModItems.GARLIC.get()))
                    .title(Component.translatable("creativetab.simplemod.stardew_valley"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.GARLIC);
                        output.accept(ModItems.CAULIFLOWER);
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
