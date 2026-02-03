package net.hioenurs.simplemod.worldgen;

import net.hioenurs.simplemod.SimpleMod;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.List;

public class ModBiomeModifiers {

    public static final ResourceKey<BiomeModifier> ADD_TREE_RED_MALUS = registerKey("add_tree_red_malus");
    public static final ResourceKey<BiomeModifier> ADD_TREE_GREEN_MALUS = registerKey("add_tree_green_malus");
    public static final ResourceKey<BiomeModifier> ADD_TREE_YELLOW_MALUS = registerKey("add_tree_yellow_malus");
    public static final ResourceKey<BiomeModifier> ADD_TREE_HALF_MALUS = registerKey("add_tree_half_malus");
    public static final ResourceKey<BiomeModifier> ADD_TREE_CIDER_MALUS = registerKey("add_tree_cider_malus");

    public static void bootstrap(BootstrapContext<BiomeModifier> context) {
        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        var biomes = context.lookup(Registries.BIOME);

        treeRegister(context, ADD_TREE_RED_MALUS, List.of(Biomes.PLAINS, Biomes.SAVANNA), ModPlacedFeatures.RED_MALUS_PLACED);
        treeRegister(context, ADD_TREE_GREEN_MALUS, List.of(Biomes.PLAINS, Biomes.TAIGA), ModPlacedFeatures.GREEN_MALUS_PLACED);
        treeRegister(context, ADD_TREE_YELLOW_MALUS, List.of(Biomes.PLAINS, Biomes.JUNGLE), ModPlacedFeatures.YELLOW_MALUS_PLACED);
        treeRegister(context, ADD_TREE_HALF_MALUS, List.of(Biomes.PLAINS, Biomes.FOREST), ModPlacedFeatures.HALF_MALUS_PLACED);
        treeRegister(context, ADD_TREE_CIDER_MALUS, List.of(Biomes.TAIGA, Biomes.SNOWY_TAIGA, Biomes.FOREST),  ModPlacedFeatures.CIDER_MALUS_PLACED);
    }

    private static ResourceKey<BiomeModifier> registerKey(String name) {
        return ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID, name));
    }

    public static void treeRegister(BootstrapContext<BiomeModifier> context, ResourceKey<BiomeModifier> key,
                                    List<ResourceKey<Biome>> biomesList,  ResourceKey<PlacedFeature> placedKey) {
        var biomes = context.lookup(Registries.BIOME);
        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);

        List<Holder<Biome>> biomeHolders = new java.util.ArrayList<>();
        for (ResourceKey<Biome> k : biomesList) {
            biomeHolders.add(biomes.getOrThrow(k)); // implicit upcast
        }

        context.register(key, new BiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(biomeHolders),
                HolderSet.direct(placedFeatures.getOrThrow(placedKey)),
                GenerationStep.Decoration.VEGETAL_DECORATION
        ));
    }
}
