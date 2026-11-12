package net.hioenurs.simplemod.block.entity;

import net.hioenurs.simplemod.SimpleMod;
import net.hioenurs.simplemod.block.ModBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, SimpleMod.MODID);

    public static final Supplier<BlockEntityType<FirePitEntity>> FIRE_PIT_ENTITY =
            BLOCK_ENTITIES.register("inuit_fire_pit", () ->
                    BlockEntityType.Builder.of(FirePitEntity::new, ModBlocks.INUIT_FIRE_PIT.get()).build(null)
            );

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PanelEntity>> PANEL_ENTITY =
            BLOCK_ENTITIES.register("panel_entity", () ->
                    BlockEntityType.Builder.of(PanelEntity::new, ModBlocks.PANEL.get()).build(null)
            );

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
