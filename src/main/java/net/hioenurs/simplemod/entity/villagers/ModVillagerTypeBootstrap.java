package net.hioenurs.simplemod.entity.villagers;

import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.entity.npc.VillagerType;

public class ModVillagerTypeBootstrap {
    public static void bootstrap(BootstrapContext<VillagerType> context) {
        context.register(ModVillagerTypes.OCEAN, new VillagerType("ocean"));
    }
}
