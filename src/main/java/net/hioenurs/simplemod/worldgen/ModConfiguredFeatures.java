package net.hioenurs.simplemod.worldgen;

import net.hioenurs.simplemod.SimpleMod;
import net.hioenurs.simplemod.block.ModBlocks;
import net.hioenurs.simplemod.block.custom.FruitLeaves;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;

public class ModConfiguredFeatures {

    public static final ResourceKey<ConfiguredFeature<?, ?>> RED_MALUS_KEY = registerKey("red_malus");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GREEN_MALUS_KEY = registerKey("green_malus");
    public static final ResourceKey<ConfiguredFeature<?, ?>> YELLOW_MALUS_KEY = registerKey("yellow_malus");
    public static final ResourceKey<ConfiguredFeature<?, ?>> HALF_MALUS_KEY = registerKey("half_malus");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CIDER_MALUS_KEY = registerKey("cider_malus");

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        treeInit(context, RED_MALUS_KEY, ModBlocks.MALUS_LOG.get(), ModBlocks.RED_MALUS_LEAVES.get());
        treeInit(context, GREEN_MALUS_KEY, ModBlocks.MALUS_LOG.get(), ModBlocks.GREEN_MALUS_LEAVES.get());
        treeInit(context, YELLOW_MALUS_KEY, ModBlocks.MALUS_LOG.get(), ModBlocks.YELLOW_MALUS_LEAVES.get());
        treeInit(context, HALF_MALUS_KEY, ModBlocks.MALUS_LOG.get(), ModBlocks.HALF_MALUS_LEAVES.get());
        treeInit(context, CIDER_MALUS_KEY, ModBlocks.MALUS_LOG.get(), ModBlocks.CIDER_MALUS_LEAVES.get());
    }

    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID, name));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void  register(BootstrapContext<ConfiguredFeature<?, ?>> context,
                                                                                           ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }

    public static void treeInit(BootstrapContext<ConfiguredFeature<?, ?>> context,
                                ResourceKey<ConfiguredFeature<?, ?>> key,
                                Block log, Block leaves) {

        BlockState state = leaves.defaultBlockState().setValue(FruitLeaves.DISTANCE, 7);

        register(context, key, Feature.TREE, new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(log),
                new StraightTrunkPlacer(4, 2, 0),
                BlockStateProvider.simple(state),
                new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
                new TwoLayersFeatureSize(1, 1, 0)).ignoreVines().build());

    }
}
