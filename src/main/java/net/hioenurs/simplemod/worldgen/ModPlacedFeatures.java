package net.hioenurs.simplemod.worldgen;

import net.hioenurs.simplemod.SimpleMod;
import net.hioenurs.simplemod.block.ModBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;

import java.util.List;

public class ModPlacedFeatures {

    public static final ResourceKey<PlacedFeature> RED_MALUS_PLACED = registerKey("red_malus");
    public static final ResourceKey<PlacedFeature> GREEN_MALUS_PLACED = registerKey("green_malus");
    public static final ResourceKey<PlacedFeature> YELLOW_MALUS_PLACED = registerKey("yellow_malus");
    public static final ResourceKey<PlacedFeature> HALF_MALUS_PLACED = registerKey("half_malus");
    public static final ResourceKey<PlacedFeature> CIDER_MALUS_PLACED = registerKey("cider_malus");

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        var configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);
        treeRegisterKey(context, RED_MALUS_PLACED, ModConfiguredFeatures.RED_MALUS_KEY, ModBlocks.RED_MALUS_SAPLING.get());
        treeRegisterKey(context, GREEN_MALUS_PLACED, ModConfiguredFeatures.GREEN_MALUS_KEY, ModBlocks.GREEN_MALUS_SAPLING.get());
        treeRegisterKey(context, YELLOW_MALUS_PLACED, ModConfiguredFeatures.YELLOW_MALUS_KEY, ModBlocks.YELLOW_MALUS_SAPLING.get());
        treeRegisterKey(context, HALF_MALUS_PLACED, ModConfiguredFeatures.HALF_MALUS_KEY, ModBlocks.HALF_MALUS_SAPLING.get());
        treeRegisterKey(context, CIDER_MALUS_PLACED, ModConfiguredFeatures.CIDER_MALUS_KEY, ModBlocks.CIDER_MALUS_SAPLING.get());
    }

    private static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID, name));
    }

    private static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key,
                                 Holder<ConfiguredFeature<?, ?>> configuration, List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }

    public static void treeRegisterKey(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> placedKey,
                                       ResourceKey<ConfiguredFeature<?, ?>> configuredFeatureResourceKey, Block sappling) {
        var configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);
        register(context, placedKey, configuredFeatures.getOrThrow(configuredFeatureResourceKey),
                VegetationPlacements.treePlacement(PlacementUtils.countExtra(0, 0.1f, 1),
                        sappling));
    }
}
