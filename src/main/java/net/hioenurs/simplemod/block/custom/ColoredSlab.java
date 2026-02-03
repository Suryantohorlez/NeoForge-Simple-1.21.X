package net.hioenurs.simplemod.block.custom;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.SlabBlock;

public class ColoredSlab extends SlabBlock {
    private DyeColor color;
    public ColoredSlab(DyeColor color, Properties properties) {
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
