package net.hioenurs.simplemod.screen.custom;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class FirePitScreen extends AbstractContainerScreen<FirePitMenu> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("simplemod", "textures/gui/fire_pit.png");

    private static final int[][] ARROWS = new int[][]{
            {77, 22, 23, 31, 8},
            {71, 28, 37, 14, 16},
            {77, 42, 23, 31, 8}
    };
    private static final int[] FIRE = new int[]{81, 54};

    public FirePitScreen(FirePitMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 175;

        this.titleLabelX = 8;
        this.titleLabelY = 6;
        this.inventoryLabelX = 8;
        this.inventoryLabelY = this.imageHeight - 94;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        this.renderBackground(guiGraphics, mouseX, mouseY, partialTicks);
        super.render(guiGraphics, mouseX, mouseY, partialTicks);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        guiGraphics.blit(TEXTURE, x, y, 0, 0, this.imageWidth, this.imageHeight);

        if (this.menu.getBurnTime() > 0) {
            int burn = this.getBurnLeftScaled(13);
            guiGraphics.blit(TEXTURE,
                    x + FIRE[0], y + FIRE[1] + 12 - burn,
                    this.imageWidth, 12 - burn,
                    14, burn + 1
            );
        }

        for (int i = 0; i < 3; ++i) {
            int[] data = ARROWS[i];
            int arrowX = data[0];
            int arrowY = data[1];
            int arrowLen = data[2];
            int arrowTexY = data[3];
            int arrowHeight = data[4];

            int progress = this.getCookProgressScaled(i, arrowLen);
            guiGraphics.blit(TEXTURE,
                    x + arrowX, y + arrowY,
                    this.imageWidth, arrowTexY,
                    progress, arrowHeight
            );
        }
    }

    private int getBurnLeftScaled(int pixels) {
        int time = this.menu.getTotalBurnTime();
        if (time == 0) {
            time = 200;
        }
        return this.menu.getBurnTime() * pixels / time;
    }

    private int getCookProgressScaled(int idx, int pixels) {
        int cook = this.menu.getCookTime(idx);
        return cook != 0 ? cook * pixels / 200 : 0;
    }
}