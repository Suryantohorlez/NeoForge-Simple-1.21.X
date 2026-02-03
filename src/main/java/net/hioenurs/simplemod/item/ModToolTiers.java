package net.hioenurs.simplemod.item;

import net.hioenurs.simplemod.util.ModTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

public class ModToolTiers {
    public static final Tier NORMAN = new SimpleTier(ModTags.Blocks.INCORRECT_FOR_NORMAN_TOOL,
            1561, 10.0f, 4.0f,10, () -> Ingredient.of(ModItems.STEEL_NUGGET));

    public static final Tier MAYAN = new SimpleTier(ModTags.Blocks.INCORRECT_FOR_MAYAN_TOOL,
            1561, 6.0f, 2.0f,15, () -> Ingredient.of(ModItems.STEEL_NUGGET));

    public static final Tier BYZANTINE = new SimpleTier(ModTags.Blocks.INCORRECT_FOR_BYZANTINE_TOOL,
            1561, 12.0f, 3.0f,15, () -> Ingredient.of(ModItems.BRONZE_NUGGET));

}
