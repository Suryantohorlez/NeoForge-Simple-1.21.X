package net.hioenurs.simplemod.entity.animals;

import net.hioenurs.simplemod.entity.villagers.guards.GuardVillager;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class LionEntity extends Animal {
    private static final EntityDataAccessor<Boolean> GENDER =
             SynchedEntityData.defineId(LionEntity.class, EntityDataSerializers.BOOLEAN);


    protected LionEntity(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public Iterable<ItemStack> getArmorSlots() {
        return null;
    }

    @Override
    public ItemStack getItemBySlot(EquipmentSlot equipmentSlot) {
        return null;
    }

    @Override
    public void setItemSlot(EquipmentSlot equipmentSlot, ItemStack itemStack) {

    }

    @Override
    public HumanoidArm getMainArm() {
        return null;
    }

    @Override
    public boolean isFood(ItemStack itemStack) {
        return itemStack.is(Items.PORKCHOP) || itemStack.is(Items.BEEF);
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel serverLevel, AgeableMob ageableMob) {
        return null;
    }
    /*
        TODO: make the animal ridable for the player, tameable, hapiness stat, different model depending on gender
        TODO:different texture depending on gender, variants -> {scar,simba,normal,syrian lion, albino} Cub might be different might not be
        TODO: make it drop lions hat for armor, custom lionhat armor
        TODO: make a 1 high and 2 wide block for the lion to lay on just like zoo Tycoon
        TODO: implement sounds
        TODO: make a zoo keeper hat, able to see the Hapiness of the animals based on food, environment and foliage
        TODO: update savanha to have more foliage similar to zoo tycoon
        TODO: create tanning rack to tann leather on such that it can be properly used
        TODO: make only the females hunt?
        TODO: regeneration of health by giving food or medicine
        TODO: create prides denn or create sleeping animation with zzz above.
        TODO: if in exhibit look for meat pile
     */
}
