package net.hioenurs.simplemod.item.custom;

import net.hioenurs.simplemod.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

public class BrickMouldItem extends Item {
    public BrickMouldItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext ctx) {

        Level level = ctx.getLevel();
        if (level.isClientSide) return InteractionResult.SUCCESS;

        BlockPos pos = ctx.getClickedPos();
        Player player = ctx.getPlayer();

        int totalPlanks = 1;
        int totalStairs = 1;

        if (!removeItems(player, Blocks.DIRT.asItem(), totalPlanks) ||
                !removeItems(player, Blocks.SAND.asItem(), totalStairs)) {

            player.sendSystemMessage(Component.literal("Need to have 1 sand block and 1 dirt block!"));
            return InteractionResult.FAIL;
        }

        level.setBlock(pos.above(), ModBlocks.WET_MUDBRICK.get().defaultBlockState(), 3);
        return InteractionResult.SUCCESS;
    }

    private boolean removeItems(Player player, Item item, int amount) {
        int remaining = amount;

        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            var stack = player.getInventory().getItem(i);

            if (stack.getItem() == item) {
                int taken = Math.min(stack.getCount(), remaining);
                stack.shrink(taken);
                remaining -= taken;

                if (remaining <= 0) {
                    return true;
                }
            }
        }

        return false;
    }
}
