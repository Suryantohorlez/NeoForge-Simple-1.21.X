package net.hioenurs.simplemod.datagen;

import net.hioenurs.simplemod.SimpleMod;
import net.hioenurs.simplemod.block.ModBlocks;
import net.hioenurs.simplemod.block.custom.LampBlock;
import net.hioenurs.simplemod.block.custom.ModCropBlock;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.client.model.generators.VariantBlockStateBuilder;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.List;
import java.util.function.Function;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, SimpleMod.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(ModBlocks.BISMUTH_BLOCK);
        buttonBlock(ModBlocks.BISMUTH_BUTTON.get(), blockTexture(ModBlocks.BISMUTH_BLOCK.get()));
        stairsBlock(ModBlocks.BISMUTH_STAIRS.get(), blockTexture(ModBlocks.BISMUTH_BLOCK.get()));
        blockItem(ModBlocks.BISMUTH_STAIRS);
        slabBlock(ModBlocks.BISMUTH_SLAB.get(), blockTexture(ModBlocks.BISMUTH_BLOCK.get()),
                blockTexture(ModBlocks.BISMUTH_BLOCK.get()));
        blockItem(ModBlocks.BISMUTH_SLAB);
        fenceBlock(ModBlocks.BISMUTH_FENCE.get(), blockTexture(ModBlocks.BISMUTH_BLOCK.get()));
        pressurePlateBlock(ModBlocks.BISMUTH_PRESSURE_PLATE.get(), blockTexture(ModBlocks.BISMUTH_BLOCK.get()));
        blockItem(ModBlocks.BISMUTH_PRESSURE_PLATE);
        fenceGateBlock(ModBlocks.BISMUTH_FENCE_GATE.get(), blockTexture(ModBlocks.BISMUTH_BLOCK.get()));
        blockItem(ModBlocks.BISMUTH_FENCE_GATE);
        wallBlock(ModBlocks.BISMUTH_WALL.get(), blockTexture(ModBlocks.BISMUTH_BLOCK.get()));
        doorBlockWithRenderType(ModBlocks.BISMUTH_DOOR.get(), modLoc("block/bismuth_door_bottom"),
                modLoc("block/bismuth_door_top"), "cutout");
        trapdoorBlockWithRenderType(ModBlocks.BISMUTH_TRAPDOOR.get(),
                modLoc("block/bismuth_trapdoor"), true, "cutout");
        blockItem(ModBlocks.BISMUTH_TRAPDOOR, "_bottom");
        customLamp("bismuth", ModBlocks.BISMUTH_LAMP.get(), "" );

        //Custom fruit tree
        //blockItem(ModBlocks.RED_MALUS_LEAVES);
       // blockItem(ModBlocks.GREEN_MALUS_LEAVES);
        //blockItem(ModBlocks.YELLOW_MALUS_LEAVES);
        //blockItem(ModBlocks.HALF_MALUS_LEAVES);
        //directoryLogBlock(((RotatedPillarBlock) ModBlocks.MALUS_LOG.get()),"malus");
        //directoryAxisBlock(((RotatedPillarBlock) ModBlocks.MALUS_WOOD.get()), blockTexture(ModBlocks.MALUS_LOG.get()), directoryBlockTexture(ModBlocks.MALUS_LOG.get(), "malus"), "malus");
        //directoryLogBlock(((RotatedPillarBlock) ModBlocks.MALUS_STRIPPED_LOG.get()), "malus");
        //directoryAxisBlock(((RotatedPillarBlock) ModBlocks.MALUS_STRIPPED_WOOD.get()), blockTexture(ModBlocks.MALUS_STRIPPED_LOG.get()), blockTexture(ModBlocks.MALUS_STRIPPED_WOOD.get()), "malus");
        saplingDirectoryBlock(ModBlocks.RED_MALUS_SAPLING, "malus");
        saplingDirectoryBlock(ModBlocks.GREEN_MALUS_SAPLING, "malus");
        saplingDirectoryBlock(ModBlocks.YELLOW_MALUS_SAPLING, "malus");
        saplingDirectoryBlock(ModBlocks.HALF_MALUS_SAPLING, "malus");
        saplingDirectoryBlock(ModBlocks.CIDER_MALUS_SAPLING, "malus");
       // registerFruitLeaves(ModBlocks.MALUS_LEAVES.get(), "malus_leaves", 3, List.of("red"), "malus/malus_leaves/", List.of("malus_leaves", "flowering_malus_leaves", "red_apple_malus_leaves"));

        //millenaire
        stairsBlock(ModBlocks.MUDBRICK_STAIRS.get(), directoryBlockTexture(ModBlocks.MUDBRICK.get(), "millenaire"));
        blockItem(ModBlocks.MUDBRICK_STAIRS);
        slabBlock(ModBlocks.MUDBRICK_SLAB.get(), blockTexture(ModBlocks.MUDBRICK.get()),
                directoryBlockTexture(ModBlocks.MUDBRICK.get(), "millenaire"));
        blockItem(ModBlocks.MUDBRICK_SLAB);
        wallBlock(ModBlocks.MUDBRICK_WALL.get(), directoryBlockTexture(ModBlocks.MUDBRICK.get(), "millenaire"));
        directoryBlockWithItem(ModBlocks.ALCHEMIST_EXPLOSIVE, "millenaire");
        directoryBlockWithItem(ModBlocks.PLAIN_TIMBER_FRAME, "millenaire");
        stairsBlock(ModBlocks.TIMBER_FRAME_STAIRS.get(), directoryBlockTexture(ModBlocks.PLAIN_TIMBER_FRAME.get(),  "millenaire"));
        blockItem(ModBlocks.TIMBER_FRAME_STAIRS);
        slabBlock(ModBlocks.TIMBER_FRAME_SLAB.get(), blockTexture(ModBlocks.PLAIN_TIMBER_FRAME.get()),
                directoryBlockTexture(ModBlocks.PLAIN_TIMBER_FRAME.get(), "millenaire"));
        blockItem(ModBlocks.TIMBER_FRAME_SLAB);
        directoryBlockWithItem(ModBlocks.CROSS_TIMBER_FRAME, "millenaire");
        directoryBlockWithItem(ModBlocks.GOLD_ORNAMENT, "millenaire");
        directoryBlockWithItem(ModBlocks.BYZANTINE_MOSAIC, "millenaire");
        directoryBlockWithItem(ModBlocks.BYZANTINE_FRESCO, "millenaire");
        directoryBlockWithItem(ModBlocks.LIGHT_BLUE_CONCRETE_BRICK, "millenaire");
        directoryBlockWithItem(ModBlocks.LIGHT_BLUE_CHISELED_CONCRETE, "millenaire");
        directoryBlockWithItem(ModBlocks.MILL_DIRT_WALL, "millenaire");
        directoryBlockWithItem(ModBlocks.SILVER_PAINTED_BRICK, "millenaire");
        stairsBlock(ModBlocks.SILVER_PAINTED_STAIRS.get(), directoryBlockTexture(ModBlocks.SILVER_PAINTED_BRICK.get(),  "millenaire"));
        blockItem(ModBlocks.SILVER_PAINTED_STAIRS);
        blockItem(ModBlocks.SILVER_DECORATED_BRICK);
        slabBlock(ModBlocks.SILVER_PAINTED_SLAB.get(), blockTexture(ModBlocks.SILVER_PAINTED_BRICK.get()),
                directoryBlockTexture(ModBlocks.SILVER_PAINTED_BRICK.get(), "millenaire"));
        blockItem(ModBlocks.SILVER_PAINTED_SLAB);
        wallBlock(ModBlocks.SILVER_PAINTED_WALL.get(), directoryBlockTexture(ModBlocks.SILVER_PAINTED_BRICK.get(), "millenaire"));
        directoryBlockWithItem(ModBlocks.RED_PAINTED_BRICK, "millenaire");
        stairsBlock(ModBlocks.RED_PAINTED_STAIRS.get(), directoryBlockTexture(ModBlocks.RED_PAINTED_BRICK.get(), "millenaire"));
        blockItem(ModBlocks.RED_PAINTED_STAIRS);
        blockItem(ModBlocks.RED_DECORATED_BRICK);
        slabBlock(ModBlocks.RED_PAINTED_SLAB.get(), blockTexture(ModBlocks.RED_PAINTED_BRICK.get()),
                directoryBlockTexture(ModBlocks.RED_PAINTED_BRICK.get(), "millenaire"));
        blockItem(ModBlocks.RED_PAINTED_SLAB);
        wallBlock(ModBlocks.RED_PAINTED_WALL.get(), directoryBlockTexture(ModBlocks.RED_PAINTED_BRICK.get(), "millenaire"));
        directoryBlockWithItem(ModBlocks.WHITE_PAINTED_BRICK, "millenaire");
        stairsBlock(ModBlocks.WHITE_PAINTED_STAIRS.get(),  directoryBlockTexture(ModBlocks.WHITE_PAINTED_BRICK.get(),  "millenaire"));
        blockItem(ModBlocks.WHITE_PAINTED_STAIRS);
        blockItem(ModBlocks.WHITE_DECORATED_BRICK);
        slabBlock(ModBlocks.WHITE_PAINTED_SLAB.get(), blockTexture(ModBlocks.WHITE_PAINTED_BRICK.get()),
                directoryBlockTexture(ModBlocks.WHITE_PAINTED_BRICK.get(), "millenaire"));
        blockItem(ModBlocks.WHITE_PAINTED_SLAB);
        wallBlock(ModBlocks.WHITE_PAINTED_WALL.get(), directoryBlockTexture(ModBlocks.WHITE_PAINTED_BRICK.get(), "millenaire"));
        directoryBlockWithItem(ModBlocks.CYAN_PAINTED_BRICK, "millenaire");
        stairsBlock(ModBlocks.CYAN_PAINTED_STAIRS.get(), directoryBlockTexture(ModBlocks.CYAN_PAINTED_BRICK.get(),  "millenaire"));
        blockItem(ModBlocks.CYAN_PAINTED_STAIRS);
        blockItem(ModBlocks.CYAN_DECORATED_BRICK);
        slabBlock(ModBlocks.CYAN_PAINTED_SLAB.get(), blockTexture(ModBlocks.CYAN_PAINTED_BRICK.get()),
                directoryBlockTexture(ModBlocks.CYAN_PAINTED_BRICK.get(), "millenaire"));
        blockItem(ModBlocks.CYAN_PAINTED_SLAB);
        wallBlock(ModBlocks.CYAN_PAINTED_WALL.get(), directoryBlockTexture(ModBlocks.CYAN_PAINTED_BRICK.get(), "millenaire"));
        directoryBlockWithItem(ModBlocks.BLACK_PAINTED_BRICK, "millenaire");
        stairsBlock(ModBlocks.BLACK_PAINTED_STAIRS.get(), directoryBlockTexture(ModBlocks.BLACK_PAINTED_BRICK.get(),  "millenaire"));
        blockItem(ModBlocks.BLACK_PAINTED_STAIRS);
        blockItem(ModBlocks.BLACK_DECORATED_BRICK);
        slabBlock(ModBlocks.BLACK_PAINTED_SLAB.get(), blockTexture(ModBlocks.BLACK_PAINTED_BRICK.get()),
                directoryBlockTexture(ModBlocks.BLACK_PAINTED_BRICK.get(), "millenaire"));
        blockItem(ModBlocks.BLACK_PAINTED_SLAB);
        wallBlock(ModBlocks.BLACK_PAINTED_WALL.get(), directoryBlockTexture(ModBlocks.BLACK_PAINTED_BRICK.get(), "millenaire"));
        directoryBlockWithItem(ModBlocks.YELLOW_PAINTED_BRICK, "millenaire");
        stairsBlock(ModBlocks.YELLOW_PAINTED_STAIRS.get(), directoryBlockTexture(ModBlocks.YELLOW_PAINTED_BRICK.get(),  "millenaire"));
        blockItem(ModBlocks.YELLOW_PAINTED_STAIRS);
        blockItem(ModBlocks.YELLOW_DECORATED_BRICK);
        slabBlock(ModBlocks.YELLOW_PAINTED_SLAB.get(), blockTexture(ModBlocks.YELLOW_PAINTED_BRICK.get()),
                directoryBlockTexture(ModBlocks.YELLOW_PAINTED_BRICK.get(), "millenaire"));
        blockItem(ModBlocks.YELLOW_PAINTED_SLAB);
        wallBlock(ModBlocks.YELLOW_PAINTED_WALL.get(), directoryBlockTexture(ModBlocks.YELLOW_PAINTED_BRICK.get(), "millenaire"));
        directoryBlockWithItem(ModBlocks.GREEN_PAINTED_BRICK, "millenaire");
        stairsBlock(ModBlocks.GREEN_PAINTED_STAIRS.get(), directoryBlockTexture(ModBlocks.GREEN_PAINTED_BRICK.get(),  "millenaire"));
        blockItem(ModBlocks.GREEN_PAINTED_STAIRS);
        blockItem(ModBlocks.GREEN_DECORATED_BRICK);
        slabBlock(ModBlocks.GREEN_PAINTED_SLAB.get(), blockTexture(ModBlocks.GREEN_PAINTED_BRICK.get()),
                directoryBlockTexture(ModBlocks.GREEN_PAINTED_BRICK.get(), "millenaire"));
        blockItem(ModBlocks.GREEN_PAINTED_SLAB);
        wallBlock(ModBlocks.GREEN_PAINTED_WALL.get(), directoryBlockTexture(ModBlocks.GREEN_PAINTED_BRICK.get(), "millenaire"));
        directoryBlockWithItem(ModBlocks.BROWN_PAINTED_BRICK, "millenaire");
        stairsBlock(ModBlocks.BROWN_PAINTED_STAIRS.get(), directoryBlockTexture(ModBlocks.BROWN_PAINTED_BRICK.get(),  "millenaire"));
        blockItem(ModBlocks.BROWN_PAINTED_STAIRS);
        blockItem(ModBlocks.BROWN_DECORATED_BRICK);
        slabBlock(ModBlocks.BROWN_PAINTED_SLAB.get(), blockTexture(ModBlocks.BROWN_PAINTED_BRICK.get()),
                directoryBlockTexture(ModBlocks.BROWN_PAINTED_BRICK.get(), "millenaire"));
        blockItem(ModBlocks.BROWN_PAINTED_SLAB);
        wallBlock(ModBlocks.BROWN_PAINTED_WALL.get(), directoryBlockTexture(ModBlocks.BROWN_PAINTED_BRICK.get(), "millenaire"));
        directoryBlockWithItem(ModBlocks.LIGHT_BLUE_PAINTED_BRICK, "millenaire");
        stairsBlock(ModBlocks.LIGHT_BLUE_PAINTED_STAIRS.get(), directoryBlockTexture(ModBlocks.LIGHT_BLUE_PAINTED_BRICK.get(), "millenaire"));
        blockItem(ModBlocks.LIGHT_BLUE_PAINTED_STAIRS);
        blockItem(ModBlocks.LIGHT_BLUE_DECORATED_BRICK);
        slabBlock(ModBlocks.LIGHT_BLUE_PAINTED_SLAB.get(), blockTexture(ModBlocks.LIGHT_BLUE_PAINTED_BRICK.get()),
                directoryBlockTexture(ModBlocks.LIGHT_BLUE_PAINTED_BRICK.get(), "millenaire"));
        blockItem(ModBlocks.LIGHT_BLUE_PAINTED_SLAB);
        wallBlock(ModBlocks.LIGHT_BLUE_PAINTED_WALL.get(), directoryBlockTexture(ModBlocks.LIGHT_BLUE_PAINTED_BRICK.get(), "millenaire"));
        directoryBlockWithItem(ModBlocks.PINK_PAINTED_BRICK, "millenaire");
        stairsBlock(ModBlocks.PINK_PAINTED_STAIRS.get(), directoryBlockTexture(ModBlocks.PINK_PAINTED_BRICK.get(),  "millenaire"));
        blockItem(ModBlocks.PINK_PAINTED_STAIRS);
        blockItem(ModBlocks.PINK_DECORATED_BRICK);
        slabBlock(ModBlocks.PINK_PAINTED_SLAB.get(), blockTexture(ModBlocks.PINK_PAINTED_BRICK.get()),
                directoryBlockTexture(ModBlocks.PINK_PAINTED_BRICK.get(), "millenaire"));
        blockItem(ModBlocks.PINK_PAINTED_SLAB);
        wallBlock(ModBlocks.PINK_PAINTED_WALL.get(), directoryBlockTexture(ModBlocks.PINK_PAINTED_BRICK.get(), "millenaire"));
        directoryBlockWithItem(ModBlocks.GRAY_PAINTED_BRICK, "millenaire");
        stairsBlock(ModBlocks.GRAY_PAINTED_STAIRS.get(), directoryBlockTexture(ModBlocks.GRAY_PAINTED_BRICK.get(),  "millenaire"));
        blockItem(ModBlocks.GRAY_PAINTED_STAIRS);
        blockItem(ModBlocks.GRAY_DECORATED_BRICK);
        slabBlock(ModBlocks.GRAY_PAINTED_SLAB.get(), blockTexture(ModBlocks.GRAY_PAINTED_BRICK.get()),
                directoryBlockTexture(ModBlocks.GRAY_PAINTED_BRICK.get(), "millenaire"));
        blockItem(ModBlocks.GRAY_PAINTED_SLAB);
        wallBlock(ModBlocks.GRAY_PAINTED_WALL.get(), directoryBlockTexture(ModBlocks.GRAY_PAINTED_BRICK.get(), "millenaire"));
        directoryBlockWithItem(ModBlocks.BLUE_PAINTED_BRICK, "millenaire");
        stairsBlock(ModBlocks.BLUE_PAINTED_STAIRS.get(), directoryBlockTexture(ModBlocks.BLUE_PAINTED_BRICK.get(),  "millenaire"));
        blockItem(ModBlocks.BLUE_PAINTED_STAIRS);
        blockItem(ModBlocks.BLUE_DECORATED_BRICK);
        slabBlock(ModBlocks.BLUE_PAINTED_SLAB.get(), blockTexture(ModBlocks.BLUE_PAINTED_BRICK.get()),
                directoryBlockTexture(ModBlocks.BLUE_PAINTED_BRICK.get(), "millenaire"));
        blockItem(ModBlocks.BLUE_PAINTED_SLAB);
        wallBlock(ModBlocks.BLUE_PAINTED_WALL.get(), directoryBlockTexture(ModBlocks.BLUE_PAINTED_BRICK.get(), "millenaire"));
        directoryBlockWithItem(ModBlocks.ORANGE_PAINTED_BRICK, "millenaire");
        stairsBlock(ModBlocks.ORANGE_PAINTED_STAIRS.get(), directoryBlockTexture(ModBlocks.ORANGE_PAINTED_BRICK.get(),  "millenaire"));
        blockItem(ModBlocks.ORANGE_PAINTED_STAIRS);
        blockItem(ModBlocks.ORANGE_DECORATED_BRICK);
        slabBlock(ModBlocks.ORANGE_PAINTED_SLAB.get(), blockTexture(ModBlocks.ORANGE_PAINTED_BRICK.get()),
                directoryBlockTexture(ModBlocks.ORANGE_PAINTED_BRICK.get(), "millenaire"));
        blockItem(ModBlocks.ORANGE_PAINTED_SLAB);
        wallBlock(ModBlocks.ORANGE_PAINTED_WALL.get(), directoryBlockTexture(ModBlocks.ORANGE_PAINTED_BRICK.get(), "millenaire"));
        directoryBlockWithItem(ModBlocks.LIME_PAINTED_BRICK, "millenaire");
        stairsBlock(ModBlocks.LIME_PAINTED_STAIRS.get(), directoryBlockTexture(ModBlocks.LIME_PAINTED_BRICK.get(),  "millenaire"));
        blockItem(ModBlocks.LIME_PAINTED_STAIRS);
        blockItem(ModBlocks.LIME_DECORATED_BRICK);
        slabBlock(ModBlocks.LIME_PAINTED_SLAB.get(), blockTexture(ModBlocks.LIME_PAINTED_BRICK.get()),
                directoryBlockTexture(ModBlocks.LIME_PAINTED_BRICK.get(),  "millenaire"));
        blockItem(ModBlocks.LIME_PAINTED_SLAB);
        wallBlock(ModBlocks.LIME_PAINTED_WALL.get(), directoryBlockTexture(ModBlocks.LIME_PAINTED_BRICK.get(), "millenaire"));
        directoryBlockWithItem(ModBlocks.PURPLE_PAINTED_BRICK, "millenaire");
        stairsBlock(ModBlocks.PURPLE_PAINTED_STAIRS.get(), directoryBlockTexture(ModBlocks.PURPLE_PAINTED_BRICK.get(), "millenaire"));
        blockItem(ModBlocks.PURPLE_PAINTED_STAIRS);
        blockItem(ModBlocks.PURPLE_DECORATED_BRICK);
        slabBlock(ModBlocks.PURPLE_PAINTED_SLAB.get(), blockTexture(ModBlocks.PURPLE_PAINTED_BRICK.get()),
                directoryBlockTexture(ModBlocks.PURPLE_PAINTED_BRICK.get(), "millenaire"));
        blockItem(ModBlocks.PURPLE_PAINTED_SLAB);
        wallBlock(ModBlocks.PURPLE_PAINTED_WALL.get(), directoryBlockTexture(ModBlocks.PURPLE_PAINTED_BRICK.get(), "millenaire"));
        directoryBlockWithItem(ModBlocks.MAGENTA_PAINTED_BRICK, "millenaire");
        stairsBlock(ModBlocks.MAGENTA_PAINTED_STAIRS.get(), directoryBlockTexture(ModBlocks.MAGENTA_PAINTED_BRICK.get(), "millenaire"));
        blockItem(ModBlocks.MAGENTA_PAINTED_STAIRS);
        blockItem(ModBlocks.MAGENTA_DECORATED_BRICK);
        slabBlock(ModBlocks.MAGENTA_PAINTED_SLAB.get(), blockTexture(ModBlocks.MAGENTA_PAINTED_BRICK.get()),
                directoryBlockTexture(ModBlocks.MAGENTA_PAINTED_BRICK.get(), "millenaire"));
        blockItem(ModBlocks.MAGENTA_PAINTED_SLAB);
        wallBlock(ModBlocks.MAGENTA_PAINTED_WALL.get(), directoryBlockTexture(ModBlocks.MAGENTA_PAINTED_BRICK.get(), "millenaire"));
        directoryBlockWithItem(ModBlocks.SMOOTH_MUDBRICK, "millenaire");
        directoryBlockWithItem(ModBlocks.DECORATED_MUDBRICK, "millenaire");
        directoryBlockWithItem(ModBlocks.ORNAMENTED_MUDBRICK, "millenaire");
        //directoryBlockWithItem(ModBlocks.CARVED_SANDSTONE, "millenaire");
        //stairsBlock(ModBlocks.CARVED_SANDSTONE_STAIRS.get(), directoryBlockTexture(ModBlocks.CARVED_SANDSTONE.get(),  "millenaire"));
        //blockItem(ModBlocks.CARVED_SANDSTONE_STAIRS);
        //directoryBlockWithItem(ModBlocks.CARVED_RED_SANDSTONE, "millenaire");
        //stairsBlock(ModBlocks.CARVED_RED_SANDSTONE_STAIRS.get(), directoryBlockTexture(ModBlocks.CARVED_RED_SANDSTONE.get(),  "millenaire"));
        //blockItem(ModBlocks.CARVED_RED_SANDSTONE_STAIRS);
        //directoryBlockWithItem(ModBlocks.CARVED_OCHRE_SANDSTONE, "millenaire");
        //stairsBlock(ModBlocks.CARVED_OCHRE_SANDSTONE_STAIRS.get(), directoryBlockTexture(ModBlocks.CARVED_OCHRE_SANDSTONE.get(),  "millenaire"));
        //blockItem(ModBlocks.CARVED_OCHRE_SANDSTONE_STAIRS);
        //directoryBlockWithItem(ModBlocks.BYZANTINE_TILES, "millenaire");
        directoryBlockWithItem(ModBlocks.ICE_BRICK, "millenaire");
        directoryBlockWithItem(ModBlocks.SNOW_BRICK, "millenaire");
        //directoryBlockWithItem(ModBlocks.GRAY_TILES, "millenaire");
        //directoryBlockWithItem(ModBlocks.GREEN_TILES, "millenaire");
        //directoryBlockWithItem(ModBlocks.BROWN_TILES, "millenaire");
        directoryBlockWithItem(ModBlocks.RED_BLUE_SQUARE_STAINED_GLASS_WINDOWS, "millenaire");
        directoryBlockWithItem(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_CENTER, "millenaire");
        directoryBlockWithItem(ModBlocks.GREEN_BLUE_SQUARE_STAINED_GLASS_WINDOWS, "millenaire");

        makeCrop((ModCropBlock) ModBlocks.MILLENAIRE_RICE_CROP.get(), "millenaire_rice_crop",
                "millenaire/millenaire_rice_crop");
        makeCrop((ModCropBlock) ModBlocks.TURMERIC_CROP.get(), "turmeric_crop",
                "millenaire/turmeric");
        makeCrop((ModCropBlock) ModBlocks.MAIZE_CROP.get(), "maize_crop",
                "millenaire/maize");

    }

    // helper for normal blocks
    private void blockWithItem(DeferredBlock<?> deferredBlock) {
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }

    //helper for lamp block
    private void customLamp(String name, Block block ,String directory) {
        if(directory.equals("")) {
            getVariantBuilder(block).forAllStates(state -> {
                if (state.getValue(LampBlock.CLICKED)) {
                    return new ConfiguredModel[]{new ConfiguredModel(models().cubeAll(name + "_lamp_on",
                            ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID, "block/" + name +
                                    "_lamp_on")))};
                } else {
                    return new ConfiguredModel[]{new ConfiguredModel(models().cubeAll(name +"_lamp_off",
                            ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID, "block/" + name +
                                    "_lamp_off")))};
                }
            });

            simpleBlockItem(block, models().cubeAll(name + "_lamp_on",
                    ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID, "block/" + name + "_lamp_on")));
        } else {
            getVariantBuilder(block).forAllStates(state -> {
                if (state.getValue(LampBlock.CLICKED)) {
                    return new ConfiguredModel[]{new ConfiguredModel(models().cubeAll(name + "_lamp_on",
                            ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID, "block/" + directory + "/"
                                    + name + "_lamp_on")))};
                } else {
                    return new ConfiguredModel[]{new ConfiguredModel(models().cubeAll(name + "_lamp_off",
                            ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID, "block/" + directory + "/"
                                    + name + "_lamp_off")))};
                }
            });

            simpleBlockItem(block, models().cubeAll(name + "_lamp_on",
                    ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID, "block/" + directory + "/"
                            + name + "_lamp_on")));
        }
    }

    // helpers for normal block with texture in an other package
    private void directoryBlockWithItem(DeferredBlock<?> deferredBlock, String directory) {
        simpleBlockWithItem(deferredBlock.get(), directoryCubeAll(deferredBlock.get(), directory));
    }

    public ModelFile directoryCubeAll(Block block, String directory) {
        return this.models().cubeAll(this.name(block), this.directoryBlockTexture(block, directory));
    }

    public ResourceLocation directoryBlockTexture(Block block, String directory) {
        ResourceLocation name = this.key(block);
        return ResourceLocation.fromNamespaceAndPath(name.getNamespace(), "block/"+ directory +"/" + name.getPath());
    }

    private void blockItem(DeferredBlock<?> deferredBlock) {
        simpleBlockItem(deferredBlock.get(), new ModelFile.UncheckedModelFile("simplemod:block/" + deferredBlock.getId().getPath()));
    }

    private void blockItem(DeferredBlock<?> deferredBlock, String appendix) {
        simpleBlockItem(deferredBlock.get(), new ModelFile.UncheckedModelFile("simplemod:block/" + deferredBlock.getId().getPath() + appendix));
    }

    private String name(Block block) {
        return this.key(block).getPath();
    }

    private ResourceLocation key(Block block) {
        return BuiltInRegistries.BLOCK.getKey(block);
    }

    //crop blockstate helper
    public void makeCrop(ModCropBlock block, String modelName, String textureName) {
        Function<BlockState, ConfiguredModel[]> function = state -> states(state, block, modelName, textureName);
        getVariantBuilder(block).forAllStates(function);
    }

    private ConfiguredModel[] states(BlockState state, ModCropBlock block, String modelName, String textureName) {
        IntegerProperty ageProperty = block.getAgeProperty();
        int age = state.getValue(ageProperty);

        ConfiguredModel[] models = new ConfiguredModel[1];
        models[0] = new ConfiguredModel(models()
                .crop(modelName + age, ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID, "block/" + textureName + age))
                .renderType("cutout"));

        return models;
    }

    // registers blockstates for the custom fruit block
    private void registerFruitLeaves(Block block, String name, int maxAge, List<String> variants, String directory, List<String> textureNames) {
        // Define IntegerProperties with correct ranges
        IntegerProperty ageProperty = IntegerProperty.create("age", 0, maxAge);
        IntegerProperty variantProperty = IntegerProperty.create("variant", 0, variants.size() - 1);
        VariantBlockStateBuilder builder = getVariantBuilder(block);

        String dir = directory.endsWith("/") ? directory : directory + "/";

        for (int age = 0; age <= maxAge; age++) {
            for (int variant = 0; variant < variants.size(); variant++) {
                String modelName = name + "_stage" + age + "_" + variants.get(variant);
                String texturePath = "block/" + dir + textureNames.get(age);
                builder.partialState()
                        .with(ageProperty, age)
                        .with(variantProperty, variant)
                        .modelForState()
                        .modelFile(models().withExistingParent(modelName, modLoc(texturePath)))
                        .addModel();
            }
        }
    }

    // Logs and Wood with directory
    public void directoryLogBlock(RotatedPillarBlock block, String directory) {
        this.directoryAxisBlock(block, this.directoryBlockTexture(block, directory), this.dirExtend(this.directoryBlockTexture(block, directory), "_top"), directory);
    }

    public void directoryAxisBlock(RotatedPillarBlock block, ResourceLocation side, ResourceLocation end, String directory) {
        this.axisBlock(block, (ModelFile)this.models().cubeColumn(this.name(block), side, end), (ModelFile)this.models().cubeColumnHorizontal(this.name(block) + "_horizontal", side, end));
    }

    private ResourceLocation dirExtend(ResourceLocation rl, String suffix) {
        String var10000 = rl.getNamespace();
        String var10001 = rl.getPath();
        return ResourceLocation.fromNamespaceAndPath(var10000, var10001 + suffix);
    }

    private void saplingDirectoryBlock(DeferredBlock<Block> blockRegistryObject, String directory) {
        simpleBlock(blockRegistryObject.get(),
                models().cross(BuiltInRegistries.BLOCK.getKey(blockRegistryObject.get()).getPath(), directoryBlockTexture(blockRegistryObject.get(), directory)).renderType("cutout"));
    }

}
