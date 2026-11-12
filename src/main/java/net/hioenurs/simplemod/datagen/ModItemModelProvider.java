package net.hioenurs.simplemod.datagen;

import net.hioenurs.simplemod.SimpleMod;
import net.hioenurs.simplemod.block.ModBlocks;
import net.hioenurs.simplemod.item.ModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.armortrim.TrimMaterial;
import net.minecraft.world.item.armortrim.TrimMaterials;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.LinkedHashMap;
import java.util.Objects;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, SimpleMod.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        //custom tools
        basicItem(ModItems.CHISEL.get());
        basicItem(ModItems.HEARTH_STONE.get());
        basicDirectoryItem(ModItems.METAL_DETECTOR.get(), "custom_item");
        basicDirectoryItem(ModItems.LAVA_DETECTOR.get(), "custom_item");
        basicDirectoryItem(ModItems.WATER_DETECTOR.get(), "custom_item");
        basicDirectoryItem(ModItems.PAINT_BRUSH.get(), "custom_item");
        basicDirectoryItem(ModItems.STONE_HAMMER.get(), "custom_item");

        basicItem(ModItems.ADAMANTIUM_INGOT.get());
        basicItem(ModItems.AZERITE_SHARD.get());
        basicItem(ModItems.BISMUTH_INGOT.get());
        basicItem(ModItems.BISMUTH_NUGGET.get());
        basicItem(ModItems.BRASS_INGOT.get());
        basicItem(ModItems.BRASS_NUGGET.get());
        basicItem(ModItems.BRONZE_INGOT.get());
        basicItem(ModItems.BRONZE_NUGGET.get());
        basicItem(ModItems.COPPER_NUGGET.get());
        basicItem(ModItems.FEL_IRON_INGOT.get());
        basicItem(ModItems.KHAZAD_STEEL_INGOT.get());
        basicItem(ModItems.MITHRIL_INGOT.get());
        basicItem(ModItems.MITHRIL_NUGGET.get());
        basicItem(ModItems.RAW_ADAMANTIUM.get());
        basicItem(ModItems.RAW_AZERITE.get());
        basicItem(ModItems.RAW_BISMUTH.get());
        basicItem(ModItems.RAW_FEL_IRON.get());
        basicItem(ModItems.RAW_MITHRIL.get());
        basicItem(ModItems.RAW_SILVER.get());
        basicItem(ModItems.RAW_THORIUM.get());
        basicItem(ModItems.RAW_TIN.get());
        basicItem(ModItems.RAW_ZINC.get());
        basicItem(ModItems.SHANOR_INGOT.get());
        basicItem(ModItems.SILVER_INGOT.get());
        basicItem(ModItems.STEEL_INGOT.get());
        basicItem(ModItems.STEEL_NUGGET.get());
        basicItem(ModItems.THORIUM_INGOT.get());
        basicItem(ModItems.TIN_INGOT.get());
        basicItem(ModItems.TIN_NUGGET.get());
        basicItem(ModItems.ZINC_INGOT.get());
        basicItem(ModItems.ZINC_NUGGET.get());

        buttonItem(ModBlocks.BISMUTH_BUTTON, ModBlocks.BISMUTH_BLOCK);
        fenceItem(ModBlocks.BISMUTH_FENCE, ModBlocks.BISMUTH_BLOCK);
        wallItem(ModBlocks.BISMUTH_WALL, ModBlocks.BISMUTH_BLOCK);
        basicItem(ModBlocks.BISMUTH_DOOR.asItem());

        //Foods
        basicDirectoryItem(ModItems.GREEN_APPLE.get(),"apple");
        basicDirectoryItem(ModItems.YELLOW_APPLE.get(),"apple");
        basicDirectoryItem(ModItems.HALF_APPLE.get(),"apple");

        //Sapling
        saplingDirectoryItem(ModBlocks.RED_MALUS_SAPLING, "malus/");
        saplingDirectoryItem(ModBlocks.GREEN_MALUS_SAPLING, "malus/");
        saplingDirectoryItem(ModBlocks.YELLOW_MALUS_SAPLING, "malus/");
        saplingDirectoryItem(ModBlocks.HALF_MALUS_SAPLING, "malus/");
        saplingDirectoryItem(ModBlocks.CIDER_MALUS_SAPLING, "malus/");

        //Stardew Valley
        basicDirectoryItem(ModItems.GARLIC.get(), "stardew/foods");
        basicDirectoryItem(ModItems.CAULIFLOWER.get(),  "stardew/foods");


        //Millenaire
        basicDirectoryItem(ModItems.MILLENAIRE_CHERRIES.get(), "millenaire");
        basicDirectoryItem(ModItems.PURSE.get(), "millenaire");
        basicDirectoryItem(ModItems.DENIER.get(), "millenaire");
        basicDirectoryItem(ModItems.DENIER_ARGENT.get(), "millenaire");
        basicDirectoryItem(ModItems.DENIER_OR.get(), "millenaire");
        basicDirectoryItem(ModItems.CIDER_APPLE.get(), "millenaire");
        basicDirectoryItem(ModItems.CIDER.get(), "millenaire");
        basicDirectoryItem(ModItems.OLIVES.get(), "millenaire");
        basicDirectoryItem(ModItems.OLIVE_OIL.get(), "millenaire");
        basicDirectoryItem(ModItems.CALVA.get(), "millenaire");
        basicDirectoryItem(ModItems.BOUDIN.get(), "millenaire");
        basicDirectoryItem(ModItems.TRIPES.get(), "millenaire");
        basicDirectoryItem(ModItems.VEG_CURRY.get(), "millenaire");
        basicDirectoryItem(ModItems.CHICKEN_CURRY.get(), "millenaire");
        basicDirectoryItem(ModItems.RASGULLA.get(), "millenaire");
        basicDirectoryItem(ModItems.MASA.get(), "millenaire");
        basicDirectoryItem(ModItems.WAH.get(), "millenaire");
        basicDirectoryItem(ModItems.BALCHE.get(), "millenaire");
        basicDirectoryItem(ModItems.SIKILPAH.get(), "millenaire");
        basicDirectoryItem(ModItems.CACAUHAA.get(), "millenaire");
        basicDirectoryItem(ModItems.UDON.get(), "millenaire");
        basicDirectoryItem(ModItems.SAKE.get(), "millenaire");
        basicDirectoryItem(ModItems.IKAYAKI.get(), "millenaire");
        basicDirectoryItem(ModItems.FETA.get(), "millenaire");
        basicDirectoryItem(ModItems.SOUVLAKI.get(), "millenaire");
        basicDirectoryItem(ModItems.WINE_BASIC.get(), "millenaire");
        basicDirectoryItem(ModItems.WINE_FANCY.get(), "millenaire");
        basicDirectoryItem(ModItems.RAW_BEAR_MEAT.get(), "millenaire");
        basicDirectoryItem(ModItems.BEAR_MEAT_COOKED.get(), "millenaire");
        basicDirectoryItem(ModItems.RAW_WOLF_MEAT.get(), "millenaire");
        basicDirectoryItem(ModItems.WOLF_MEAT_COOKED.get(), "millenaire");
        basicDirectoryItem(ModItems.RAW_SEA_FOOD.get(), "millenaire");
        basicDirectoryItem(ModItems.SEA_FOOD_COOKED.get(), "millenaire");
        basicDirectoryItem(ModItems.INUIT_POTATO_STEW.get(), "millenaire");
        basicDirectoryItem(ModItems.INUIT_MEAT_STEW.get(), "millenaire");
        basicDirectoryItem(ModItems.INUIT_BEAR_STEW.get(), "millenaire");
        basicDirectoryItem(ModItems.AYRAN.get(), "millenaire");
        basicDirectoryItem(ModItems.YOGURT.get(), "millenaire");
        basicDirectoryItem(ModItems.PIDE.get(), "millenaire");
        basicDirectoryItem(ModItems.LOKUM.get(), "millenaire");
        basicDirectoryItem(ModItems.HELVA.get(), "millenaire");
        basicDirectoryItem(ModItems.PISTACHIOS.get(), "millenaire");
        basicDirectoryItem(ModItems.CHERRY_BLOSSOM.get(), "millenaire");

        basicDirectoryItem(ModItems.MILLENAIRE_RICE.get(),  "millenaire");
        basicDirectoryItem(ModItems.TURMERIC.get(),  "millenaire");
        basicDirectoryItem(ModItems.GRAPES.get(),  "millenaire");
        basicDirectoryItem(ModItems.MAIZE.get(),  "millenaire");

        basicDirectoryItem(ModItems.SUMMONING_WAND.get(),  "millenaire");
        basicDirectoryItem(ModItems.BRICK_MOULD.get(),  "millenaire");

        handheldDirectoryItem(ModItems.NORMAN_AXE.get(), "millenaire");
        handheldDirectoryItem(ModItems.NORMAN_HOE.get(), "millenaire");
        handheldDirectoryItem(ModItems.NORMAN_PICKAXE.get(), "millenaire");
        handheldDirectoryItem(ModItems.NORMAN_SHOVEL.get(), "millenaire");
        handheldDirectoryItem(ModItems.NORMAN_SWORD.get(), "millenaire");

        handheldDirectoryItem(ModItems.MAYAN_AXE.get(), "millenaire");
        handheldDirectoryItem(ModItems.MAYAN_HOE.get(), "millenaire");
        handheldDirectoryItem(ModItems.MAYAN_PICKAXE.get(), "millenaire");
        handheldDirectoryItem(ModItems.MAYAN_SHOVEL.get(), "millenaire");
        handheldDirectoryItem(ModItems.MAYAN_MACE.get(), "millenaire");

        handheldDirectoryItem(ModItems.BYZANTINE_AXE.get(), "millenaire");
        handheldDirectoryItem(ModItems.BYZANTINE_HOE.get(), "millenaire");
        handheldDirectoryItem(ModItems.BYZANTINE_PICKAXE.get(), "millenaire");
        handheldDirectoryItem(ModItems.BYZANTINE_SHOVEL.get(), "millenaire");
        handheldDirectoryItem(ModItems.BYZANTINE_MACE.get(), "millenaire");

        handheldDirectoryItem(ModItems.TACHI_SWORD.get(), "millenaire");
        handheldDirectoryItem(ModItems.SELJUK_SCIMITAR.get(), "millenaire");



        trimmedArmorItem(ModItems.NORMAN_HELMET, "millenaire/");
        trimmedArmorItem(ModItems.NORMAN_CHESTPLATE, "millenaire/");
        trimmedArmorItem(ModItems.NORMAN_LEGGINGS, "millenaire/");
        trimmedArmorItem(ModItems.NORMAN_BOOTS, "millenaire/");
        trimmedArmorItem(ModItems.INUIT_FUR_HELMET, "millenaire/");
        trimmedArmorItem(ModItems.INUIT_FUR_CHESTPLATE, "millenaire/");
        trimmedArmorItem(ModItems.INUIT_FUR_LEGGINGS, "millenaire/");
        trimmedArmorItem(ModItems.INUIT_FUR_BOOTS, "millenaire/");
        trimmedArmorItem(ModItems.BYZANTINE_HELMET, "millenaire/");
        trimmedArmorItem(ModItems.BYZANTINE_CHESTPLATE, "millenaire/");
        trimmedArmorItem(ModItems.BYZANTINE_LEGGINGS, "millenaire/");
        trimmedArmorItem(ModItems.BYZANTINE_BOOTS, "millenaire/");
        trimmedArmorItem(ModItems.SELJUK_HELMET, "millenaire/");
        trimmedArmorItem(ModItems.SELJUK_TURBAN, "millenaire/");
        trimmedArmorItem(ModItems.SELJUK_CHESTPLATE, "millenaire/");
        trimmedArmorItem(ModItems.SELJUK_LEGGINGS, "millenaire/");
        trimmedArmorItem(ModItems.SELJUK_BOOTS, "millenaire/");
        trimmedArmorItem(ModItems.JAPANESE_BLUE_HELMET, "millenaire/");
        trimmedArmorItem(ModItems.JAPANESE_BLUE_CHESTPLATE, "millenaire/");
        trimmedArmorItem(ModItems.JAPANESE_BLUE_LEGGINGS, "millenaire/");
        trimmedArmorItem(ModItems.JAPANESE_BLUE_BOOTS, "millenaire/");
        trimmedArmorItem(ModItems.JAPANESE_GUARD_HELMET, "millenaire/");
        trimmedArmorItem(ModItems.JAPANESE_GUARD_CHESTPLATE, "millenaire/");
        trimmedArmorItem(ModItems.JAPANESE_GUARD_LEGGINGS, "millenaire/");
        trimmedArmorItem(ModItems.JAPANESE_GUARD_BOOTS, "millenaire/");
        trimmedArmorItem(ModItems.JAPANESE_RED_HELMET, "millenaire/");
        trimmedArmorItem(ModItems.JAPANESE_RED_CHESTPLATE, "millenaire/");
        trimmedArmorItem(ModItems.JAPANESE_RED_LEGGINGS, "millenaire/");
        trimmedArmorItem(ModItems.JAPANESE_RED_BOOTS, "millenaire/");
        trimmedArmorItem(ModItems.MAYAN_QUEST_CROWN, "millenaire/");

        wallDirectoryItem(ModBlocks.BLACK_PAINTED_WALL, ModBlocks.BLACK_PAINTED_BRICK, "millenaire");
        wallDirectoryItem(ModBlocks.BLUE_PAINTED_WALL, ModBlocks.BLUE_PAINTED_BRICK, "millenaire");
        wallDirectoryItem(ModBlocks.BROWN_PAINTED_WALL, ModBlocks.BROWN_PAINTED_BRICK, "millenaire");
        wallDirectoryItem(ModBlocks.CYAN_PAINTED_WALL, ModBlocks.CYAN_PAINTED_BRICK, "millenaire");
        wallDirectoryItem(ModBlocks.GRAY_PAINTED_WALL, ModBlocks.GRAY_PAINTED_BRICK, "millenaire");
        wallDirectoryItem(ModBlocks.GREEN_PAINTED_WALL, ModBlocks.GREEN_PAINTED_BRICK, "millenaire");
        wallDirectoryItem(ModBlocks.LIGHT_BLUE_PAINTED_WALL, ModBlocks.LIGHT_BLUE_PAINTED_BRICK, "millenaire");
        wallDirectoryItem(ModBlocks.LIME_PAINTED_WALL, ModBlocks.LIME_PAINTED_BRICK, "millenaire");
        wallDirectoryItem(ModBlocks.MAGENTA_PAINTED_WALL, ModBlocks.MAGENTA_PAINTED_BRICK, "millenaire");
        wallDirectoryItem(ModBlocks.ORANGE_PAINTED_WALL, ModBlocks.ORANGE_PAINTED_BRICK, "millenaire");
        wallDirectoryItem(ModBlocks.PINK_PAINTED_WALL, ModBlocks.PINK_PAINTED_BRICK, "millenaire");
        wallDirectoryItem(ModBlocks.PURPLE_PAINTED_WALL, ModBlocks.PURPLE_PAINTED_BRICK, "millenaire");
        wallDirectoryItem(ModBlocks.RED_PAINTED_WALL, ModBlocks.RED_PAINTED_BRICK, "millenaire");
        wallDirectoryItem(ModBlocks.SILVER_PAINTED_WALL, ModBlocks.SILVER_PAINTED_BRICK, "millenaire");
        wallDirectoryItem(ModBlocks.WHITE_PAINTED_WALL, ModBlocks.WHITE_PAINTED_BRICK, "millenaire");
        wallDirectoryItem(ModBlocks.YELLOW_PAINTED_WALL, ModBlocks.YELLOW_PAINTED_BRICK, "millenaire");
        wallDirectoryItem(ModBlocks.MUDBRICK_WALL, ModBlocks.MUDBRICK, "millenaire");

        // Entities
        withExistingParent(ModItems.BEAVER_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));


    }


    // Helper for items with texture in another package
    public ItemModelBuilder basicDirectoryItem(Item item, String directory) {
        return this.basicDirectoryItem((ResourceLocation) Objects.requireNonNull(BuiltInRegistries.ITEM.getKey(item)),
                directory);
    }

    public ItemModelBuilder basicDirectoryItem(ResourceLocation item, String directory) {
        return (ItemModelBuilder)((ItemModelBuilder)((ItemModelBuilder)this.getBuilder(item.toString()))
                .parent(new ModelFile.UncheckedModelFile("item/generated")))
                .texture("layer0", ResourceLocation.fromNamespaceAndPath(item.getNamespace()
                        , "item/" + directory + "/" + item.getPath()));
    }

    public void buttonItem(DeferredBlock<?> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/button_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID,
                        "block/" + baseBlock.getId().getPath()));
    }

    public void fenceItem(DeferredBlock<?> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/fence_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID,
                        "block/" + baseBlock.getId().getPath()));
    }

    public void wallItem(DeferredBlock<?> block, DeferredBlock<Block> baseBlock) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/wall_inventory"))
                .texture("wall",  ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID,
                        "block/" + baseBlock.getId().getPath()));
    }

    public void wallDirectoryItem(DeferredBlock<?> block, DeferredBlock<Block> baseBlock, String directory) {
        this.withExistingParent(block.getId().getPath(), mcLoc("block/wall_inventory"))
                .texture("wall",  ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID,
                        "block/"+ directory + "/" + baseBlock.getId().getPath()));
    }

    public ItemModelBuilder handheldDirectoryItem(Item item, String directory) {
        return this.handheldDirectoryItem((ResourceLocation)Objects.requireNonNull(BuiltInRegistries.ITEM.getKey(item)),
                directory);
    }

    public ItemModelBuilder handheldDirectoryItem(ResourceLocation item, String directory) {
        return (ItemModelBuilder)((ItemModelBuilder)((ItemModelBuilder)this.getBuilder(item.toString())).parent(
                new ModelFile.UncheckedModelFile("item/handheld"))).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(item.getNamespace(),
                        "item/"+ directory + "/" + item.getPath()));
    }

    private void trimmedArmorItem(DeferredItem<ArmorItem> itemDeferredItem, String directory) {
        final String MOD_ID = SimpleMod.MODID; // Change this to your mod id

        if(itemDeferredItem.get() instanceof ArmorItem armorItem) {
            trimMaterials.forEach((trimMaterial, value) -> {
                float trimValue = value;

                String armorType = switch (armorItem.getEquipmentSlot()) {
                    case HEAD -> "helmet";
                    case CHEST -> "chestplate";
                    case LEGS -> "leggings";
                    case FEET -> "boots";
                    default -> "";
                };

                String texturePath = itemDeferredItem.getRegisteredName();
                String armorItemPath = armorItem.toString();
                String trimPath = "trims/items/" + armorType + "_trim_" + trimMaterial.location().getPath();
                String currentTrimName = armorItemPath + "_" + trimMaterial.location().getPath() + "_trim";
                ResourceLocation armorItemResLoc = ResourceLocation.parse(armorItemPath);
                ResourceLocation trimResLoc = ResourceLocation.parse(trimPath); // minecraft namespace
                ResourceLocation trimNameResLoc = ResourceLocation.parse(currentTrimName);

                // This is used for making the ExistingFileHelper acknowledge that this texture exist, so this will
                // avoid an IllegalArgumentException
                existingFileHelper.trackGenerated(trimResLoc, PackType.CLIENT_RESOURCES, ".png",
                        "textures");

                // Trimmed armorItem files
                getBuilder(currentTrimName)
                        .parent(new ModelFile.UncheckedModelFile("item/generated"))
                        .texture("layer0", armorItemResLoc.getNamespace() + ":item/" + directory
                                + armorItemResLoc.getPath())
                        .texture("layer1", trimResLoc);

                // Non-trimmed armorItem file (normal variant)
                this.withExistingParent(itemDeferredItem.getId().getPath(),
                                mcLoc("item/generated"))
                        .override()
                        .model(new ModelFile.UncheckedModelFile(trimNameResLoc.getNamespace()  + ":item/"
                                + trimNameResLoc.getPath()))
                        .predicate(mcLoc("trim_type"), trimValue).end()
                        .texture("layer0",
                                ResourceLocation.fromNamespaceAndPath(MOD_ID,
                                        "item/" + directory + itemDeferredItem.getId().getPath()));
            });
        }
    }
    private static LinkedHashMap<ResourceKey<TrimMaterial>, Float> trimMaterials = new LinkedHashMap<>();
    static {
        trimMaterials.put(TrimMaterials.QUARTZ, 0.1F);
        trimMaterials.put(TrimMaterials.IRON, 0.2F);
        trimMaterials.put(TrimMaterials.NETHERITE, 0.3F);
        trimMaterials.put(TrimMaterials.REDSTONE, 0.4F);
        trimMaterials.put(TrimMaterials.COPPER, 0.5F);
        trimMaterials.put(TrimMaterials.GOLD, 0.6F);
        trimMaterials.put(TrimMaterials.EMERALD, 0.7F);
        trimMaterials.put(TrimMaterials.DIAMOND, 0.8F);
        trimMaterials.put(TrimMaterials.LAPIS, 0.9F);
        trimMaterials.put(TrimMaterials.AMETHYST, 1.0F);
    }

    private ItemModelBuilder saplingDirectoryItem(DeferredBlock<Block> item, String directory) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID,"block/"+ directory + item.getId().getPath()));
    }
}
