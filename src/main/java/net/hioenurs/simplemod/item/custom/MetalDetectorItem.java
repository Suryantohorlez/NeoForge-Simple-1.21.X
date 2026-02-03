package net.hioenurs.simplemod.item.custom;

import net.hioenurs.simplemod.util.ModTags;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class MetalDetectorItem extends Item {
    int Detectortype;

    public MetalDetectorItem(Properties properties,int Detectortype) {
        super(properties);
        this.Detectortype = Detectortype;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();

        if (level.isClientSide()) {
            BlockPos clickedBlock = context.getClickedPos();
            Player player = context.getPlayer();
            boolean foundBlock = false;

            for (int y = clickedBlock.getY(); y >= level.getMinBuildHeight(); y--) {
                BlockPos scanPos = new BlockPos(clickedBlock.getX(), y, clickedBlock.getZ());
                BlockState state = level.getBlockState(scanPos);

                if (isValuableBlock(state)) {
                    outputValuableCoordinates(scanPos, player, state.getBlock());
                    foundBlock = true;
                    break;
                }
            }

            if (!foundBlock && Detectortype == 1) {
                player.sendSystemMessage(Component.literal("no valuables Found!"));
            } else if (!foundBlock && Detectortype == 2) {
                player.sendSystemMessage(Component.literal("no lava Found!"));
            } else if (!foundBlock && Detectortype == 3) {
                player.sendSystemMessage(Component.literal("no water Found!"));
            }
        } else {
            context.getItemInHand().hurtAndBreak(1, ((ServerLevel) level), context.getPlayer(),
                    item -> context.getPlayer().onEquippedItemBroken(item, EquipmentSlot.MAINHAND));
        }
        return InteractionResult.SUCCESS;
    }

    private void outputValuableCoordinates(BlockPos blockPos, Player player, Block block) {
        player.sendSystemMessage(Component.literal("Found " + I18n.get(block.getDescriptionId()) + " at "
                + " (" + blockPos.getX() + ", " + blockPos.getY() + ", " + blockPos.getZ() + ")"));
    }

    private boolean isValuableBlock(BlockState state) {
        if (Detectortype == 1) {
            return state.is(ModTags.Blocks.METAL_DETECTOR_VALUABLES);
        } else if (Detectortype == 2) {
            return state.is(ModTags.Blocks.LAVA_DETECTOR_VALUABLES);
        } else if (Detectortype == 3) {
            return state.is(ModTags.Blocks.WATER_DETECTOR_VALUABLES);
        } else {
            return false;
        }
    }
}
