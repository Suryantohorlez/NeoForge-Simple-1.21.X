package net.hioenurs.simplemod.item;

import net.hioenurs.simplemod.SimpleMod;
import net.hioenurs.simplemod.block.ModBlocks;
import net.hioenurs.simplemod.entity.ModEntities;
import net.hioenurs.simplemod.item.custom.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.food.Foods;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(SimpleMod.MODID);

    //bismuth
    public static final DeferredItem<Item> BISMUTH_INGOT = ITEMS.register("bismuth_ingot",
            () -> new Item( new Item.Properties()));
    public static final DeferredItem<Item> BISMUTH_NUGGET = ITEMS.register("bismuth_nugget",
            () -> new Item( new Item.Properties()));
    public static final DeferredItem<Item> RAW_BISMUTH = ITEMS.register("raw_bismuth",
            () -> new Item( new Item.Properties()));
    //mithril
    public static final DeferredItem<Item> MITHRIL_INGOT = ITEMS.register("mithril_ingot",
            () -> new Item( new Item.Properties()));
    public static final DeferredItem<Item> MITHRIL_NUGGET = ITEMS.register("mithril_nugget",
            () -> new Item( new Item.Properties()));
    public static final DeferredItem<Item> RAW_MITHRIL = ITEMS.register("raw_mithril",
            () -> new Item( new Item.Properties()));
    //tin
    public static final DeferredItem<Item> TIN_INGOT = ITEMS.register("tin_ingot",
            () -> new Item( new Item.Properties()));
    public static final DeferredItem<Item> TIN_NUGGET = ITEMS.register("tin_nugget",
            () -> new Item( new Item.Properties()));
    public static final DeferredItem<Item> RAW_TIN = ITEMS.register("raw_tin",
            () -> new Item( new Item.Properties()));
    //zinc
    public static final DeferredItem<Item> ZINC_INGOT = ITEMS.register("zinc_ingot",
            () -> new Item( new Item.Properties()));
    public static final DeferredItem<Item> ZINC_NUGGET = ITEMS.register("zinc_nugget",
            () -> new Item( new Item.Properties()));
    public static final DeferredItem<Item> RAW_ZINC = ITEMS.register("raw_zinc",
            () -> new Item( new Item.Properties()));
    //bronze
    public static final DeferredItem<Item> BRONZE_INGOT = ITEMS.register("bronze_ingot",
            () -> new Item( new Item.Properties()));
    public static final DeferredItem<Item> BRONZE_NUGGET = ITEMS.register("bronze_nugget",
            () -> new Item( new Item.Properties()));
    //brass
    public static final DeferredItem<Item> BRASS_INGOT = ITEMS.register("brass_ingot",
            () -> new Item( new Item.Properties()));
    public static final DeferredItem<Item> BRASS_NUGGET = ITEMS.register("brass_nugget",
            () -> new Item( new Item.Properties()));
    //steel
    public static final DeferredItem<Item> STEEL_INGOT = ITEMS.register("steel_ingot",
            () -> new Item( new Item.Properties()));
    public static final DeferredItem<Item> STEEL_NUGGET = ITEMS.register("steel_nugget",
            () -> new Item( new Item.Properties()));
    //silver
    public static final DeferredItem<Item> SILVER_INGOT = ITEMS.register("silver_ingot",
            () -> new Item( new Item.Properties()));
    public static final DeferredItem<Item> RAW_SILVER = ITEMS.register("raw_silver",
            () -> new Item( new Item.Properties()));
    //fell iron
    public static final DeferredItem<Item> FEL_IRON_INGOT = ITEMS.register("fel_iron_ingot",
            () -> new Item( new Item.Properties()));
    public static final DeferredItem<Item> RAW_FEL_IRON = ITEMS.register("raw_fel_iron",
            () -> new Item( new Item.Properties()));
    //thorium
    public static final DeferredItem<Item> THORIUM_INGOT = ITEMS.register("thorium_ingot",
            () -> new Item( new Item.Properties()));
    public static final DeferredItem<Item> RAW_THORIUM = ITEMS.register("raw_thorium",
            () -> new Item( new Item.Properties()));
    //adamantium
    public static final DeferredItem<Item> ADAMANTIUM_INGOT = ITEMS.register("adamantium_ingot",
            () -> new Item( new Item.Properties()));
    public static final DeferredItem<Item> RAW_ADAMANTIUM = ITEMS.register("raw_adamantium",
            () -> new Item( new Item.Properties()));
    //copper
    public static final DeferredItem<Item> COPPER_NUGGET = ITEMS.register("copper_nugget",
            () -> new Item( new Item.Properties()));
    //shanor
    public static final DeferredItem<Item> SHANOR_INGOT = ITEMS.register("shanor_ingot",
            () -> new Item( new Item.Properties()));
    //khazad
    public static final DeferredItem<Item> KHAZAD_STEEL_INGOT = ITEMS.register("khazad_steel_ingot",
            () -> new Item( new Item.Properties()));
    //Custom tools
    public static final DeferredItem<Item> CHISEL = ITEMS.register("chisel",
            () -> new ChiselItem(new Item.Properties().durability(32)));
    public static final DeferredItem<Item> METAL_DETECTOR = ITEMS.register("metal_detector",
            () -> new MetalDetectorItem(new Item.Properties().durability(32), 1));
    public static final DeferredItem<Item> LAVA_DETECTOR = ITEMS.register("lava_detector",
            () -> new MetalDetectorItem(new Item.Properties().durability(32), 2));
    public static final DeferredItem<Item> WATER_DETECTOR = ITEMS.register("water_detector",
            () -> new MetalDetectorItem(new Item.Properties().durability(32), 3));
    public static final DeferredItem<Item> HEARTH_STONE = ITEMS.register("hearth_stone",
            () -> new HearthStoneItem(new Item.Properties(), ModBlocks.BISMUTH_BLOCK.get()));
    public static final DeferredItem<Item> PAINT_BRUSH = ITEMS.register("paint_brush",
            () -> new BiomeChangeItem(new Item.Properties().durability(32)));
    public static final DeferredItem<Item> STONE_HAMMER = ITEMS.register("stone_hammer",
            () -> new BridgeBuildItem(new Item.Properties().durability(32)));
    public static final DeferredItem<Item> STRUCTURE_BUILDER = ITEMS.register("structure_builder",
            () -> new StructureBuilderItem(new Item.Properties().durability(32)));

    //Custom fruits
    public static final DeferredItem<Item> GREEN_APPLE = ITEMS.register("green_apple",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));
    public static final DeferredItem<Item> YELLOW_APPLE = ITEMS.register("yellow_apple",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));
    public static final DeferredItem<Item> HALF_APPLE = ITEMS.register("half_apple",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));


    //Fuel
    public static final DeferredItem<Item> AZERITE_SHARD = ITEMS.register("azerite_shard",
            () -> new FuelItem(new Item.Properties(), 8000));
    public static final DeferredItem<Item> RAW_AZERITE = ITEMS.register("raw_azerite",
            () -> new Item(new Item.Properties()));

    //Stardew Valley
    public static final DeferredItem<Item> GARLIC = ITEMS.register("garlic",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));
    public static final DeferredItem<Item> CAULIFLOWER = ITEMS.register("cauliflower",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));
    public static final DeferredItem<Item> AMARANTH = ITEMS.register("amaranth",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));
    public static final DeferredItem<Item> ANCIENT_FRUIT = ITEMS.register("ancient_fruit",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));
    public static final DeferredItem<Item> ARTICHOKE = ITEMS.register("artichoke",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));
    public static final DeferredItem<Item> BEET = ITEMS.register("beet",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));
    public static final DeferredItem<Item> BLUEBERRY = ITEMS.register("blueberry",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));
    public static final DeferredItem<Item> BOK_CHOY = ITEMS.register("bok_choy",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));
    public static final DeferredItem<Item> BROCCOLI = ITEMS.register("broccoli",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));
    public static final DeferredItem<Item> STARDEW_CARROT = ITEMS.register("stardew_carrot",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));
    public static final DeferredItem<Item> COFFEE_BEAN = ITEMS.register("coffee_bean",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));
    public static final DeferredItem<Item> CORN = ITEMS.register("corn",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));
    public static final DeferredItem<Item> CRANBERRIES = ITEMS.register("cranberries",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));
    public static final DeferredItem<Item> EGGPLANT = ITEMS.register("eggplant",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));
    public static final DeferredItem<Item> GRAPE = ITEMS.register("grape",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));
    public static final DeferredItem<Item> GREEN_BEAN = ITEMS.register("green_bean",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));
    public static final DeferredItem<Item> HOPS = ITEMS.register("hops",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));
    public static final DeferredItem<Item> HOT_PEPPER = ITEMS.register("hot_pepper",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));
    public static final DeferredItem<Item> KALE = ITEMS.register("kale",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));
    public static final DeferredItem<Item> STARDEW_MELON = ITEMS.register("stardew_melon",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));



    //Millenaire
    public static final DeferredItem<Item> THATCH_BED_ITEM = ITEMS.register("thatch_bed",
            () -> new BlockMillBedItem(ModBlocks.THATCH_BED.get(), new Item.Properties()));

    public static final DeferredItem<Item> CHARPOY_BED_ITEM = ITEMS.register("charpoy_bed",
            () -> new BlockMillBedItem(ModBlocks.CHARPOY_BED.get(), new Item.Properties()));

    public static final DeferredItem<Item> MILLENAIRE_CHERRIES = ITEMS.register("cherries",
            () -> new Item(new Item.Properties().food(Foods.TROPICAL_FISH)));

    public static final DeferredItem<Item> SUMMONING_WAND = ITEMS.register("summoning_wand",
            () -> new SummoningWandItem(new Item.Properties().durability(32)));

    public static final DeferredItem<Item> NEGATION_WAND = ITEMS.register("negation_wand",
            () -> new NegationWandItem(new Item.Properties().durability(32)));

    public static final DeferredItem<Item> PURSE =  ITEMS.register("purse",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> DENIER = ITEMS.register("denier",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> DENIER_ARGENT = ITEMS.register("denier_argent",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> DENIER_OR = ITEMS.register("denier_or",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> CIDER_APPLE = ITEMS.register("cider_apple",
            () -> new Item(new Item.Properties().food(Foods.APPLE)));

    public static final DeferredItem<Item> CIDER = ITEMS.register("cider",
            () -> new DrinkItem(new Item.Properties().food(ModFoodProperties.CIDER)));

    public static final DeferredItem<Item> CALVA = ITEMS.register("calva",
            () -> new DrinkItem(new Item.Properties().food(ModFoodProperties.CALVA)));

    public static final DeferredItem<Item> BOUDIN = ITEMS.register("boudin",
            () -> new Item(new Item.Properties().food(ModFoodProperties.BOUDIN)));

    public static final DeferredItem<Item> TRIPES = ITEMS.register("tripes",
            () -> new Item(new Item.Properties().food(ModFoodProperties.TRIPES)));

    public static final DeferredItem<HoeItem> NORMAN_HOE = ITEMS.register("norman_hoe",
            () -> new HoeItem(ModToolTiers.NORMAN, new Item.Properties().attributes(HoeItem.
                    createAttributes(ModToolTiers.NORMAN, 1.0f, 0.0f))));

    public static final DeferredItem<AxeItem> NORMAN_AXE = ITEMS.register("norman_axe",
            () -> new AxeItem(ModToolTiers.NORMAN, new Item.Properties().attributes(AxeItem.
                    createAttributes(ModToolTiers.NORMAN, 8.0f, -3.0f))));

    public static final DeferredItem<PickaxeItem> NORMAN_PICKAXE = ITEMS.register("norman_pickaxe",
            () -> new PickaxeItem(ModToolTiers.NORMAN, new Item.Properties().attributes(PickaxeItem.
                    createAttributes(ModToolTiers.NORMAN, 1.0f, 0.0f))));

    public static final DeferredItem<ShovelItem> NORMAN_SHOVEL = ITEMS.register("norman_shovel",
            () -> new ShovelItem(ModToolTiers.NORMAN, new Item.Properties().attributes(ShovelItem.
                    createAttributes(ModToolTiers.NORMAN, 1.0f, 0.0f))));

    public static final DeferredItem<SwordItem> NORMAN_SWORD = ITEMS.register("norman_sword",
            () -> new SwordItem(ModToolTiers.NORMAN, new Item.Properties().attributes(SwordItem.
                    createAttributes(ModToolTiers.NORMAN, 8.5f, 0.0f))));

    public static final DeferredItem<ArmorItem> NORMAN_HELMET = ITEMS.register("norman_helmet",
            () -> new ArmorItem(ModArmorMaterials.NORMAN_ARMOR, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(66))));

    public static final DeferredItem<ArmorItem> NORMAN_CHESTPLATE = ITEMS.register("norman_chestplate",
            () -> new ArmorItem(ModArmorMaterials.NORMAN_ARMOR, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(66))));

    public static final DeferredItem<ArmorItem> NORMAN_LEGGINGS = ITEMS.register("norman_leggings",
            () -> new ArmorItem(ModArmorMaterials.NORMAN_ARMOR, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(66))));

    public static final DeferredItem<ArmorItem> NORMAN_BOOTS = ITEMS.register("norman_boots",
            () -> new ArmorItem(ModArmorMaterials.NORMAN_ARMOR, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(66))));

    public static final DeferredItem<Item> TAPESTRY = ITEMS.register("tapestry",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<HoeItem> MAYAN_HOE = ITEMS.register("mayan_hoe",
            () -> new HoeItem(ModToolTiers.MAYAN, new Item.Properties()));

    public static final DeferredItem<AxeItem> MAYAN_AXE = ITEMS.register("mayan_axe",
            () -> new AxeItem(ModToolTiers.MAYAN, new Item.Properties().attributes(AxeItem.
                    createAttributes(ModToolTiers.MAYAN, 8.0f, -3.0f))));

    public static final DeferredItem<PickaxeItem> MAYAN_PICKAXE = ITEMS.register("mayan_pickaxe",
            () -> new PickaxeItem(ModToolTiers.MAYAN, new Item.Properties()));

    public static final DeferredItem<ShovelItem> MAYAN_SHOVEL = ITEMS.register("mayan_shovel",
            () -> new ShovelItem(ModToolTiers.MAYAN, new Item.Properties()));

    public static final DeferredItem<SwordItem> MAYAN_MACE = ITEMS.register("mayan_mace",
            () -> new SwordItem(Tiers.IRON, new Item.Properties()));

    public static final DeferredItem<HoeItem> BYZANTINE_HOE = ITEMS.register("byzantine_hoe",
            () -> new HoeItem(ModToolTiers.BYZANTINE, new Item.Properties()));

    public static final DeferredItem<AxeItem> BYZANTINE_AXE = ITEMS.register("byzantine_axe",
            () -> new AxeItem(ModToolTiers.BYZANTINE, new Item.Properties().attributes(AxeItem.
                    createAttributes(ModToolTiers.BYZANTINE, 8.0f, -3.0f))));

    public static final DeferredItem<PickaxeItem> BYZANTINE_PICKAXE = ITEMS.register("byzantine_pickaxe",
            () -> new PickaxeItem(ModToolTiers.BYZANTINE, new Item.Properties()));

    public static final DeferredItem<ShovelItem> BYZANTINE_SHOVEL = ITEMS.register("byzantine_shovel",
            () -> new ShovelItem(ModToolTiers.BYZANTINE, new Item.Properties()));

    public static final DeferredItem<SwordItem> BYZANTINE_MACE = ITEMS.register("byzantine_mace",
            () -> new SwordItem(ModToolTiers.BYZANTINE, new Item.Properties()));

    public static final DeferredItem<BowItem> YUMI_BOW = ITEMS.register("yumi_bow",
            () -> new BowItem(new Item.Properties()));

    public static final DeferredItem<SwordItem> TACHI_SWORD = ITEMS.register("tachi_sword",
            () -> new SwordItem(ModToolTiers.MAYAN, new Item.Properties()));

    public static final DeferredItem<Item> OLIVES = ITEMS.register("olives",
            () -> new Item(new Item.Properties().food(ModFoodProperties.OLIVES)));

    public static final DeferredItem<Item> OLIVE_OIL = ITEMS.register("olive_oil",
            () -> new DrinkItem(new Item.Properties().food(ModFoodProperties.OLIVE_OIL)));

    public static final DeferredItem<ArmorItem> BYZANTINE_HELMET = ITEMS.register("byzantine_helmet",
            () -> new ArmorItem(ModArmorMaterials.BYZANTINE_ARMOR, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(33))));

    public static final DeferredItem<ArmorItem> BYZANTINE_CHESTPLATE = ITEMS.register("byzantine_chestplate",
            () -> new ArmorItem(ModArmorMaterials.BYZANTINE_ARMOR, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(33))));

    public static final DeferredItem<ArmorItem> BYZANTINE_LEGGINGS = ITEMS.register("byzantine_leggings",
            () -> new ArmorItem(ModArmorMaterials.BYZANTINE_ARMOR, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(33))));

    public static final DeferredItem<ArmorItem> BYZANTINE_BOOTS = ITEMS.register("byzantine_boots",
            () -> new ArmorItem(ModArmorMaterials.BYZANTINE_ARMOR, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(33))));

    public static final DeferredItem<ArmorItem> JAPANESE_RED_HELMET = ITEMS.register("japanese_red_helmet",
            () -> new ArmorItem(ModArmorMaterials.JAPANESE_RED_ARMOR, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(33))));

    public static final DeferredItem<ArmorItem> JAPANESE_RED_CHESTPLATE = ITEMS.register("japanese_red_chestplate",
            () -> new ArmorItem(ModArmorMaterials.JAPANESE_RED_ARMOR, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(33))));

    public static final DeferredItem<ArmorItem> JAPANESE_RED_LEGGINGS = ITEMS.register("japanese_red_leggings",
            () -> new ArmorItem(ModArmorMaterials.JAPANESE_RED_ARMOR, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(33))));

    public static final DeferredItem<ArmorItem> JAPANESE_RED_BOOTS = ITEMS.register("japanese_red_boots",
            () -> new ArmorItem(ModArmorMaterials.JAPANESE_RED_ARMOR, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(33))));

    public static final DeferredItem<ArmorItem> JAPANESE_BLUE_HELMET = ITEMS.register("japanese_blue_helmet",
            () -> new ArmorItem(ModArmorMaterials.JAPANESE_BLUE_ARMOR, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(33))));

    public static final DeferredItem<ArmorItem> JAPANESE_BLUE_CHESTPLATE = ITEMS.register("japanese_blue_chestplate",
            () -> new ArmorItem(ModArmorMaterials.JAPANESE_BLUE_ARMOR, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(33))));

    public static final DeferredItem<ArmorItem> JAPANESE_BLUE_LEGGINGS = ITEMS.register("japanese_blue_leggings",
            () -> new ArmorItem(ModArmorMaterials.JAPANESE_BLUE_ARMOR, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(33))));

    public static final DeferredItem<ArmorItem> JAPANESE_BLUE_BOOTS = ITEMS.register("japanese_blue_boots",
            () -> new ArmorItem(ModArmorMaterials.JAPANESE_BLUE_ARMOR, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(33))));

    public static final DeferredItem<ArmorItem> JAPANESE_GUARD_HELMET = ITEMS.register("japanese_guard_helmet",
            () -> new ArmorItem(ModArmorMaterials.JAPANESE_GUARD_ARMOR, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(25))));

    public static final DeferredItem<ArmorItem> JAPANESE_GUARD_CHESTPLATE = ITEMS.register("japanese_guard_chestplate",
            () -> new ArmorItem(ModArmorMaterials.JAPANESE_GUARD_ARMOR, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(25))));

    public static final DeferredItem<ArmorItem> JAPANESE_GUARD_LEGGINGS = ITEMS.register("japanese_guard_leggings",
            () -> new ArmorItem(ModArmorMaterials.JAPANESE_GUARD_ARMOR, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(25))));

    public static final DeferredItem<ArmorItem> JAPANESE_GUARD_BOOTS = ITEMS.register("japanese_guard_boots",
            () -> new ArmorItem(ModArmorMaterials.JAPANESE_GUARD_ARMOR, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(25))));

    public static final DeferredItem<Item> PARCHEMENT_NORMAN_VILLAGERS = ITEMS.register(
            "parchement_norman_villagers", () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> PARCHEMENT_NORMAN_BUILDINGS = ITEMS.register(
            "parchement_norman_buildings", () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> PARCHEMENT_NORMAN_ITEMS = ITEMS.register("parchement_norman_items",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> PARCHEMENT_NORMAN_COMPLETE = ITEMS.register("parchement_norman_complete",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> PARCHEMENT_INDIAN_VILLAGERS = ITEMS.register("parchement_indian_villagers",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> PARCHEMENT_INDIAN_BUILDINGS = ITEMS.register("parchement_indian_buildings",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> PARCHEMENT_INDIAN_ITEMS = ITEMS.register("parchement_indian_items",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> PARCHEMENT_INDIAN_COMPLETE = ITEMS.register("parchement_indian_complete",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> PARCHEMENT_JAPANESE_VILLAGERS = ITEMS.register("parchement_japanese_villagers",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> PARCHEMENT_JAPANESE_BUILDINGS = ITEMS.register("parchement_japanese_buildings",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> PARCHEMENT_JAPANESE_ITEMS = ITEMS.register("parchement_japanese_items",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> PARCHEMENT_JAPANESE_COMPLETE = ITEMS.register("parchement_japanese_complete",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> PARCHEMENT_MAYAN_VILLAGERS = ITEMS.register("parchement_mayan_villagers",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> PARCHEMENT_MAYAN_BUILDINGSS = ITEMS.register("parchement_mayan_builldings",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> PARCHEMENT_MAYAN_ITEMS = ITEMS.register("parchement_mayan_items",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> PARCHEMENT_MAYAN_COMPLETE = ITEMS.register("parchement_mayan_complete",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> PARCHEMENT_VILLAGE_SCROLL = ITEMS.register("parchement_village_scroll",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> AMULET_VISHNU = ITEMS.register("amulet_vishnu",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> AMULET_ALCHEMIST = ITEMS.register("amulet_alchemist",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> AMULET_YDDRASIL = ITEMS.register("amulet_yddrasil",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> MILLENAIRE_RICE = ITEMS.register("millenaire_rice",
            () -> new ItemNameBlockItem(ModBlocks.MILLENAIRE_RICE_CROP.get(), new Item.Properties()));

    public static final DeferredItem<Item> TURMERIC = ITEMS.register("turmeric",
            () -> new ItemNameBlockItem(ModBlocks.TURMERIC_CROP.get(), new Item.Properties()));

    public static final DeferredItem<Item> MAIZE = ITEMS.register("maize",
            () -> new ItemNameBlockItem(ModBlocks.MAIZE_CROP.get(), new Item.Properties()));

    public static final DeferredItem<Item> GRAPES = ITEMS.register("grapes",
            () -> new ItemNameBlockItem(ModBlocks.WINE_CROP.get(), new Item.Properties().food(Foods.SWEET_BERRIES)));

    public static final DeferredItem<Item> VEG_CURRY = ITEMS.register("veg_curry",
            () -> new Item(new Item.Properties().food(Foods.COOKED_CHICKEN)));

    public static final DeferredItem<Item> CHICKEN_CURRY = ITEMS.register("chicken_curry",
            () -> new Item(new Item.Properties().food(Foods.COOKED_BEEF)));

    public static final DeferredItem<Item> BRICK_MOULD = ITEMS.register("brick_mould",
            () -> new BrickMouldItem(new Item.Properties()));

    public static final DeferredItem<Item> RASGULLA = ITEMS.register("rasgulla",
            () -> new Item(new Item.Properties().food(Foods.COOKIE)));

    public static final DeferredItem<Item> INDIAN_STATUE = ITEMS.register("indian_statue",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> MAYAN_STATUE = ITEMS.register("mayan_statue",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> WAH = ITEMS.register("wah",
            () -> new Item(new Item.Properties().food(ModFoodProperties.TRIPES)));

    public static final DeferredItem<Item> BALCHE = ITEMS.register("balche",
            () -> new DrinkItem(new Item.Properties().food(Foods.HONEY_BOTTLE)));

    public static final DeferredItem<Item> SIKILPAH = ITEMS.register("sikilpah",
            () -> new Item(new Item.Properties().food(ModFoodProperties.SIKILPAH)));

    public static final DeferredItem<Item> MASA = ITEMS.register("masa",
            () -> new Item(new Item.Properties().food(Foods.COOKED_CHICKEN)));

    public static final DeferredItem<Item> PARCHMENT_SADHU = ITEMS.register("parchement_sadhu",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> UNKNOWN_POWDER = ITEMS.register("unknown_powder",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> UDON = ITEMS.register("udon",
            () -> new Item(new Item.Properties().food(Foods.COOKED_BEEF)));

    public static final DeferredItem<Item> OBSIDIAN_FLAKE = ITEMS.register("obsidian_flake",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> SILK = ITEMS.register("silk",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> BYZANTINE_ICON_SMALL = ITEMS.register("byzantine_icon_small",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> BYZANTINE_ICON_MEDIUM = ITEMS.register("byzantine_icon_medium",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> BYZANTINE_ICON_LARGE = ITEMS.register("byzantine_icon_large",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> BYZANTINE_CLOTH_WOOL = ITEMS.register("byzantine_cloth_wool",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> BYZANTINE_CLOTH_SILK = ITEMS.register("byzantine_cloth_silk",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> WINE_FANCY = ITEMS.register("wine_fancy",
            () -> new DrinkItem(new Item.Properties().food(Foods.SWEET_BERRIES)));

    public static final DeferredItem<Item> WINE_BASIC = ITEMS.register("wine_basic",
            () -> new DrinkItem(new Item.Properties().food(Foods.SWEET_BERRIES)));

    public static final DeferredItem<Item> FETA = ITEMS.register("feta",
            () -> new Item(new Item.Properties().food(Foods.POTATO)));

    public static final DeferredItem<Item> SOUVLAKI = ITEMS.register("souvlaki",
            () -> new Item(new Item.Properties().food(ModFoodProperties.TRIPES)));

    public static final DeferredItem<Item> SAKE = ITEMS.register("sake",
            () -> new DrinkItem(new Item.Properties().food(Foods.HONEY_BOTTLE)));

    public static final DeferredItem<Item> CACAUHAA = ITEMS.register("cacauhaa",
            () -> new DrinkItem(new Item.Properties().food(Foods.COOKIE)));

    public static final DeferredItem<ArmorItem> MAYAN_QUEST_CROWN= ITEMS.register("mayan_quest_crown",
            () -> new ArmorItem(ModArmorMaterials.MAYAN_QUEST_CROWN, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(33))));

    public static final DeferredItem<Item> IKAYAKI = ITEMS.register("ikayaki",
            () -> new Item(new Item.Properties().food(ModFoodProperties.TRIPES)));

    public static final DeferredItem<Item> RAW_BEAR_MEAT = ITEMS.register("raw_bear_meat",
            () -> new Item(new Item.Properties().food(ModFoodProperties.RAW_BEAR)));

    public static final DeferredItem<Item> BEAR_MEAT_COOKED = ITEMS.register("bear_meat_cooked",
            () -> new Item(new Item.Properties().food(ModFoodProperties.TRIPES)));

    public static final DeferredItem<Item> RAW_WOLF_MEAT = ITEMS.register("raw_wolf_meat",
            () -> new Item(new Item.Properties().food(Foods.BEEF)));

    public static final DeferredItem<Item> WOLF_MEAT_COOKED = ITEMS.register("wolf_meat_cooked",
            () -> new Item(new Item.Properties().food(Foods.BAKED_POTATO)));

    public static final DeferredItem<Item> RAW_SEA_FOOD = ITEMS.register("raw_sea_food",
            () -> new Item(new Item.Properties().food(ModFoodProperties.RAW_SEA_FOOD)));

    public static final DeferredItem<Item> SEA_FOOD_COOKED = ITEMS.register("sea_food_cooked",
            () -> new Item(new Item.Properties().food(ModFoodProperties.SEA_FOOD)));

    public static final DeferredItem<Item> INUIT_BEAR_STEW = ITEMS.register("inuit_bear_stew",
            () -> new Item(new Item.Properties().food(ModFoodProperties.BOUDIN)));

    public static final DeferredItem<Item> INUIT_MEAT_STEW = ITEMS.register("inuit_meat_stew",
            () -> new Item(new Item.Properties().food(Foods.COOKED_BEEF)));

    public static final DeferredItem<Item> INUIT_POTATO_STEW = ITEMS.register("inuit_potato_stew",
            () -> new Item(new Item.Properties().food(Foods.COOKED_CHICKEN)));

    public static final DeferredItem<ArmorItem> INUIT_FUR_HELMET = ITEMS.register("inuit_fur_helmet",
            () -> new ArmorItem(ModArmorMaterials.INUIT_FUR_ARMOR, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(7))));

    public static final DeferredItem<ArmorItem> INUIT_FUR_CHESTPLATE = ITEMS.register("inuit_fur_chestplate",
            () -> new ArmorItem(ModArmorMaterials.INUIT_FUR_ARMOR, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(7))));

    public static final DeferredItem<ArmorItem> INUIT_FUR_LEGGINGS = ITEMS.register("inuit_fur_leggings",
            () -> new ArmorItem(ModArmorMaterials.INUIT_FUR_ARMOR, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(7))));

    public static final DeferredItem<ArmorItem> INUIT_FUR_BOOTS = ITEMS.register("inuit_fur_boots",
            () -> new ArmorItem(ModArmorMaterials.INUIT_FUR_ARMOR, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(7))));

    public static final DeferredItem<Item> INUIT_BOW = ITEMS.register("inuit_bow",
            () -> new BowItem(new Item.Properties().durability(500)));

    public static final DeferredItem<Item> ULU = ITEMS.register("ulu",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> INUIT_TRIDENT = ITEMS.register("inuit_trident",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> TANNED_HIDE = ITEMS.register("tanned_hide",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> HIDE_HANGING = ITEMS.register("hide_hanging",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> AYRAN = ITEMS.register("ayran",
            () -> new DrinkItem(new Item.Properties().food(ModFoodProperties.AYRAN)));

    public static final DeferredItem<Item> YOGURT = ITEMS.register("yogurt",
            () -> new Item(new Item.Properties().food(ModFoodProperties.YOGURT)));

    public static final DeferredItem<Item> PIDE = ITEMS.register("pide",
            () -> new Item(new Item.Properties().food(ModFoodProperties.BOUDIN)));

    public static final DeferredItem<Item> LOKUM = ITEMS.register("lokum",
            () -> new Item(new Item.Properties().food(ModFoodProperties.LOKUM)));

    public static final DeferredItem<Item> HELVA = ITEMS.register("helva",
            () -> new Item(new Item.Properties().food(ModFoodProperties.HELVA)));

    public static final DeferredItem<Item> PISTACHIOS = ITEMS.register("pistachios",
            () -> new Item(new Item.Properties().food(Foods.TROPICAL_FISH)));

    public static final DeferredItem<Item> COTTON = ITEMS.register("cotton",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<SwordItem> SELJUK_SCIMITAR = ITEMS.register("seljuk_scimitar",
            () -> new SwordItem(ModToolTiers.NORMAN, new Item.Properties()));

    public static final DeferredItem<Item> SELJUK_BOW = ITEMS.register("seljuk_bow",
            () -> new BowItem(new Item.Properties().durability(500)));

    public static final DeferredItem<ArmorItem> SELJUK_TURBAN = ITEMS.register("seljuk_turban",
            () -> new ArmorItem(ModArmorMaterials.SELJUK_WOOL_ARMOR, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(7))));

    public static final DeferredItem<ArmorItem> SELJUK_HELMET = ITEMS.register("seljuk_helmet",
            () -> new ArmorItem(ModArmorMaterials.SELJUK_ARMOR, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(66))));

    public static final DeferredItem<ArmorItem> SELJUK_CHESTPLATE = ITEMS.register("seljuk_chestplate",
            () -> new ArmorItem(ModArmorMaterials.SELJUK_ARMOR, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(66))));

    public static final DeferredItem<ArmorItem> SELJUK_LEGGINGS = ITEMS.register("seljuk_leggings",
            () -> new ArmorItem(ModArmorMaterials.SELJUK_ARMOR, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(66))));

    public static final DeferredItem<ArmorItem> SELJUK_BOOTS = ITEMS.register("seljuk_boots",
            () -> new ArmorItem(ModArmorMaterials.SELJUK_ARMOR, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(66))));

    public static final DeferredItem<Item> SELJUK_CLOTH_WOOL = ITEMS.register("seljuk_cloth_wool",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> SELJUK_CLOTH_COTTON = ITEMS.register("seljuk_cloth_cotton",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> WALL_CARPET_SMALL = ITEMS.register("wall_carpet_small",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> WALL_CARPET_MEDIUM = ITEMS.register("wall_carpet_medium",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> WALL_CARPET_LARGE = ITEMS.register("wall_carpet_large",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> CHERRY_BLOSSOM = ITEMS.register("cherry_blossom",
            () -> new Item(new Item.Properties().food(Foods.TROPICAL_FISH)));

    public static final DeferredItem<Item> ALLIANCE_LOGO_BANNER_PATTERN = ITEMS.register("alliance_logo_banner_pattern",
            () -> new BannerPatternItem(
                    TagKey.create(Registries.BANNER_PATTERN, ResourceLocation.fromNamespaceAndPath("simplemod", "pattern_item/alliance_logo")),
                    new Item.Properties()
                            .stacksTo(1)
                            .rarity(Rarity.UNCOMMON)
            ));

    public static final DeferredItem<Item> HORDE_LOGO_BANNER_PATTERN = ITEMS.register("horde_logo_banner_pattern",
            () -> new BannerPatternItem(
                    TagKey.create(Registries.BANNER_PATTERN, ResourceLocation.fromNamespaceAndPath("simplemod", "pattern_item/horde_logo")),
                    new Item.Properties()
                            .stacksTo(1)
                            .rarity(Rarity.UNCOMMON)
            ));

    // ENTITIES SPAWN EGGS
    public static final DeferredItem<Item> BEAVER_SPAWN_EGG = ITEMS.register("beaver_spawn_egg",
            () -> new DeferredSpawnEggItem(ModEntities.BEAVER, 0x3d251e, 0x765341,
                    new Item.Properties()));








    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
