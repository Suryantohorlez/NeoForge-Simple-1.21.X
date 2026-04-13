package net.hioenurs.simplemod.event;

import net.hioenurs.simplemod.entity.villagers.ModVillagerTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.VillagerType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;

@EventBusSubscriber
public class VillagerEvents {
    @SubscribeEvent
    public static void onVillagerSpawn(EntityJoinLevelEvent event) {
        if (event.getEntity() instanceof Villager villager) {

            if (villager.level().getBiome(villager.blockPosition()).is(BiomeTags.IS_OCEAN)) {

                var registry = villager.level().registryAccess()
                        .registryOrThrow(Registries.VILLAGER_TYPE);

                VillagerType oceanType = registry.get(ModVillagerTypes.OCEAN);

                if (oceanType != null) {
                    villager.setVillagerData(
                            villager.getVillagerData().setType(oceanType)
                    );
                }
            }
        }
    }
}
