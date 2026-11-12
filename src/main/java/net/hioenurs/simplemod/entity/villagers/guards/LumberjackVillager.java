package net.hioenurs.simplemod.entity.villagers.guards;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;

public class LumberjackVillager extends SwordmanVillager {
    public LumberjackVillager(EntityType<? extends GuardVillager> type, Level level) {
        super(type, level);
        // Replace sword with axe
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.WOODEN_AXE));
        this.setCanPickUpLoot(true);
    }

    /*
        TODO implement buying and selling of wood and bushes depending on Biome type
        TODO wood cutting goal
        TODO charcoal selling
        TODO structure idea, lumberjack camp
     */

    @Override
    protected void pickUpItem(ItemEntity itemEntity) {

        ItemStack newItem = itemEntity.getItem();
        ItemStack current = this.getMainHandItem();

        if (newItem.getItem() instanceof AxeItem) {
            if (this.isBetterSword(newItem, current)) {
                // drop old weapon
                if (!current.isEmpty()) {
                    this.spawnAtLocation(current);
                }
                // equip new sword
                this.setItemSlot(EquipmentSlot.MAINHAND, newItem.copy());

                // notify pickup
                this.take(itemEntity, newItem.getCount());

                // remove item entity
                itemEntity.discard();
            }
        }

        if (newItem.getItem() instanceof ArmorItem armor) {
            EquipmentSlot slot = armor.getEquipmentSlot();
            if (this.canTakeItem(newItem)) {
                this.setItemSlot(slot, newItem.copy());
                itemEntity.discard();
            }
        }
    }




    private boolean isBetterSword(ItemStack newAxe, ItemStack currentAxe) {

        if (!(currentAxe.getItem() instanceof AxeItem currentItem)) {
            return true;
        }

        AxeItem newItem = (AxeItem) newAxe.getItem();

        Tier newTier = newItem.getTier();
        Tier currentTier = currentItem.getTier();

        float newDamage = newItem.getTier().getAttackDamageBonus();
        float currentDamage = currentItem.getTier().getAttackDamageBonus();

        float newScore = newDamage + (float) newTier.getUses() / 1000 + newTier.getSpeed() / 10;
        float currentScore = currentDamage + (float) currentTier.getUses() / 1000 + currentTier.getSpeed() / 10;

        return newScore > currentScore;
    }
}

