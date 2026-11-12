package net.hioenurs.simplemod;

import com.mojang.logging.LogUtils;
import net.hioenurs.simplemod.block.ModBlocks;
import net.hioenurs.simplemod.block.entity.FirePitEntity;
import net.hioenurs.simplemod.block.entity.ModBlockEntities;
import net.hioenurs.simplemod.component.ModDataComponents;
import net.hioenurs.simplemod.entity.ModEntities;
import net.hioenurs.simplemod.event.BounceHandler;
import net.hioenurs.simplemod.item.ModCreativeModeTabs;
import net.hioenurs.simplemod.item.ModItems;
import net.hioenurs.simplemod.screen.ModMenuTypes;
import net.hioenurs.simplemod.util.BuildManager;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(SimpleMod.MODID)
public class SimpleMod {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "simplemod";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();
    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public SimpleMod(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);
        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);
        NeoForge.EVENT_BUS.addListener(BuildManager::onServerTick);

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModCreativeModeTabs.register(modEventBus);

        ModDataComponents.register(modEventBus);
        ModEntities.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModMenuTypes.register(modEventBus);


        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register gameplay logic (events)
        BounceHandler.init();

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(FMLCommonSetupEvent event) {

    }


    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.CHISEL);
            event.accept(ModItems.METAL_DETECTOR);
            event.accept(ModItems.LAVA_DETECTOR);
            event.accept(ModItems.WATER_DETECTOR);
            event.accept(ModItems.HEARTH_STONE);
            event.accept(ModItems.PAINT_BRUSH);
            event.accept(ModItems.STONE_HAMMER);
            event.accept(ModItems.STRUCTURE_BUILDER);
        }

        if(event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(ModBlocks.BISMUTH_BLOCK);
        }

        if(event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
            event.accept(ModItems.GREEN_APPLE);
            event.accept(ModItems.YELLOW_APPLE);
            event.accept(ModItems.HALF_APPLE);
        }

        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.ALLIANCE_LOGO_BANNER_PATTERN);
            event.accept(ModItems.HORDE_LOGO_BANNER_PATTERN);
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }
}
