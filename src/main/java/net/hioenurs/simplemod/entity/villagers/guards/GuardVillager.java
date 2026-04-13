package net.hioenurs.simplemod.entity.villagers.guards;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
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
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.VillagerData;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.entity.npc.VillagerType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;

import static net.minecraft.world.entity.npc.VillagerType.*;


public class GuardVillager extends AbstractIllager implements CrossbowAttackMob {

    private static final EntityDataAccessor<Boolean> IS_CHARGING_CROSSBOW =
            SynchedEntityData.defineId(GuardVillager.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<VillagerData> DATA_GUARD_DATA =
            SynchedEntityData.defineId(GuardVillager.class, EntityDataSerializers.VILLAGER_DATA);

    public GuardVillager(EntityType<? extends GuardVillager> type, Level level) {
        super(type, level);
        this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.CROSSBOW));
        this.setCanPickUpLoot(true); // prevents picking up banners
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
        this.goalSelector.addGoal(2, new RangedCrossbowAttackGoal<>(this, 1.0D, 8.0F));
        this.goalSelector.addGoal(3, new RandomStrollGoal(this, 0.8D));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Villager.class, 8.0F));
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));

        // Target hostile mobs
        this.targetSelector.addGoal(1,
                new HurtByTargetGoal(this).setAlertOthers(GuardVillager.class));
        this.targetSelector.addGoal(2,
                new NearestAttackableTargetGoal<>(this, Monster.class, true,
                        target -> !(target instanceof GuardVillager)));
        this.targetSelector.addGoal(3,
                new NearestAttackableTargetGoal<>(this, AbstractIllager.class, true));
        this.targetSelector.addGoal(4,
                new NearestAttackableTargetGoal<>(this, Slime.class, true));
    }

    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(IS_CHARGING_CROSSBOW, false);
        builder.define(DATA_GUARD_DATA, new VillagerData(VillagerType.PLAINS, VillagerProfession.NONE, 1));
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

    @Override
    public void applyRaidBuffs(ServerLevel serverLevel, int i, boolean b) {

    }

    @Override
    public SoundEvent getCelebrateSound() {
        return null;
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

    // Arm pose
    @Override
    public IllagerArmPose getArmPose() {
        ItemStack stack = this.getMainHandItem();
        if (this.isChargingCrossbow()) {
            return IllagerArmPose.CROSSBOW_CHARGE;
        }

        if (stack.getItem() instanceof CrossbowItem && CrossbowItem.isCharged(stack)) {
            return IllagerArmPose.CROSSBOW_HOLD;
        }

        if (this.isAggressive()) {
            return IllagerArmPose.ATTACKING;
        }

        return IllagerArmPose.NEUTRAL;
    }

    private boolean isChargingCrossbow() {
        return this.entityData.get(IS_CHARGING_CROSSBOW);
    }

    @Override
    public boolean canBeSeenAsEnemy() {
        return false;
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, SpawnGroupData spawnData) {
        spawnData = super.finalizeSpawn(level, difficulty, spawnType, spawnData);

        this.setGuardType(VillagerType.byBiome(level.getBiome(this.blockPosition()))
        );

        return spawnData;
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