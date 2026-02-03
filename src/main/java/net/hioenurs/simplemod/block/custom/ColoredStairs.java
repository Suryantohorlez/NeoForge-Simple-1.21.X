package net.hioenurs.simplemod.block.custom;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockState;

public class ColoredStairs extends StairBlock {
    private DyeColor color;

    public ColoredStairs(DyeColor color, BlockState state, Properties properties) {
        super(state,properties);
        this.color = color;
    }

    public DyeColor getColor() {
        return color;
    }

    public void setColor(DyeColor color) {
        this.color = color;
    }
}
