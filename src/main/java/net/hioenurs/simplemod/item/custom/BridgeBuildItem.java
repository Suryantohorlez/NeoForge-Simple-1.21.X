package net.hioenurs.simplemod.item.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;

public class BridgeBuildItem extends Item {
    public BridgeBuildItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext ctx) {

        Level level = ctx.getLevel();
        if (level.isClientSide) return InteractionResult.SUCCESS;

        BlockPos pos = ctx.getClickedPos();
        Player player = ctx.getPlayer();
        if (player == null) return InteractionResult.PASS;

        //find water direction
        Direction direction = null;
        for (Direction d : Direction.Plane.HORIZONTAL) {
            if (isWater(level, pos.relative(d))) {
                direction = d;
                break;
            }
        }

        if (direction == null) {
            player.sendSystemMessage(Component.literal("No water found next to block!"));
            return InteractionResult.PASS;
        }

        // Scan water length
        int waterlength = 0;
        BlockPos scanPos = pos;

        while (isWater(level, scanPos.relative(direction))) {
            scanPos = scanPos.relative(direction);
            waterlength++;
        }

        if (waterlength == 0) {
            player.sendSystemMessage(Component.literal("Water too short."));
            return InteractionResult.FAIL;
        }

        int totalPlanks = waterlength * 3;
        int totalStairs = 6;

        // Remove materials (unless creative)
        if (!player.getAbilities().instabuild) {
            if (!removeItems(player, Blocks.OAK_PLANKS.asItem(), totalPlanks) ||
                    !removeItems(player, Blocks.OAK_STAIRS.asItem(), totalStairs)) {

                player.sendSystemMessage(Component.literal("Not enough materials!"));
                return InteractionResult.FAIL;
            }
        }

        Direction left = direction.getCounterClockWise();
        Direction right = direction.getClockWise();

        // Start stairs
        BlockPos start = pos.above();
        placeStairs(level, start, direction);
        placeStairs(level, start.relative(left), direction);
        placeStairs(level, start.relative(right), direction);

        // Middle planks
        BlockPos buildPos = pos;

        for (int i = 0; i < waterlength; i++) {
            buildPos = buildPos.relative(direction);
            BlockPos above = buildPos.above();

            level.setBlock(above, Blocks.OAK_PLANKS.defaultBlockState(), 3);
            level.setBlock(above.relative(left), Blocks.OAK_PLANKS.defaultBlockState(), 3);
            level.setBlock(above.relative(right), Blocks.OAK_PLANKS.defaultBlockState(), 3);
        }

        // End stairs
        BlockPos end = buildPos.relative(direction).above();
        Direction opposite = direction.getOpposite();

        placeStairs(level, end, opposite);
        placeStairs(level, end.relative(left), opposite);
        placeStairs(level, end.relative(right), opposite);

        // Damage tool
        ctx.getItemInHand().hurtAndBreak(1, (ServerLevel) level, player,
                item -> player.onEquippedItemBroken(item, EquipmentSlot.MAINHAND));

        player.sendSystemMessage(Component.literal("Bridge length: " + waterlength));

        return InteractionResult.SUCCESS;
    }

    // Water/WaterLogged checker
    private boolean isWater(Level level, BlockPos pos) {
        return level.getFluidState(pos).is(Fluids.WATER);
    }

    // Stair placing helper
    private void placeStairs(Level level, BlockPos pos, Direction facing) {
        level.setBlock(pos,
                Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, facing), 3);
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


