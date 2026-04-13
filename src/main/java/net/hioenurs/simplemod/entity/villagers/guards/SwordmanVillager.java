package net.hioenurs.simplemod.entity.villagers.guards;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RangedCrossbowAttackGoal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.AbstractIllager;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;

public class SwordmanVillager extends GuardVillager {
    public SwordmanVillager(EntityType<? extends GuardVillager> type, Level level) {
        super(type, level);
        // Replace crossbow with sword
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.WOODEN_SWORD));
        this.setCanPickUpLoot(true);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        // Remove crossbow attack goal
        this.goalSelector.getAvailableGoals().removeIf(goal ->
                goal.getGoal() instanceof RangedCrossbowAttackGoal<?>);

        // Add melee attack
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 0.8F, false));
    }

    @Override
    public AbstractIllager.IllagerArmPose getArmPose() {
        if (this.isAggressive()) {
            return IllagerArmPose.ATTACKING;
        }
        return IllagerArmPose.NEUTRAL;
    }

    @Override
    protected void pickUpItem(ItemEntity itemEntity) {

        ItemStack newItem = itemEntity.getItem();
        ItemStack current = this.getMainHandItem();

        if (newItem.getItem() instanceof SwordItem) {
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


    private boolean isBetterSword(ItemStack newSword, ItemStack currentSword) {

        if (!(currentSword.getItem() instanceof SwordItem)) {
            return true;
        }

        SwordItem newItem = (SwordItem) newSword.getItem();
        SwordItem currentItem = (SwordItem) currentSword.getItem();

        Tier newTier = newItem.getTier();
        Tier currentTier = currentItem.getTier();

        float newDamage = newItem.getTier().getAttackDamageBonus();
        float currentDamage = currentItem.getTier().getAttackDamageBonus();

        float newScore = newDamage + newTier.getUses()/1000 + newTier.getSpeed()/10;
        float currentScore = currentDamage + currentTier.getUses()/1000 + currentTier.getSpeed()/10;

        return newScore > currentScore;

    }

}
