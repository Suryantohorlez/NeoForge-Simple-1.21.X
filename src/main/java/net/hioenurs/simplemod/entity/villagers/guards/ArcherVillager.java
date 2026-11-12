package net.hioenurs.simplemod.entity.villagers.guards;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.RangedBowAttackGoal;
import net.minecraft.world.entity.ai.goal.RangedCrossbowAttackGoal;
import net.minecraft.world.entity.monster.AbstractIllager;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;

public class ArcherVillager extends GuardVillager implements RangedAttackMob {

    public ArcherVillager(EntityType<? extends GuardVillager> type, Level level) {
        super(type, level);
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.BOW));

    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
         //Remove crossbow attack goal
        this.goalSelector.getAvailableGoals().removeIf(goal ->
                goal.getGoal() instanceof RangedCrossbowAttackGoal<?>);

        // Add bow ranged attack goal
        this.goalSelector.addGoal(2, new RangedBowAttackGoal(this, (double)0.75F, 30, 15.0F));

    }

    @Override
    public boolean canFireProjectileWeapon(ProjectileWeaponItem weapon) {
        return weapon instanceof BowItem;
    }

    public Pose getArmPose() {
        ItemStack stack = this.getMainHandItem();

        if (this.isAggressive()) {
            return Pose.BOW_AND_ARROW;
        }

        return Pose.NEUTRAL;
    }

    @Override
    public void performRangedAttack(LivingEntity target, float distanceFactor) {
        ItemStack weapon = this.getItemInHand(ProjectileUtil.getWeaponHoldingHand(this, (item) -> item instanceof BowItem));
        ItemStack itemstack1 = this.getProjectile(weapon);
        AbstractArrow abstractarrow = this.getArrow(itemstack1, distanceFactor, weapon);
        Item var7 = weapon.getItem();
        if (var7 instanceof ProjectileWeaponItem weaponItem) {
            abstractarrow = weaponItem.customArrow(abstractarrow, itemstack1, weapon);
        }

        double d0 = target.getX() - this.getX();
        double d1 = target.getY(0.3333333333333333) - abstractarrow.getY();
        double d2 = target.getZ() - this.getZ();
        double d3 = Math.sqrt(d0 * d0 + d2 * d2);
        abstractarrow.shoot(d0, d1 + d3 * (double)0.2F, d2, 1.6F, (float)(14 - this.level().getDifficulty().getId() * 4));
        this.playSound(SoundEvents.ARROW_SHOOT, 1.0F, 1.0F / (this.getRandom().nextFloat() * 0.4F + 0.8F));
        this.level().addFreshEntity(abstractarrow);
    }

    protected AbstractArrow getArrow(ItemStack arrow, float velocity, @Nullable ItemStack weapon) {
        return ProjectileUtil.getMobArrow(this, arrow, velocity, weapon);
    }

    @Override
    public boolean canTakeItem(ItemStack stack) {
        if (!(stack.getItem() instanceof ArmorItem armor)) {
            return super.canTakeItem(stack);
        }

        // Only leather armor
        if (armor.getMaterial() != ArmorMaterials.LEATHER) {
            return false;
        }

        EquipmentSlot slot = armor.getEquipmentSlot();
        ItemStack current = this.getItemBySlot(slot);

        if (current.isEmpty()) {
            return true;
        }

        // Compare durability
        int newDurability = stack.getMaxDamage() - stack.getDamageValue();
        int currentDurability = current.getMaxDamage() - current.getDamageValue();

        return newDurability > currentDurability;
    }


    /*
    TODO: make it only wear leather armor
     */
}
