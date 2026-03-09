package net.hioenurs.simplemod.event;

import net.hioenurs.simplemod.SimpleMod;
import net.hioenurs.simplemod.entity.ModEntities;
import net.hioenurs.simplemod.entity.client.BuilderModel;
import net.hioenurs.simplemod.entity.client.GuardIllagerModel;
import net.hioenurs.simplemod.entity.custom.BuilderEntity;
import net.hioenurs.simplemod.entity.custom.GuardIllager;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Pillager;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;

@EventBusSubscriber(modid = SimpleMod.MODID)
public class ModEventBusEvents {

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(BuilderModel.LAYER_LOCATION, BuilderModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.BUILDER.get(), BuilderEntity.createAttributes().build());
        event.put(ModEntities.GUARD_ILLAGER.get(), GuardIllager.createAttributes().build());
    }

    @SubscribeEvent
    public static void onEntityJoin(EntityJoinLevelEvent event) {

        if (event.getEntity() instanceof Pillager pillager) {

            pillager.targetSelector.addGoal(2,
                    new NearestAttackableTargetGoal<>(pillager, GuardIllager.class, true));
        }
    }
}
