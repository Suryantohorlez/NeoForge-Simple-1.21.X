package net.hioenurs.simplemod.entity;

import net.hioenurs.simplemod.SimpleMod;
import net.hioenurs.simplemod.entity.custom.BuilderEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, SimpleMod.MODID);

    public static final Supplier<EntityType<BuilderEntity>> BUILDER = ENTITY_TYPES.register("builder",
            () -> EntityType.Builder.of(BuilderEntity:: new, MobCategory.MISC).sized(0.6f, 1.8f).build("builder"));

            public static void register(IEventBus bus) {
                ENTITY_TYPES.register(bus);
            }
}
