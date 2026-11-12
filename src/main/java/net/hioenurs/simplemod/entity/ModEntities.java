package net.hioenurs.simplemod.entity;

import net.hioenurs.simplemod.SimpleMod;
import net.hioenurs.simplemod.block.ModBlocks;
import net.hioenurs.simplemod.entity.animals.BeaverEntity;
import net.hioenurs.simplemod.entity.block_entity.MillBedBlockEntity;
import net.hioenurs.simplemod.entity.custom.*;
import net.hioenurs.simplemod.entity.villagers.guards.ArcherVillager;
import net.hioenurs.simplemod.entity.villagers.guards.GuardVillager;
import net.hioenurs.simplemod.entity.villagers.guards.LumberjackVillager;
import net.hioenurs.simplemod.entity.villagers.guards.SwordmanVillager;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {

    // Entities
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

    public static final Supplier<EntityType<BeaverEntity>> BEAVER = ENTITY_TYPES.register("beaver",
            () -> EntityType.Builder.of(BeaverEntity::new, MobCategory.CREATURE).sized(1.0f, 1.0f).build("beaver"));


    // Block Entities
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, SimpleMod.MODID);
    // Binds our block entity to both our Thatch and Charpoy bed blocks
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MillBedBlockEntity>> MILL_BED =
            BLOCK_ENTITIES.register("mill_bed", () -> BlockEntityType.Builder.of(
                    MillBedBlockEntity::new,
                    ModBlocks.THATCH_BED.get(),
                    ModBlocks.CHARPOY_BED.get()
            ).build(null));


    public static void register(IEventBus bus) {
                ENTITY_TYPES.register(bus);
                BLOCK_ENTITIES.register(bus);
            }
}
