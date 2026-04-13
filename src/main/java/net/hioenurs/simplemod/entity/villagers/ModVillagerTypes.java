package net.hioenurs.simplemod.entity.villagers;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.npc.VillagerType;

public class ModVillagerTypes {
    public static final ResourceKey<VillagerType> OCEAN = ResourceKey.create(
            Registries.VILLAGER_TYPE, ResourceLocation.fromNamespaceAndPath("simplemod", "ocean")
    );
}
