package net.hioenurs.simplemod.entity.villagers.guards;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.npc.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.Nullable;

import static net.minecraft.world.entity.npc.VillagerType.*;


public class GuardVillager extends AbstractVillager implements CrossbowAttackMob {

    private static final EntityDataAccessor<Boolean> IS_CHARGING_CROSSBOW =
            SynchedEntityData.defineId(GuardVillager.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<VillagerData> DATA_GUARD_DATA =
            SynchedEntityData.defineId(GuardVillager.class, EntityDataSerializers.VILLAGER_DATA);

    public GuardVillager(EntityType<? extends GuardVillager> type, Level level) {
        super(type, level);
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.CROSSBOW));
        this.setCanPickUpLoot(true); // prevents picking up banners
    }

    /*
     TODO: make villagers turn into guards and other classes depending of a block like, armor rack, weapon rack etc
     TODO: make them wear armor or give custom guard, archer, lumberjack, Swordman profession clothes
     */

    public static enum Pose {
        CROSSED,
        ATTACKING,
        SPELLCASTING,
        BOW_AND_ARROW,
        CROSSBOW_HOLD,
        CROSSBOW_CHARGE,
        CELEBRATING,
        NEUTRAL;
    }


    // Attributes
    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 24.0D)
                .add(Attributes.MOVEMENT_SPEED, (double) 0.35F)
                .add(Attributes.ATTACK_DAMAGE, 5.0D)
                .add(Attributes.FOLLOW_RANGE, 32.0D);
    }

    // Goals
    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));

        // Priority 1: The Crossbow Goal
        // Increase the range (8.0F is very short; vanilla Pillagers use 12.0F - 15.0F)
        this.goalSelector.addGoal(1, new RangedCrossbowAttackGoal<>(this, 1.0D, 12.0F));

        // Add this: It forces the Guard to actually move toward the enemy if they are too far
        this.goalSelector.addGoal(2, new MoveTowardsTargetGoal(this, 0.9D, 12.0F));

        this.goalSelector.addGoal(3, new RandomStrollGoal(this, 0.8D));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers(GuardVillager.class));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Monster.class, true));
    }

    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(IS_CHARGING_CROSSBOW, false);
        builder.define(DATA_GUARD_DATA, new VillagerData(VillagerType.PLAINS, VillagerProfession.NONE, 1));
    }

    @Override
    protected void rewardTradeXp(MerchantOffer merchantOffer) {

    }

    // VillagerData access
    public VillagerType getGuardType() {
        return this.getGuardData().getType();
    }

    public void setGuardType(VillagerType type) {
        this.setGuardData(this.getGuardData().setType(type));
    }

    public VillagerData getGuardData() {
        return this.entityData.get(DATA_GUARD_DATA);
    }

    public void setGuardData(VillagerData data) {
        this.entityData.set(DATA_GUARD_DATA, data);
    }



    // Friendly behaviour
    @Override
    public boolean isAlliedTo(Entity entity) {

        if (entity instanceof Player) return true;
        if (entity instanceof Villager) return true;
        if (entity instanceof IronGolem) return true;
        if (entity instanceof GuardVillager) return true;
        if (entity instanceof AbstractIllager) return false;
        if (entity instanceof Monster) return false;


        return super.isAlliedTo(entity);
    }

    @Override
    public boolean isSensitiveToWater() {
        // Just a dummy check some mobs use, but doesn't affect much else
        return false;
    }

    // Crossbow shooting
    @Override
    public void performRangedAttack(LivingEntity target, float distanceFactor) {
        this.performCrossbowAttack(this, 1.6F);
    }

    @Override
    public void setChargingCrossbow(boolean charging) {
        this.entityData.set(IS_CHARGING_CROSSBOW, charging);
    }

    @Override
    public void onCrossbowAttackPerformed() {
        this.setChargingCrossbow(false);
    }

    @Override
    public boolean canFireProjectileWeapon(ProjectileWeaponItem weapon) {
        return weapon instanceof CrossbowItem;
    }

    public boolean isCharging() {
        return this.entityData.get(IS_CHARGING_CROSSBOW);
    }

    // Arm pose
    public Pose getArmPose() {
        if (this.isCharging()) {
            return Pose.CROSSBOW_CHARGE;
        }

        ItemStack stack = this.getMainHandItem();
        if (stack.getItem() instanceof CrossbowItem && CrossbowItem.isCharged(stack)) {
            return Pose.CROSSBOW_HOLD;
        }

        if (this.isAggressive()) {
            return Pose.ATTACKING;
        }

        return Pose.NEUTRAL;
    }

    private boolean isChargingCrossbow() {
        return this.entityData.get(IS_CHARGING_CROSSBOW);
    }

    @Override
    public boolean canBeSeenAsEnemy() {
        return true; // Change this to true!
    }

    public void aiStep() {  
        super.aiStep();

        if (!this.level().isClientSide) {
            // If we have a target, force aggressive state so the Crossbow AI ticks
            if (this.getTarget() != null) {
                this.setAggressive(true);
            } else {
                // Only stop being aggressive if we aren't mid-charge
                if (!this.isCharging()) {
                    this.setAggressive(false);
                }
            }
        }
    }

    @Override
    public ItemStack getProjectile(ItemStack weaponStack) {
        if (weaponStack.getItem() instanceof ProjectileWeaponItem) {
            // This tells the AI that even if the Guard's inventory is empty,
            // it can "find" an arrow to shoot.
            return new ItemStack(Items.ARROW);
        }
        return ItemStack.EMPTY;
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, SpawnGroupData spawnData) {
        spawnData = super.finalizeSpawn(level, difficulty, spawnType, spawnData);

        this.setGuardType(VillagerType.byBiome(level.getBiome(this.blockPosition()))
        );

        return spawnData;
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel serverLevel, AgeableMob ageableMob) {
        return null;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putString("GuardData", this.getGuardData().toString());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);

        VillagerType type = VillagerType.byBiome(this.level().getBiome(this.blockPosition()));
        VillagerProfession profession = VillagerProfession.NONE;

        int level = tag.getInt("GuardLevel");

        this.setGuardData(new VillagerData(type, profession, level));
    }

    @Override
    protected void updateTrades() {

    }

    @Override
    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return SoundEvents.VILLAGER_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.VILLAGER_DEATH;
    }

    @Override
    protected void pickUpItem(ItemEntity itemEntity) {

        ItemStack newItem = itemEntity.getItem();
        //ItemStack current = this.getBodyArmorItem();
        if (newItem.getItem() instanceof ArmorItem armor) {
            EquipmentSlot slot = armor.getEquipmentSlot();
            if (this.canTakeItem(newItem)) {
                // dye armor
                if (armor.getMaterial() == ArmorMaterials.LEATHER) {
                    setLeatherColor(newItem, getBiomeArmorColor());
                }
                this.setItemSlot(slot, newItem.copy());
                itemEntity.discard();
            }
        }

    }
    private void setLeatherColor(ItemStack stack, int color) {

        CompoundTag tag;
        CompoundTag display;

       // if (stack.has(tag)) {
         //   tag = stack.getTag();
       // } else {
       //     tag = new CompoundTag();
         //   stack.setTag(tag);
       // }

        //CompoundTag display;
       // if (tag.contains("display", 10)) { // 10 = CompoundTag
         //   display = tag.getCompound("display");
       // } else {
        //    display = new CompoundTag();
         //   tag.put("display", display);
        //}

        //display.putInt("color", color);
    }

    private int getBiomeArmorColor() {
        VillagerType type = this.getGuardType();
            if (type == DESERT) return DyeColor.GREEN.hashCode(); // cactus
            if (type == JUNGLE) return  DyeColor.BROWN.hashCode(); // cacao brown
            if (type == SAVANNA) return  DyeColor.ORANGE.hashCode(); // orange
            if (type == SNOW) return  DyeColor.LIGHT_BLUE.hashCode(); // light blue
            if (type == SWAMP) return  DyeColor.PURPLE.hashCode(); // purple
            if (type == TAIGA) return  DyeColor.BLUE.hashCode(); // blue
            else return  DyeColor.YELLOW.hashCode(); // yellow
    }

    @Override
    public boolean canTakeItem(ItemStack stack) {
        if (!(stack.getItem() instanceof ArmorItem armor)) {
            return super.canTakeItem(stack);
        }

        EquipmentSlot slot = armor.getEquipmentSlot();
        ItemStack current = this.getItemBySlot(slot);

        if (current.isEmpty()) {
            return true;
        }

        if (!(current.getItem() instanceof ArmorItem currentArmor)) {
            return true;
        }

        // Compare protection value
        if (armor.getDefense() > currentArmor.getDefense()) {
            return true;
        }

        // If equal defense, compare durability
        if (armor.getDefense() == currentArmor.getDefense()) {
            return stack.getDamageValue() < current.getDamageValue();
        }

        return false;
    }

}