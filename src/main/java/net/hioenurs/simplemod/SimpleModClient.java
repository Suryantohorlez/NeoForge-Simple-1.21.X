package net.hioenurs.simplemod;

import net.hioenurs.simplemod.block.ModBlocks;
import net.hioenurs.simplemod.block.entity.ModBlockEntities;
import net.hioenurs.simplemod.entity.ModEntities;
import net.hioenurs.simplemod.entity.animals.BeaverEntity;
import net.hioenurs.simplemod.entity.client.BeaverRenderer;
import net.hioenurs.simplemod.entity.client.BuilderRenderer;
import net.hioenurs.simplemod.entity.client.FirePitRenderer;
import net.hioenurs.simplemod.entity.client.GuardRenderer;
import net.hioenurs.simplemod.item.ModItemProperties;
import net.hioenurs.simplemod.screen.ModMenuTypes;
import net.hioenurs.simplemod.screen.custom.FirePitScreen;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.PillagerRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = SimpleMod.MODID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = SimpleMod.MODID, value = Dist.CLIENT)
public class SimpleModClient {
    public SimpleModClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        ModItemProperties.addCustomItemProperties();
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.ICE_BRICK.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.RED_BLUE_SQUARE_STAINED_GLASS_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.RED_BLUE_SQUARE_STAINED_GLASS_PANE_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GREEN_BLUE_SQUARE_STAINED_GLASS_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GREEN_BLUE_SQUARE_STAINED_GLASS_PANE_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_CENTER.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.ROSETTA_STAINED_GLASS_PANE_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_LEFT.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_LEFT_BOTTOM_CORNER.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_LEFT_TOP_CORNER.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_RIGHT.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_RIGHT_BOTTOM_CORNER.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_RIGHT_TOP_CORNER.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_TOP.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.ROSETTA_STAINED_GLASS_WINDOWS_BOTTOM.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.BLUE_STAINED_GLASS_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.BLUE_STAINED_GLASS_PANE_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.BLACK_STAINED_GLASS_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.BLACK_STAINED_GLASS_PANE_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.BROWN_STAINED_GLASS_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.BROWN_STAINED_GLASS_PANE_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.CYAN_STAINED_GLASS_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.CYAN_STAINED_GLASS_PANE_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRAY_STAINED_GLASS_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GRAY_STAINED_GLASS_PANE_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GREEN_STAINED_GLASS_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.GREEN_STAINED_GLASS_PANE_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.LIGHT_BLUE_STAINED_GLASS_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.LIGHT_BLUE_STAINED_GLASS_PANE_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.LIGHT_GRAY_STAINED_GLASS_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.LIGHT_GRAY_STAINED_GLASS_PANE_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.LIME_STAINED_GLASS_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.LIME_STAINED_GLASS_PANE_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.MAGENTA_STAINED_GLASS_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.MAGENTA_STAINED_GLASS_PANE_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.ORANGE_STAINED_GLASS_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.ORANGE_STAINED_GLASS_PANE_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.PINK_STAINED_GLASS_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.PINK_STAINED_GLASS_PANE_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.PURPLE_STAINED_GLASS_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.PURPLE_STAINED_GLASS_PANE_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.RED_STAINED_GLASS_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.RED_STAINED_GLASS_PANE_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.WHITE_STAINED_GLASS_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.WHITE_STAINED_GLASS_PANE_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.YELLOW_STAINED_GLASS_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.YELLOW_STAINED_GLASS_PANE_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.YELLOW_RED_STAINED_GLASS_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.YELLOW_RED_STAINED_GLASS_PANE_WINDOWS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.WOODEN_BARS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.DARK_WOODEN_BARS.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.PAPER_WALL.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.CARVED_INDIAN_WINDOW.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.CARVED_INDIAN_FRAME.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.CHARPOY_BED.get(), RenderType.translucent());
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.INUIT_FIRE_PIT.get(), RenderType.cutout());
        EntityRenderers.register(ModEntities.BUILDER.get(), BuilderRenderer::new);
        EntityRenderers.register(ModEntities.GUARD_VILLAGER.get(), GuardRenderer::new);
        EntityRenderers.register(ModEntities.ARCHER_VILLAGER.get(), GuardRenderer::new);
        EntityRenderers.register(ModEntities.SWORDMAN_VILLAGER.get(), GuardRenderer::new);
        EntityRenderers.register(ModEntities.LUMBERJACK_VILLAGER.get(), GuardRenderer::new);
        EntityRenderers.register(ModEntities.BEAVER.get(), BeaverRenderer::new);
    }

    @SubscribeEvent
    static void registerScreens(RegisterMenuScreensEvent event) {
        // Links your container menu data with the actual visual user interface screen
        event.register(ModMenuTypes.FIRE_PIT_MENU.get(), FirePitScreen::new);
    }

    @SubscribeEvent
    static void registerBlockEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        // Links your block entity registry to your custom 3D drawing instructions
        event.registerBlockEntityRenderer(ModBlockEntities.FIRE_PIT_ENTITY.get(), FirePitRenderer::new);
    }
}
