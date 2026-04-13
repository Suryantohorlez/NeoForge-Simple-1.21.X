package net.hioenurs.simplemod.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hioenurs.simplemod.entity.villagers.guards.GuardVillager;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.CustomHeadLayer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class GuardRenderer extends MobRenderer<GuardVillager, GuardIllagerModel<GuardVillager>> {

    private static final ResourceLocation PILLAGER =  ResourceLocation.fromNamespaceAndPath("simplemod","textures/entity/villager/illager_guard.png");

    public GuardRenderer(EntityRendererProvider.Context context) {
        super(context, new GuardIllagerModel(context.bakeLayer(ModelLayers.PILLAGER)), 0.5F);
        this.addLayer(new GuardBiomeLayer(this));
        this.addLayer(new CustomHeadLayer(this, context.getModelSet(), context.getItemInHandRenderer()));
        this.addLayer(new ItemInHandLayer(this, context.getItemInHandRenderer()));
    }

    protected void scale(GuardVillager livingEntity, PoseStack poseStack, float partialTickTime) {
            float f = 0.9375F;
            poseStack.scale(0.9375F, 0.9375F, 0.9375F);
    }

    @Override
    public ResourceLocation getTextureLocation(GuardVillager guardVillager) {
        return PILLAGER;
    }
}
