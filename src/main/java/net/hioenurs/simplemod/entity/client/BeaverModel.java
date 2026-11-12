package net.hioenurs.simplemod.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hioenurs.simplemod.SimpleMod;
import net.hioenurs.simplemod.entity.animals.BeaverEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class BeaverModel<T extends BeaverEntity> extends HierarchicalModel<T> {

    // This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(SimpleMod.MODID, "beaver"), "main");

    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;

    public BeaverModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.head = this.body.getChild("head");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        partdefinition.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(22, 55).addBox(-3.5F, -1.0F, 8.0F, 5.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(34, 23).addBox(-4.5F, -1.0F, 0.0F, 7.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, 18.0F, 8.0F));

        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -4.0F, -14.9F, 10.0F, 8.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 15.0F, 8.0F));

        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 23).addBox(-4.0F, -3.0F, -9.0F, 8.0F, 7.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(0, 57).addBox(-2.0F, 0.0F, -10.0F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(58, 48).addBox(-1.0F, -0.5F, -10.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(30, 41).addBox(0.05F, 3.0F, -9.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(32, 39).addBox(-1.05F, 3.0F, -9.5F, 1.0F, 1.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -3.0F, -12.0F));

        head.addOrReplaceChild("right_ear_r1", CubeListBuilder.create().texOffs(58, 44).addBox(-1.0F, -1.0F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -3.0F, -4.0F, 0.0F, -0.4363F, 0.0F));

        head.addOrReplaceChild("left_ear_r1", CubeListBuilder.create().texOffs(12, 51).addBox(0.0F, -1.0F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -3.0F, -4.0F, 0.0F, 0.4363F, 0.0F));

        PartDefinition right_front_leg = partdefinition.addOrReplaceChild("right_front_leg", CubeListBuilder.create().texOffs(18, 39).addBox(-1.0F, 0.0F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(34, 55).addBox(0.5F, 9.0F, -3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(44, 57).addBox(0.0F, 6.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, 14.0F, -4.0F));

        right_front_leg.addOrReplaceChild("right_front_foot_r1", CubeListBuilder.create().texOffs(56, 56).addBox(-0.5F, -1.0F, -4.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 10.0F, 1.0F, 0.0F, 0.3927F, 0.0F));

        right_front_leg.addOrReplaceChild("right_front_foot_r2", CubeListBuilder.create().texOffs(56, 51).addBox(-0.5F, -1.0F, -4.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 10.0F, 1.0F, 0.0F, -0.3927F, 0.0F));

        PartDefinition left_front_leg = partdefinition.addOrReplaceChild("left_front_leg", CubeListBuilder.create().texOffs(32, 45).addBox(-2.0F, 0.0F, -2.0F, 3.0F, 6.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(50, 18).addBox(-1.5F, 9.0F, -3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(22, 58).addBox(-2.0F, 6.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, 14.0F, -4.0F));

        left_front_leg.addOrReplaceChild("right_front_foot_r3", CubeListBuilder.create().texOffs(12, 55).addBox(-0.5F, -1.0F, -4.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 10.0F, 1.0F, 0.0F, 0.3927F, 0.0F));

        left_front_leg.addOrReplaceChild("right_front_foot_r4", CubeListBuilder.create().texOffs(52, 39).addBox(-0.5F, -1.0F, -4.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 10.0F, 1.0F, 0.0F, -0.3927F, 0.0F));

        PartDefinition left_back_leg = partdefinition.addOrReplaceChild("left_back_leg", CubeListBuilder.create().texOffs(0, 39).addBox(-2.0F, 0.0F, -4.0F, 3.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(46, 45).addBox(-1.5F, 9.0F, -4.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(52, 33).addBox(-2.0F, 6.0F, -2.0F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(5.0F, 14.0F, 6.0F));

        left_back_leg.addOrReplaceChild("left_back_foot_r1", CubeListBuilder.create().texOffs(50, 0).addBox(-0.5F, -1.0F, -5.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 10.0F, 1.0F, 0.0F, -0.3054F, 0.0F));

        left_back_leg.addOrReplaceChild("left_back_foot_r2", CubeListBuilder.create().texOffs(18, 49).addBox(-0.5F, -1.0F, -5.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 10.0F, 1.0F, 0.0F, 0.3054F, 0.0F));

        PartDefinition right_back_leg = partdefinition.addOrReplaceChild("right_back_leg", CubeListBuilder.create().texOffs(34, 33).addBox(-1.0F, 0.0F, -4.0F, 3.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(50, 6).addBox(0.5F, 9.0F, -4.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(46, 51).addBox(0.0F, 6.0F, -2.0F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(-5.0F, 14.0F, 6.0F));

        right_back_leg.addOrReplaceChild("left_back_foot_r3", CubeListBuilder.create().texOffs(50, 12).addBox(-0.5F, -1.0F, -5.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 10.0F, 1.0F, 0.0F, -0.3054F, 0.0F));

        right_back_leg.addOrReplaceChild("left_back_foot_r4", CubeListBuilder.create().texOffs(0, 51).addBox(-0.5F, -1.0F, -5.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 10.0F, 1.0F, 0.0F, 0.3054F, 0.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    @Override
    public void setupAnim(BeaverEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netheadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.applyheadRotation(netheadYaw, headPitch);
        this.animate(entity.idleAnimationState, BeaverAnimations.ANIM_BEAVER_IDLE, ageInTicks, 1f);
    }

    private void applyheadRotation(float headYaw, float headPitch) {
        headYaw = Mth.clamp(headYaw, -30f, 30f);
        headPitch = Mth.clamp(headPitch, -25f, 45f);
        this.head.yRot = headYaw * ((float)Math.PI / 180F);
        this.head.xRot = headPitch * ((float)Math.PI / 180F);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }

    @Override
    public ModelPart root() {
        return this.root;
    }

}
