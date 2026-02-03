package net.hioenurs.simplemod.block.custom;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.WallBlock;

public class ColoredWall extends WallBlock {
    private DyeColor color;

    public ColoredWall(DyeColor color, Properties properties) {
        super(properties);
        this.color = color;
    }

    public DyeColor getColor() {
        return color;
    }

    public void setColor(DyeColor color) {
        this.color = color;
    }

}
