package net.hioenurs.simplemod.block.custom;

import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Map;

public class InuitCarving extends HorizontalDirectionalBlock {
    // 1. Corrected Codec configuration for NeoForge 1.21+
    // Returning 'null' or a bad codec prevents state definitions from processing bounds updates!
    public static final MapCodec<InuitCarving> CODEC = RecordCodecBuilder.mapCodec(
            instance -> instance.group(propertiesCodec()).apply(instance, InuitCarving::new)
    );

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }

    // 2. Shape Definitions
    private static final VoxelShape BASE_PLATE = Block.box(5.25, 0.0, 5.25, 10.75, 1.0, 10.75);

    // X-Axis (West-to-East: wide X, thin Z)
    private static final VoxelShape SHAPE_Z = Shapes.or(BASE_PLATE, Block.box(0.5, 1.0, 7.0, 14.5, 7.5, 9.0));
    // Z-Axis (North-to-South: thin X, wide Z)
    private static final VoxelShape SHAPE_X = Shapes.or(BASE_PLATE, Block.box(7.0, 1.0, 1.5, 9.0, 7.5, 15.5));

    // 3. Mapping states to match your exact counter-clockwise visual shifts
    private static final Map<Direction, VoxelShape> SHAPES = ImmutableMap.<Direction, VoxelShape>builder()
            .put(Direction.NORTH, SHAPE_Z)
            .put(Direction.SOUTH, SHAPE_Z)
            .put(Direction.EAST,  SHAPE_X)
            .put(Direction.WEST,  SHAPE_X)
            .build();

    public InuitCarving(Properties properties) {
        super(properties);
        // Ensure default state matches initialization map properties
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, net.minecraft.core.BlockPos pos, CollisionContext context) {
        // If the Codec fails or state drops, this will fall back to a safe default axis shape
        return SHAPES.getOrDefault(state.getValue(FACING), SHAPE_Z);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }
}
