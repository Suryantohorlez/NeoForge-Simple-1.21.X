package net.hioenurs.simplemod.entity.animals;

import net.hioenurs.simplemod.block.ModBlocks;
import net.hioenurs.simplemod.entity.ModEntities;
import net.hioenurs.simplemod.item.ModItems;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class BeaverEntity extends Animal {
    public final AnimationState idleAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;
    public BeaverEntity(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void registerGoals(){
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PanicGoal(this, 2.0D));
        this.goalSelector.addGoal(2, new BreedGoal(this, 1.0D));
        this.goalSelector.addGoal(3, new FollowParentGoal(this, 1.25));
        this.goalSelector.addGoal(4, new RandomSwimmingGoal(this,10, 7));
        this.goalSelector.addGoal(5, new EatBlockGoal(this));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Animal.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 10d)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.FOLLOW_RANGE, 24D);
    }

    @Override
    public boolean isFood(ItemStack itemStack) {
        return itemStack.is(Items.OAK_WOOD) || itemStack.is(Items.SPRUCE_WOOD) || itemStack.is(Items.BIRCH_WOOD)
                || itemStack.is(Items.JUNGLE_WOOD) || itemStack.is(Items.DARK_OAK_WOOD)
                || itemStack.is(Items.ACACIA_WOOD) || itemStack.is(ModBlocks.MALUS_WOOD.asItem());
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {

        return ModEntities.BEAVER.get().create(level);
    }

    private void setupAnimationStates() {
        if(this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = 80;
            this.idleAnimationState.start(this.tickCount);
        } else {
            --this.idleAnimationTimeout;
        }
    }

    @Override
    public void tick() {
        super.tick();
        if(this.level().isClientSide()) {
            this.setupAnimationStates();
        }
    }


    /*
     TODO: make them strip logs
     TODO: make them build dams
     TODO: make them tamable
     TODO: make them stand up when idle and other animations
     TODO: create variants
     TODO: implement timberborn mechanics?
     TODO: make them hold small logs of wood while eating, similar to player use eating particles
     TODO: spawn near rivers
     TODO: create beaver hole as house similar to beehives but bigger cause beaver is bigger
     TODO: drop beaver skin to be able to wear as a hat, rest normal leather armor
     */
}
