package net.hioenurs.simplemod.worldgen.tree;

import net.hioenurs.simplemod.SimpleMod;
import net.hioenurs.simplemod.worldgen.ModConfiguredFeatures;
import net.minecraft.world.level.block.grower.TreeGrower;

import java.util.Optional;

public class ModTreeGrowers {
    public static final TreeGrower RED_MALUS = new TreeGrower(SimpleMod.MODID + ":red_malus",
            Optional.empty(), Optional.of(ModConfiguredFeatures.RED_MALUS_KEY),
            Optional.empty());

    public static final TreeGrower GREEN_MALUS = new TreeGrower(SimpleMod.MODID + ":green_malus",
            Optional.empty(), Optional.of(ModConfiguredFeatures.GREEN_MALUS_KEY),
            Optional.empty());

    public static final TreeGrower YELLOW_MALUS = new TreeGrower(SimpleMod.MODID + ":yellow_malus",
            Optional.empty(), Optional.of(ModConfiguredFeatures.YELLOW_MALUS_KEY),
            Optional.empty());

    public static final TreeGrower HALF_MALUS = new TreeGrower(SimpleMod.MODID + ":half_malus",
            Optional.empty(), Optional.of(ModConfiguredFeatures.HALF_MALUS_KEY),
            Optional.empty());

    public static final TreeGrower CIDER_MALUS = new TreeGrower(SimpleMod.MODID + ":cider_malus",
            Optional.empty(), Optional.of(ModConfiguredFeatures.CIDER_MALUS_KEY),
            Optional.empty());
}
