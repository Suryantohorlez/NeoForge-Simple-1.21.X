package net.hioenurs.simplemod.block.entity;

import net.hioenurs.simplemod.block.custom.FirePit;
import net.hioenurs.simplemod.screen.custom.FirePitMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.CommonHooks;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.items.wrapper.RangedWrapper;

import javax.annotation.Nullable;

public class FirePitEntity extends BlockEntity implements MenuProvider {
    // Reference placeholder you should register in your ModBlockEntities class
    private final ItemStackHandler inventory = new ItemStackHandler(7) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
            if (level != null) {
                // Instantly syncs block updates to the client to make the 3D items render/vanish
                level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            if (slot >= 0 && slot < 3) return isFoodRecipe(stack);
            if (slot == 3) return stack.getBurnTime(RecipeType.SMELTING) > 0;
            return super.isItemValid(slot, stack);
        }
    };

    private final IItemHandler inputHandler = new RangedWrapper(inventory, 0, 3);
    private final IItemHandler fuelHandler = new RangedWrapper(inventory, 3, 4);
    private final IItemHandler outputHandler = new RangedWrapper(inventory, 4, 7);

    private int burnTime;
    private int totalBurnTime;
    private final int[] cookTimes = new int[3];

    protected final ContainerData dataAccess = new ContainerData() {
        @Override
        public int get(int index) {
            if (index == 0) return FirePitEntity.this.burnTime;
            if (index >= 1 && index <= 3) return FirePitEntity.this.cookTimes[index - 1];
            return 0;
        }

        @Override
        public void set(int index, int value) {
            if (index == 0) FirePitEntity.this.burnTime = value;
            if (index >= 1 && index <= 3) FirePitEntity.this.cookTimes[index - 1] = value;
        }

        @Override
        public int getCount() {
            return 4;
        }
    };

    public FirePitEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.FIRE_PIT_ENTITY.get(), pos, state);
    }

    public ItemStackHandler getInventory() {
        return this.inventory;
    }

    private boolean isFoodRecipe(ItemStack stack) {
        if (level == null || stack.isEmpty()) return false;
        RecipeManager.CachedCheck<SingleRecipeInput, SmeltingRecipe> check = RecipeManager.createCheck(RecipeType.SMELTING);
        var recipe = check.getRecipeFor(new SingleRecipeInput(stack), level);

        if (recipe.isEmpty()) return false;

        ItemStack result = recipe.get().value().getResultItem(level.registryAccess());
        return stack.has(DataComponents.FOOD) || result.has(DataComponents.FOOD);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, FirePitEntity blockEntity) {
        boolean wasBurning = blockEntity.burnTime > 0;
        boolean isDirty = false;

        if (blockEntity.burnTime > 0) {
            blockEntity.burnTime--;
        }

        ItemStack fuelStack = blockEntity.inventory.getStackInSlot(3);

        for (int i = 0; i < 3; i++) {
            ItemStack inputStack = blockEntity.inventory.getStackInSlot(i);

            if ((blockEntity.burnTime > 0 || !fuelStack.isEmpty()) && !inputStack.isEmpty()) {
                if (blockEntity.burnTime <= 0 && blockEntity.canSmelt(i)) {
                    blockEntity.burnTime = fuelStack.getBurnTime(RecipeType.SMELTING);
                    blockEntity.totalBurnTime = blockEntity.burnTime;

                    if (blockEntity.burnTime > 0) {
                        isDirty = true;
                        if (fuelStack.hasCraftingRemainingItem()) {
                            blockEntity.inventory.setStackInSlot(3, fuelStack.getCraftingRemainingItem());
                        } else {
                            fuelStack.shrink(1);
                        }
                    }
                }

                if (blockEntity.burnTime > 0 && blockEntity.canSmelt(i)) {
                    blockEntity.cookTimes[i]++;
                    if (blockEntity.cookTimes[i] >= 200) {
                        blockEntity.cookTimes[i] = 0;
                        blockEntity.smeltItem(i);
                        isDirty = true;
                    }
                } else {
                    blockEntity.cookTimes[i] = 0;
                }
            } else if (blockEntity.burnTime <= 0 && blockEntity.cookTimes[i] > 0) {
                blockEntity.cookTimes[i] = Math.max(blockEntity.cookTimes[i] - 2, 0);
                isDirty = true;
            }
        }

        if (wasBurning != (blockEntity.burnTime > 0)) {
            isDirty = true;
            if (state.hasProperty(FirePit.LIT)) {
                level.setBlock(pos, state.setValue(FirePit.LIT, blockEntity.burnTime > 0), 3);
            }
        }

        if (isDirty) {
            blockEntity.setChanged();
        }
    }

    private boolean canSmelt(int idx) {
        ItemStack input = this.inventory.getStackInSlot(idx);
        if (input.isEmpty() || level == null) return false;

        var recipe = level.getRecipeManager()
                .getRecipeFor(RecipeType.SMELTING, new SingleRecipeInput(input), level);

        if (recipe.isEmpty()) return false;

        ItemStack result = recipe.get().value().getResultItem(level.registryAccess());
        ItemStack output = this.inventory.getStackInSlot(idx + 4);

        if (output.isEmpty()) return true;
        if (!ItemStack.isSameItemSameComponents(output, result)) return false;

        return output.getCount() + result.getCount() <= output.getMaxStackSize();
    }

    private void smeltItem(int idx) {
        if (canSmelt(idx) && level != null) {
            ItemStack input = this.inventory.getStackInSlot(idx);
            var recipe = level.getRecipeManager()
                    .getRecipeFor(RecipeType.SMELTING, new SingleRecipeInput(input), level).orElse(null);

            if (recipe != null) {
                ItemStack result = recipe.value().getResultItem(level.registryAccess());
                ItemStack output = this.inventory.getStackInSlot(idx + 4);

                if (output.isEmpty()) {
                    this.inventory.setStackInSlot(idx + 4, result.copy());
                } else {
                    output.grow(result.getCount());
                }
                input.shrink(1);
            }
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        if (tag.contains("Inventory")) {
            this.inventory.deserializeNBT(registries, tag.getCompound("Inventory"));
        }
        this.burnTime = tag.getInt("BurnTime");
        this.totalBurnTime = tag.getInt("TotalBurnTime");
        int[] savedCookTimes = tag.getIntArray("CookTimes");
        for (int i = 0; i < Math.min(savedCookTimes.length, 3); i++) {
            this.cookTimes[i] = savedCookTimes[i];
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("Inventory", this.inventory.serializeNBT(registries));
        tag.putInt("BurnTime", this.burnTime);
        tag.putInt("TotalBurnTime", this.totalBurnTime);
        tag.putIntArray("CookTimes", this.cookTimes);
    }

    // --- PACKET HANDLING METHODS ---

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }

    @Override
    public void handleUpdateTag(CompoundTag tag, HolderLookup.Provider registries) {
        // Automatically unpacks data sent from the server upon entering render range
        this.loadAdditional(tag, registries);
    }

    @Override
    public Component getDisplayName() {
        return Component.translatable("block.simplemod.fire_pit");
    }

    @Nullable
    @Override
    public AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new FirePitMenu(containerId, playerInventory, this.inventory, this.dataAccess, this.worldPosition);
    }

    public IItemHandler getItemHandler(@Nullable Direction side) {
        if (side == Direction.UP) return inputHandler;
        if (side == Direction.DOWN) return outputHandler;
        return fuelHandler;
    }
}