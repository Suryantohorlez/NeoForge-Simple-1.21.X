package net.hioenurs.simplemod.item.custom;

import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public class SummoningWandItem extends Item {
    public SummoningWandItem(Properties props) {
        super(props);
    }

    @Override
    public InteractionResult useOn(UseOnContext ctx) {
        Level level = ctx.getLevel();
        BlockPos pos = ctx.getClickedPos();

        if (level.isClientSide) return InteractionResult.SUCCESS; // client: let server handle logic

        if (level.getBlockState(pos).is(Blocks.GOLD_BLOCK)) {
            ServerLevel serverLevel = (ServerLevel) level;

            // Pick a village type that roughly matches the biome name; fall back to plains
            String structureId = pickVillageStructureForBiome(serverLevel, pos);
            clearArea(serverLevel, pos, 60, 30); // clears 70-block radius, 70 blocks up
           // prepareVillageArea(serverLevel, pos, 50); // 50-block radius to cover all buildings


            BlockPos villagePos = new BlockPos(pos.getX(), level.getHeight(Heightmap.Types.WORLD_SURFACE, pos.getX(), pos.getZ()), pos.getZ());

            // Run vanilla command: /place structure <structureId> at the block center
            CommandSourceStack source = new CommandSourceStack(
                    CommandSource.NULL,
                    Vec3.atCenterOf(villagePos),
                    Vec2.ZERO,
                    serverLevel,
                    2,
                    "village_wand",
                    Component.literal("village_wand"),
                    serverLevel.getServer(),
                    null
            );

            String cmd = "place structure " + structureId + " ~ ~ ~";
            serverLevel.getServer().getCommands().performPrefixedCommand(source, cmd);

            //prepareVillageArea(serverLevel, pos, 50); fix this so it puts dirt under floating buildings
            // Optional: damage the wand
            ctx.getItemInHand().hurtAndBreak(1, serverLevel, ctx.getPlayer(),
                    item -> ctx.getPlayer().onEquippedItemBroken(item, EquipmentSlot.MAINHAND));
            return InteractionResult.CONSUME;
        }

        return InteractionResult.PASS;
    }

    private static String pickVillageStructureForBiome(ServerLevel level, BlockPos pos) {
        // Quick-and-dirty heuristic based on biome key path
        RegistryAccess access = level.registryAccess();
        ResourceLocation biomeKey = access.registryOrThrow(Registries.BIOME).getKey(level.getBiome(pos).value());
        if (biomeKey != null) {
            String path = biomeKey.getPath();
            if (containsAny(path, "desert")) return "minecraft:village_desert";
            if (containsAny(path, "savanna")) return "minecraft:village_savanna";
            if (containsAny(path, "taiga")) return "minecraft:village_taiga";
            if (containsAny(path, "snow", "frozen", "ice")) return "minecraft:village_snowy";
        }
        return "minecraft:village_plains";
    }

    private static boolean containsAny(String haystack, String... needles) {
        String h = haystack.toLowerCase();
        for (String n : needles) if (h.contains(n.toLowerCase())) return true;
        return false;
    }

    private static void clearArea(ServerLevel level, BlockPos center, int radius, int height) {
        BlockPos min = center.offset(-radius, -10, -radius);
        BlockPos max = center.offset(radius, height, radius);
        for (BlockPos pos : BlockPos.betweenClosed(min, max)) {
            var state = level.getBlockState(pos);
            if (state.is(BlockTags.LEAVES) || state.is(BlockTags.LOGS) || state.is(BlockTags.SAPLINGS)) {
                level.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
            }
        }
    }

    private static void prepareVillageArea(ServerLevel level, BlockPos center, int radius) {
        // Fill underneath and clear above
        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {
                BlockPos column = center.offset(x, 0, z);

                // Fill underneath
                int y = column.getY() - 1;
                while (y > 0 && level.getBlockState(new BlockPos(column.getX(), y, column.getZ())).isAir()) {
                    level.setBlockAndUpdate(new BlockPos(column.getX(), y, column.getZ()), Blocks.DIRT.defaultBlockState());
                    y--;
                }

                // Clear above
                for (int dy = 1; dy <= 20; dy++) { // clear 20 blocks up, adjust if needed
                    BlockPos above = column.offset(0, dy, 0);
                    if (!level.getBlockState(above).isAir()) {
                        level.setBlockAndUpdate(above, Blocks.AIR.defaultBlockState());
                    }
                }
            }
        }
    }
}