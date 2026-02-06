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

public class BridgeBuildItem extends Item {
    public BridgeBuildItem(Properties properties) { super(properties); }

    @Override
    public InteractionResult useOn(UseOnContext ctx){
        Level level = ctx.getLevel();
        BlockPos pos = ctx.getClickedPos();


        if (level.isClientSide) return InteractionResult.SUCCESS; // client: let server handle logic

        Player player = ctx.getPlayer();

        if (!level.getBlockState(pos).is(Blocks.AIR) && !level.getBlockState(pos).is(Blocks.WATER)
                && !level.getBlockState(pos).is(Blocks.FIRE)) {

            if (level.getBlockState(pos.north()).is(Blocks.WATER)
                    || level.getBlockState(pos.north()).is(Blocks.SEAGRASS)) {

                int k = 0;
                BlockPos nextpos = pos;

                level.setBlock(pos.above(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.NORTH), 3);
                level.setBlock(pos.above().west(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.NORTH), 3);
                level.setBlock(pos.above().east(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.NORTH), 3);

                while(level.getBlockState(nextpos.north()).is(Blocks.WATER) ||
                        level.getBlockState(nextpos.north()).is(Blocks.SEAGRASS)) {
                    k++;
                    nextpos = nextpos.north();
                    level.setBlock(nextpos.above(), Blocks.OAK_PLANKS.defaultBlockState(), 3);
                    level.setBlock(nextpos.above().west(), Blocks.OAK_PLANKS.defaultBlockState(), 3);
                    level.setBlock(nextpos.above().east(), Blocks.OAK_PLANKS.defaultBlockState(), 3);
                }

                nextpos = nextpos.north();
                level.setBlock(nextpos.above(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.SOUTH), 3);
                level.setBlock(nextpos.above().west(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.SOUTH), 3);
                level.setBlock(nextpos.above().east(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.SOUTH), 3);
                player.sendSystemMessage(Component.literal("the water is " + k + " blocks long"));

                ctx.getItemInHand().hurtAndBreak(1, ((ServerLevel) level), ctx.getPlayer(),
                        item -> ctx.getPlayer().onEquippedItemBroken(item, EquipmentSlot.MAINHAND));

            } else if (level.getBlockState(pos.east()).is(Blocks.WATER) ||
                    level.getBlockState(pos.east()).is(Blocks.SEAGRASS)) {

                level.setBlock(pos.above(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.EAST), 3);
                level.setBlock(pos.above().north(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.EAST), 3);
                level.setBlock(pos.above().south(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.EAST), 3);

                int k = 0;
                BlockPos nextpos = pos;
                while(level.getBlockState(nextpos.east()).is(Blocks.WATER) ||
                        level.getBlockState(nextpos.east()).is(Blocks.SEAGRASS)) {
                    k++;
                    nextpos = nextpos.east();
                    level.setBlock(nextpos.above(), Blocks.OAK_PLANKS.defaultBlockState(), 3);
                    level.setBlock(nextpos.above().north(), Blocks.OAK_PLANKS.defaultBlockState(), 3);
                    level.setBlock(nextpos.above().south(), Blocks.OAK_PLANKS.defaultBlockState(), 3);
                }
                player.sendSystemMessage(Component.literal("the water is " + k + " blocks long"));
                nextpos = nextpos.east();
                level.setBlock(nextpos.above(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.WEST), 3);
                level.setBlock(nextpos.above().north(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.WEST), 3);
                level.setBlock(nextpos.above().south(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.WEST), 3);
                ctx.getItemInHand().hurtAndBreak(1, ((ServerLevel) level), ctx.getPlayer(),
                        item -> ctx.getPlayer().onEquippedItemBroken(item, EquipmentSlot.MAINHAND));

            } else if (level.getBlockState(pos.south()).is(Blocks.WATER) ||
                    level.getBlockState(pos.south()).is(Blocks.SEAGRASS)) {

                level.setBlock(pos.above(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.SOUTH), 3);
                level.setBlock(pos.above().west(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.SOUTH), 3);
                level.setBlock(pos.above().east(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.SOUTH), 3);

                int k = 0;
                BlockPos nextpos = pos;
                while(level.getBlockState(nextpos.south()).is(Blocks.WATER) ||
                        level.getBlockState(nextpos.south()).is(Blocks.SEAGRASS)) {
                    k++;
                    nextpos = nextpos.south();
                    level.setBlock(nextpos.above(), Blocks.OAK_PLANKS.defaultBlockState(), 3);
                    level.setBlock(nextpos.above().west(), Blocks.OAK_PLANKS.defaultBlockState(), 3);
                    level.setBlock(nextpos.above().east(), Blocks.OAK_PLANKS.defaultBlockState(), 3);
                }
                player.sendSystemMessage(Component.literal("the water is " + k + " blocks long"));

                nextpos = nextpos.south();
                level.setBlock(nextpos.above(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.NORTH), 3);
                level.setBlock(nextpos.above().west(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.NORTH), 3);
                level.setBlock(nextpos.above().east(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.NORTH), 3);
                ctx.getItemInHand().hurtAndBreak(1, ((ServerLevel) level), ctx.getPlayer(),
                        item -> ctx.getPlayer().onEquippedItemBroken(item, EquipmentSlot.MAINHAND));
            } else if (checkWaterBlockstate(level, pos.west())){

                level.setBlock(pos.above(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.WEST), 3);
                level.setBlock(pos.above().north(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.WEST), 3);
                level.setBlock(pos.above().south(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.WEST), 3);
                int k = 0;
                BlockPos nextpos = pos;
                while(checkWaterBlockstate(level, nextpos.west())) {
                    k++;
                    nextpos = nextpos.west();
                    level.setBlock(nextpos.above(), Blocks.OAK_PLANKS.defaultBlockState(), 3);
                    level.setBlock(nextpos.above().north(), Blocks.OAK_PLANKS.defaultBlockState(), 3);
                    level.setBlock(nextpos.above().south(), Blocks.OAK_PLANKS.defaultBlockState(), 3);
                }
                player.sendSystemMessage(Component.literal("the water is " + k + " blocks long"));

                nextpos = nextpos.west();
                level.setBlock(nextpos.above(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.EAST), 3);
                level.setBlock(nextpos.above().north(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.EAST), 3);
                level.setBlock(nextpos.above().south(), Blocks.OAK_STAIRS.defaultBlockState()
                        .setValue(StairBlock.FACING, Direction.EAST), 3);
                ctx.getItemInHand().hurtAndBreak(1, ((ServerLevel) level), ctx.getPlayer(),
                        item -> ctx.getPlayer().onEquippedItemBroken(item, EquipmentSlot.MAINHAND));
            } else {
                player.sendSystemMessage(Component.literal("no water found next to block! " +
                        "Click middle block next to water, remove all plants that are in the water"));
                return InteractionResult.PASS;
            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    private boolean checkWaterBlockstate(Level level, BlockPos pos) {
        Boolean answer;
         answer = level.getBlockState(pos).is(Blocks.WATER) ||
                level.getBlockState(pos).is(Blocks.SEAGRASS) ||
                level.getBlockState(pos).is(Blocks.TALL_SEAGRASS) ||
                level.getBlockState(pos).is(Blocks.SEA_PICKLE) ||
                level.getBlockState(pos).is(Blocks.KELP_PLANT);
         return answer;
    }
}


