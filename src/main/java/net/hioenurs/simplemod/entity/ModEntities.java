package net.hioenurs.simplemod.entity;

import net.hioenurs.simplemod.SimpleMod;
import net.hioenurs.simplemod.entity.custom.*;
import net.hioenurs.simplemod.entity.villagers.guards.ArcherVillager;
import net.hioenurs.simplemod.entity.villagers.guards.GuardVillager;
import net.hioenurs.simplemod.entity.villagers.guards.LumberjackVillager;
import net.hioenurs.simplemod.entity.villagers.guards.SwordmanVillager;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, SimpleMod.MODID);

    public static final Supplier<EntityType<BuilderEntity>> BUILDER = ENTITY_TYPES.register("builder",
            () -> EntityType.Builder.of(BuilderEntity:: new, MobCategory.MISC).sized(0.6f, 1.8f).build("builder"));

    public static final Supplier<EntityType<GuardVillager>> GUARD_VILLAGER = ENTITY_TYPES.register("guard_villager",
            () -> EntityType.Builder.of(GuardVillager::new, MobCategory.MISC).sized(0.6F, 1.95F).eyeHeight(1.62F).clientTrackingRange(10).build("guard_villager"));

    public static final Supplier<EntityType<SwordmanVillager>> SWORDMAN_VILLAGER = ENTITY_TYPES.register("swordman_villager",
            () -> EntityType.Builder.of(SwordmanVillager::new, MobCategory.MISC).sized(0.6F, 1.95F).eyeHeight(1.62F).clientTrackingRange(10).build("swordman_villager"));

    public static final Supplier<EntityType<LumberjackVillager>> LUMBERJACK_VILLAGER = ENTITY_TYPES.register("lumberjack_villager",
            () -> EntityType.Builder.of(LumberjackVillager::new, MobCategory.MISC).sized(0.6F, 1.95F).eyeHeight(1.62F).clientTrackingRange(10).build("lumberjack_villager"));

    public static final Supplier<EntityType<ArcherVillager>> ARCHER_VILLAGER = ENTITY_TYPES.register("archer_villager",
            () -> EntityType.Builder.of(ArcherVillager::new, MobCategory.MISC).sized(0.6F, 1.95F).eyeHeight(1.62F).clientTrackingRange(10).build("archer_villager"));

    public static void register(IEventBus bus) {
                ENTITY_TYPES.register(bus);
            }
}
