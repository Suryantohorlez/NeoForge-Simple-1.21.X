package net.hioenurs.simplemod.screen.custom;

import net.hioenurs.simplemod.screen.ModMenuTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.items.SlotItemHandler;

public class FirePitMenu extends AbstractContainerMenu {
    public static final MenuType<FirePitMenu> TYPE = ModMenuTypes.FIRE_PIT_MENU.get();

    private final IItemHandler container;
    private final ContainerData data;
    private final BlockPos blockPos;

    private static final int TE_IN_SLOTS = 3;
    private static final int TE_FUEL_SLOTS = 1;
    private static final int TE_OUT_SLOTS = 3;
    private static final int TE_TOTAL_SLOTS = TE_IN_SLOTS + TE_FUEL_SLOTS + TE_OUT_SLOTS; // 7 slots total

    public FirePitMenu(int containerId, Inventory playerInv, RegistryFriendlyByteBuf buf) {
        this(containerId, playerInv, new ItemStackHandler(7), new SimpleContainerData(4), buf.readBlockPos());
    }

    public FirePitMenu(int containerId, Inventory playerInv, IItemHandler container, ContainerData data, BlockPos pos) {
        super(TYPE, containerId);

        if (container.getSlots() < TE_TOTAL_SLOTS) {
            throw new IllegalArgumentException("Container size " + container.getSlots() + " is too small for FirePitMenu!");
        }

        this.container = container;
        this.data = data;
        this.blockPos = pos;

        this.addDataSlots(data);

        // Fire Pit Content slots (0 to 6)
        // --- Inputs (Left Side Diamond) ---
        this.addSlot(new SlotItemHandler(container, 0, 56, 8)); // Top Input
        this.addSlot(new SlotItemHandler(container, 1, 44, 28)); // Middle Input (Adjusted up 2px from 37)
        this.addSlot(new SlotItemHandler(container, 2, 56, 48)); // Bottom Input (Adjusted up 4px from 57)

// --- Fuel (Center Bottom) ---
        this.addSlot(new SlotItemHandler(container, 3, 80, 70)); // Fuel (Adjusted up 4px from 75)

// --- Outputs (Right Side Diamond) ---
        this.addSlot(new SlotItemHandler(container, 4, 104, 8));  // Top Output
        this.addSlot(new SlotItemHandler(container, 5, 116, 28)); // Middle Output (Adjusted up 2px from 37)
        this.addSlot(new SlotItemHandler(container, 6, 104, 48));  // Bottom Output (Adjusted up 4px from 57)

        layoutPlayerInventory(playerInv);
    }

    public int getBurnTime() { return this.data.get(0); }
    public int getTotalBurnTime() { return 200; }
    public int getCookTime(int index) { return this.data.get(1 + index); }

    @Override
    public boolean stillValid(Player player) {
        if (this.blockPos == null) return true;
        return player.distanceToSqr((double)this.blockPos.getX() + 0.5D,
                (double)this.blockPos.getY() + 0.5D,
                (double)this.blockPos.getZ() + 0.5D) <= 64.0D;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);

        if (slot != null && slot.hasItem()) {
            ItemStack itemstack1 = slot.getItem();
            itemstack = itemstack1.copy();

            if (index < TE_TOTAL_SLOTS) {
                if (!this.moveItemStackTo(itemstack1, TE_TOTAL_SLOTS, this.slots.size(), true)) {
                    return ItemStack.EMPTY;
                }
            } else {
                if (itemstack1.getBurnTime(RecipeType.SMELTING) > 0) {
                    if (!this.moveItemStackTo(itemstack1, 3, 4, false)) {
                        if (!this.moveItemStackTo(itemstack1, 0, 3, false)) {
                            return ItemStack.EMPTY;
                        }
                    }
                } else {
                    if (!this.moveItemStackTo(itemstack1, 0, 3, false)) {
                        return ItemStack.EMPTY;
                    }
                }
            }

            if (itemstack1.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }

            if (itemstack1.getCount() == itemstack.getCount()) {
                return ItemStack.EMPTY;
            }

            slot.onTake(player, itemstack1);
        }

        return itemstack;
    }

    private void layoutPlayerInventory(Inventory playerInv) {
        // Main Inventory Grid (3 rows of 9 slots)
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                // FIXED MATH: '93 + i * 18' pushes each individual row down by 18 pixels!
                this.addSlot(new Slot(playerInv, j + i * 9 + 9, 8 + j * 18, 93 + i * 18));
            }
        }
        // Player Hotbar (1 row of 9 slots)
        for (int k = 0; k < 9; ++k) {
            this.addSlot(new Slot(playerInv, k, 8 + k * 18, 151));
        }
    }
}