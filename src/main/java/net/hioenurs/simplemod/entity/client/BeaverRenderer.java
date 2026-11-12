package net.hioenurs.simplemod.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hioenurs.simplemod.SimpleMod;
import net.hioenurs.simplemod.entity.animals.BeaverEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class BeaverRenderer extends MobRenderer<BeaverEntity, BeaverModel<BeaverEntity>> {
 public BeaverRenderer(EntityRendererProvider.Context context) {
     super(context, new BeaverModel<>(context.bakeLayer(BeaverModel.LAYER_LOCATION)), 0.25f);
 }

 @Override
    public ResourceLocation getTextureLocation(BeaverEntity entity) {
     return ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID, "textures/entity/beaver/beaver_brown.png");
 }

 @Override
    public void render(BeaverEntity entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource buffer, int packedLight ) {
     if (entity.isBaby()) {
         poseStack.scale(0.25f, 0.25f, 0.25f);
     } else {
         poseStack.scale(0.5f, 0.5f, 0.5f);
     }
     super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
 }
}
