package net.hioenurs.simplemod.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hioenurs.simplemod.SimpleMod;
import net.hioenurs.simplemod.entity.custom.BuilderEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;

public class BuilderRenderer extends HumanoidMobRenderer<BuilderEntity, BuilderModel<BuilderEntity>> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID, "textures/entity/builder.png");
   public  BuilderRenderer(EntityRendererProvider.Context context) {
       super(context, new BuilderModel<>(context.bakeLayer(BuilderModel.LAYER_LOCATION)), 0.25f);
   }

    @Override
    public ResourceLocation getTextureLocation(BuilderEntity builderEntity) {
        return TEXTURE;
    }

    @Override
    public void render(BuilderEntity entity, float entityYaw, float partialTicks,
                       PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        if (entity.isBaby()) {
            poseStack.scale(0.5f, 0.5f, 0.5f);
        }
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }
}
