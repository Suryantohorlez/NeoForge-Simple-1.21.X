package net.hioenurs.simplemod.entity.client;

import com.google.common.collect.Maps;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hioenurs.simplemod.entity.custom.GuardIllager;
import net.minecraft.Util;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.CustomHeadLayer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.npc.VillagerType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

import java.util.Map;

@OnlyIn(Dist.CLIENT)
public class GuardRenderer extends MobRenderer<GuardIllager, GuardIllagerModel<GuardIllager>> {

    private static final ResourceLocation PILLAGER =  ResourceLocation.fromNamespaceAndPath("simplemod","textures/entity/villager/illager_guard.png");

    public GuardRenderer(EntityRendererProvider.Context context) {
        super(context, new GuardIllagerModel(context.bakeLayer(ModelLayers.PILLAGER)), 0.5F);
        this.addLayer(new GuardBiomeLayer(this));
        this.addLayer(new CustomHeadLayer(this, context.getModelSet(), context.getItemInHandRenderer()));
        this.addLayer(new ItemInHandLayer(this, context.getItemInHandRenderer()));
    }

    protected void scale(GuardIllager livingEntity, PoseStack poseStack, float partialTickTime) {
            float f = 0.9375F;
            poseStack.scale(0.9375F, 0.9375F, 0.9375F);
    }

    @Override
    public ResourceLocation getTextureLocation(GuardIllager guardIllager) {
        return PILLAGER;
    }
}
