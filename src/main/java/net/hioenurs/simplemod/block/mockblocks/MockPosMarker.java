package net.hioenurs.simplemod.block.mockblocks;

import net.hioenurs.simplemod.block.ModBlocks;
import net.hioenurs.simplemod.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class MockPosMarker extends Block {

    private final Type markerType;
    protected static final VoxelShape CARPET_SHAPE = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 1.0D, 16.0D);

    // New Constructor accepting the Type parameter
    public MockPosMarker(Type markerType, BlockBehaviour.Properties properties) {
        super(properties);
        this.markerType = markerType;
    }

    public Type getMarkerType() {
        return this.markerType;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return this.markerType == Type.PRESERVE_GROUND ? Shapes.block() : CARPET_SHAPE;
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return this.markerType == Type.PRESERVE_GROUND ? Shapes.block() : Shapes.empty();
    }


    public boolean canSustainPlant(BlockState state, BlockGetter world, BlockPos pos, Direction facing, net.minecraft.world.level.block.Block plantBlock) {
        // If this specific block instance is the PRESERVE_GROUND variant
        if (this.markerType == Type.PRESERVE_GROUND) {
            // You can check if the incoming plant naturally survives on sand/dirt tags
            return plantBlock.defaultBlockState().is(BlockTags.DIRT) ||
                    plantBlock.defaultBlockState().is(BlockTags.SAND);
        }
        return false;
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (stack.is(ModItems.NEGATION_WAND.get())) {
            if (!level.isClientSide) {
                // Cycle to the next block registry entry instead of a blockstate
                Type[] types = Type.values();
                int nextOrdinal = (this.markerType.ordinal() + 1) % types.length;
                Type nextType = types[nextOrdinal];

                // Swap the block out for the registry equivalent
                Block nextBlock = getBlockForType(nextType);
                level.setBlock(pos, nextBlock.defaultBlockState(), 3);

                player.sendSystemMessage(Component.literal("§aChanged marker to: " + nextType.getSerializedName()));
            }
            return ItemInteractionResult.SUCCESS;
        }
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    // Helper method to convert your enum type back to your distinct registered blocks
    private Block getBlockForType(Type type) {
        return switch (type) {
            case PRESERVE_GROUND -> Blocks.DIRT; // Or your custom preserve block if you choose to add it
            case PATH_START_POS -> ModBlocks.MOCK_PATH_POS.get();
            case SLEEPING_POS -> ModBlocks.MOCK_SLEEP_POS.get();
            case SELLING_POS -> ModBlocks.MOCK_TRADE_POS.get();
            case DEFENDING_POS -> ModBlocks.MOCK_DEFEND_POS.get();
            case CRAFTING_POS -> ModBlocks.MOCK_CRAFT_POS.get();
            case SHELTER_POS -> ModBlocks.MOCK_SHELTER_POS.get();
            case LEISURE_POS -> ModBlocks.MOCK_LEISURE_POS.get();
            case STALL -> ModBlocks.MOCK_STALL_POS.get();
            case BRICK_SPOT -> ModBlocks.MOCK_DRY_POS.get();
            case HEALING_SPOT -> ModBlocks.MOCK_HEAL_POS.get();
            case FISHING_SPOT -> ModBlocks.MOCK_FISH_POS.get();
        };
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (this.markerType == Type.PRESERVE_GROUND) return;

        int color = this.markerType.getColor();

        // Extract RGB channels as floats between 0.0F and 1.0F
        float r = (float) (color >> 16 & 255) / 255.0F;
        float g = (float) (color >> 8 & 255) / 255.0F;
        float b = (float) (color & 255) / 255.0F;

        // Create the modern color particle option wrapper
        net.minecraft.core.particles.ColorParticleOption colorParticle =
                net.minecraft.core.particles.ColorParticleOption.create(
                        net.minecraft.core.particles.ParticleTypes.ENTITY_EFFECT,
                        r, g, b
                );

        // Spawn the particle. The last 3 doubles are now actual velocity (0.0D means stationary)
        level.addParticle(
                colorParticle,
                (double) pos.getX() + 0.5D,
                (double) pos.getY() + 0.5D,
                (double) pos.getZ() + 0.5D,
                0.0D, 0.0D, 0.0D
        );
    }

    public enum Type implements StringRepresentable {
        PRESERVE_GROUND("preserveground", 16777215),
        SLEEPING_POS("sleepingpos", 14680244),
        SELLING_POS("sellingpos", 65484),
        CRAFTING_POS("craftingpos", 1158400),
        DEFENDING_POS("defendingpos", 16711680),
        SHELTER_POS("shelterpos", 8323127),
        PATH_START_POS("pathstartpos", 721110),
        LEISURE_POS("leisurepos", 15763456),
        STALL("stall", 9868800),
        BRICK_SPOT("brickspot", 8847360),
        HEALING_SPOT("healingspot", 53760),
        FISHING_SPOT("fishingspot", 120);

        private final String name;
        private final int color;

        Type(String name, int color) {
            this.name = name;
            this.color = color;
        }

        public int getColor() { return this.color; }
        @Override public String getSerializedName() { return this.name; }
    }
}

