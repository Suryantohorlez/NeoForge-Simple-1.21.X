package net.hioenurs.simplemod.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.hioenurs.simplemod.block.custom.FirePit;
import net.hioenurs.simplemod.block.entity.FirePitEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.ItemStackHandler;

public class FirePitRenderer implements BlockEntityRenderer<FirePitEntity> {
    public FirePitRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(FirePitEntity blockEntity, float partialTick, PoseStack poseStack,
                       MultiBufferSource bufferSource, int combinedLight, int combinedOverlay) {

        ItemStackHandler inventory = blockEntity.getInventory();
        ItemRenderer itemRenderer = Minecraft.getInstance().getItemRenderer();

        // Precise 3D positions for all 6 possible hanging items along the bar
        // Slots 0,1,2 (Inputs) are clustered on the LEFT side of the crossbar (X: 0.32 to 0.44)
        // Slots 4,5,6 (Outputs) are clustered on the RIGHT side of the crossbar (X: 0.56 to 0.68)
        // Radial positions (hanging in the open gaps between the poles)
        double[][] slotOffsets = new double[][] {
                // --- INPUTS ---
                {0.39D, 0.88D, 0.61D}, // Slot 0: Southwest
                {0.50D, 0.88D, 0.65D}, // Slot 1: South [CORRECT]
                {0.61D, 0.88D, 0.61D}, // Slot 2: Southeast

                {}, // Slot 3: Fuel Placeholder

                // --- OUTPUTS ---
                {0.61D, 0.88D, 0.39D}, // Slot 4: Northeast
                {0.50D, 0.88D, 0.35D}, // Slot 5: North [CORRECT]
                {0.39D, 0.88D, 0.39D}  // Slot 6: Northwest
        };

        // Middle slots (1 and 5) stay exactly as they were.
        // Corner slots (0, 2, 4, 6) are rotated by 90 degrees to match!
        float[][] subtleTilts = new float[][] {
                { 0.0F,  -135.0F,  0.0F }, // Slot 0: Turned 90° (Old: -45°)
                { 0.0F,   -90.0F,  0.0F }, // Slot 1: South Middle [KEPT SAME]
                { 0.0F,   -45.0F,  0.0F }, // Slot 2: Turned 90° (Old: -135°)

                {}, // Slot 3

                { 0.0F,    45.0F,  0.0F }, // Slot 4: Turned 90° (Old: -225°)
                { 0.0F,    90.0F,  0.0F }, // Slot 5: North Middle [KEPT SAME]
                { 0.0F,   135.0F,  0.0F }  // Slot 6: Turned 90° (Old: 45°)
        };

        Direction facing = blockEntity.getBlockState().getValue(FirePit.FACING);
        float rotationAngle = -facing.toYRot();

        // Loop through all slots (skipping fuel slot 3)
        for (int i = 0; i < 7; i++) {
            if (i == 3) continue;

            ItemStack stack = inventory.getStackInSlot(i);
            if (!stack.isEmpty()) {
                poseStack.pushPose();

                // Move setup to block horizontal center
                poseStack.translate(0.5D, 0.0D, 0.5D);

                // Orient items to match block placement facing
                poseStack.mulPose(Axis.YP.rotationDegrees(rotationAngle));

                // Translate along the crossbar vector path
                poseStack.translate(slotOffsets[i][0] - 0.5D, slotOffsets[i][1], slotOffsets[i][2] - 0.5D);

                // Apply individual organic hanging tilt coordinates
                poseStack.mulPose(Axis.XP.rotationDegrees(subtleTilts[i][0]));
                poseStack.mulPose(Axis.YP.rotationDegrees(subtleTilts[i][1]));
                poseStack.mulPose(Axis.ZP.rotationDegrees(subtleTilts[i][2]));

                // Scale down items cleanly so they remain proportional
                poseStack.scale(0.32F, 0.32F, 0.32F);

                // Render item mesh on client buffer pipeline
                BakedModel bakedmodel = itemRenderer.getModel(stack, blockEntity.getLevel(), null, 0);
                itemRenderer.render(stack, ItemDisplayContext.FIXED, false, poseStack,
                        bufferSource, combinedLight, combinedOverlay, bakedmodel);

                poseStack.popPose();
            }
        }
    }
}
