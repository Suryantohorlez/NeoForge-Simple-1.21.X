package net.hioenurs.simplemod.block.custom;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;

public class ColoredBricks extends Block {
    private DyeColor color;

    public ColoredBricks(Properties properties, DyeColor color) {
        super(properties);
        this.color = color;
    }

    public DyeColor getColor() {
        return this.color;
    }

    public void setColor(DyeColor color) {
        this.color = color;
    }
}
