package net.hioenurs.simplemod.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hioenurs.simplemod.entity.custom.GuardIllager;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.npc.VillagerType;

public class GuardBiomeLayer extends RenderLayer<GuardIllager, GuardIllagerModel<GuardIllager>> {

    public GuardBiomeLayer(RenderLayerParent<GuardIllager, GuardIllagerModel<GuardIllager>> parent) {
        super(parent);
    }

    @Override
    public void render(
            PoseStack poseStack,
            MultiBufferSource buffer,
            int packedLight,
            GuardIllager guard,
            float limbSwing,
            float limbSwingAmount,
            float partialTicks,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {

        VillagerType type = guard.getGuardType();

        ResourceLocation clothingTexture = getClothingTexture(type);

        VertexConsumer consumer =
                buffer.getBuffer(RenderType.entityCutoutNoCull(clothingTexture));

        GuardIllagerModel<GuardIllager> model = this.getParentModel();

        model.getHead().render(poseStack, consumer, packedLight, GuardRenderer.getOverlayCoords(guard, 0));
        model.root().render(poseStack, consumer, packedLight, GuardRenderer.getOverlayCoords(guard, 0));
        model.getHat().render(poseStack, consumer, packedLight, GuardRenderer.getOverlayCoords(guard, 1));

        //model.getHat().render(poseStack, consumer, packedLight, GuardRenderer.getOverlayCoords(guard, 1));
    }

    private ResourceLocation getClothingTexture(VillagerType type) {

        String biome = type.toString().toLowerCase();

        return ResourceLocation.fromNamespaceAndPath(
                "simplemod",
                "textures/entity/villager/type/" + biome + ".png"
        );
    }

}
