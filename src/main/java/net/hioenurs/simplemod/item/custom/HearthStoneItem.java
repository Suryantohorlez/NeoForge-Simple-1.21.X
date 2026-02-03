package net.hioenurs.simplemod.item.custom;

import net.hioenurs.simplemod.component.ModDataComponents;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

public class HearthStoneItem extends Item {
    Block block;


    public HearthStoneItem(Properties properties, Block block) {
        super(properties);
        this.block = block;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos clickedPos = context.getClickedPos();
        Block clickedBlock = level.getBlockState(context.getClickedPos()).getBlock();
        Player player = context.getPlayer();

        //Save coordinates on Bismuth block click
        if (clickedBlock == block) {
            if (!level.isClientSide()) {
                // negation to be on server it is were everything changes
                context.getItemInHand().set(ModDataComponents.COORDINATES, clickedPos);
                player.displayClientMessage(Component.literal("Hearthstone Is Bound To Location!"), true);
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        BlockPos boundPos = stack.get(ModDataComponents.COORDINATES);

        if (boundPos != null && !level.isClientSide()) {
            player.teleportTo(boundPos.getX() + 0.5, boundPos.getY(), boundPos.getZ() + 0.5);
            player.displayClientMessage(Component.literal("Teleported Using Hearthstone!"), true);
            return InteractionResultHolder.success(stack);
        } else {
            if (!level.isClientSide()) {
                player.displayClientMessage(Component.literal("No Location Is Bound To This Hearthstone."),
                        true);
            }
            return InteractionResultHolder.fail(stack);
        }

    }
}
