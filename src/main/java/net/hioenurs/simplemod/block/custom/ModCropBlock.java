package net.hioenurs.simplemod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.function.Supplier;

public class ModCropBlock extends CropBlock {
    private static int MAX_AGE = 1;
    private static IntegerProperty ageProperty = IntegerProperty.create("age", 0, MAX_AGE);
    private final Supplier<ItemLike> CROP_ITEM;
    private VoxelShape[] SHAPE_BY_AGE;

    /**
     * Constructor for the crop block
     * @param properties block properties
     * @param maxAge maximum number of stages
     * @param seedItem item used to plant block
     * @param shapeByAge voxelshape that changes depending on the age
     */
    public ModCropBlock(Properties properties, int maxAge , Supplier<ItemLike> seedItem, VoxelShape[] shapeByAge) {
        super(properties);

        if (shapeByAge.length != maxAge + 1) {
            throw new IllegalArgumentException("voxelshapes length must be exactly maxage + 1 (" +  (maxAge + 1) +
                    ") long");
        }
        this.CROP_ITEM = seedItem;
        setVoxelshape(shapeByAge);

        this.registerDefaultState(this.stateDefinition.any().setValue(ageProperty, 0));
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext collisionContext){
        return SHAPE_BY_AGE[state.getValue(ageProperty)];
    }

    @Override
    protected ItemLike getBaseSeedId() {
        return CROP_ITEM.get();
    }

    @Override
    public IntegerProperty getAgeProperty() {
        return ageProperty;
    }

    @Override
    public int getMaxAge() {
        return MAX_AGE;
    }

    public void setVoxelshape(VoxelShape[] shapeByAge) {
        this.SHAPE_BY_AGE = shapeByAge;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(ageProperty);
    }

}
