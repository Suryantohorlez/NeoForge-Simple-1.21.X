package net.hioenurs.simplemod.item.custom;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;

import java.util.ArrayList;
import java.util.List;

public class BiomeChangeItem extends Item {
    private static final List<ResourceKey<Biome>> BIOMES = new ArrayList<>();
    private static int currentBiomeIndex = 0;

    public BiomeChangeItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext ctx) {
        Level level = ctx.getLevel();
        Player player = ctx.getPlayer();
        BlockPos pos = ctx.getClickedPos();

        if (level.isClientSide || player == null) {
            return InteractionResult.SUCCESS;
        }

        // Populate biome list once (server-side only)
        if (BIOMES.isEmpty() && level instanceof ServerLevel serverLevel) {
            serverLevel.registryAccess()
                    .registryOrThrow(Registries.BIOME)
                    .registryKeySet()
                    .forEach(BIOMES::add);
        }

        if (BIOMES.isEmpty()) {
            player.displayClientMessage(Component.literal("No biomes found!"), true);
            return InteractionResult.FAIL;
        }

        // Pick the next biome in the list
        ResourceKey<Biome> biomeKey = BIOMES.get(currentBiomeIndex);
        currentBiomeIndex = (currentBiomeIndex + 1) % BIOMES.size();


        // Construct and execute the fillbiome command for the clicked block only
        String biome = biomeKey.location().toString();
        String command = String.format(
                "fillbiome %d %d %d %d %d %d %s",
                pos.getX(), pos.getY(), pos.getZ(),
                pos.getX(), pos.getY(), pos.getZ(),
                biome
        );


        // Execute the command
        CommandSourceStack source = player.createCommandSourceStack().withSuppressedOutput();
        level.getServer().getCommands().performPrefixedCommand(source, command);


        // Feedback to player
        player.displayClientMessage(
                Component.literal("Changed biome to: " + biome),
                true);

        return InteractionResult.CONSUME;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        if (!BIOMES.isEmpty()) {
            ResourceKey<Biome> nextBiome = BIOMES.get(currentBiomeIndex);
            tooltip.add(Component.literal("Next biome: " + nextBiome.location()));
        } else {
            tooltip.add(Component.literal("Next biome: (loading...)"));
        }
    }
}
