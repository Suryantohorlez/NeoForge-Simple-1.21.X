package net.hioenurs.simplemod.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoodProperties {
    public static final FoodProperties FOOD_PROPERTIES_EXAMPLE = new FoodProperties.Builder().nutrition(3).saturationModifier(0.25F)
            .effect(() -> new MobEffectInstance(MobEffects.HEALTH_BOOST, 400), 0.35F).build();

    public static final FoodProperties OLIVES = new FoodProperties.Builder().nutrition(1).saturationModifier(0.05F).build();

    public static final FoodProperties OLIVE_OIL = new FoodProperties.Builder().nutrition(0).saturationModifier(0.00F).build();

    public static final FoodProperties CIDER = new FoodProperties.Builder().nutrition(15).saturationModifier(0.00F)
            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 400), 0.25F)
            .effect(() -> new MobEffectInstance(MobEffects.CONFUSION, 400), 0.15F).build();

    public static final FoodProperties CALVA = new FoodProperties.Builder().nutrition(30).saturationModifier(0.00F)
            .effect(() -> new MobEffectInstance(MobEffects.CONFUSION, 400), 0.33F)
            .effect(() -> new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 400), 0.1f).build();

    public static final FoodProperties BOUDIN = new FoodProperties.Builder().nutrition(8).saturationModifier(1.00F).build();

    public static final FoodProperties TRIPES = new FoodProperties.Builder().nutrition(10).saturationModifier(1.00F).build();

    public static final FoodProperties SIKILPAH= new FoodProperties.Builder().nutrition(7).saturationModifier(0.70F).build();

    public static final FoodProperties RAW_BEAR = new FoodProperties.Builder().nutrition(4).saturationModifier(0.50F).build();

    public static final FoodProperties RAW_SEA_FOOD = new FoodProperties.Builder().nutrition(2).saturationModifier(0.20F).build();

    public static final FoodProperties SEA_FOOD = new FoodProperties.Builder().nutrition(2).saturationModifier(0.25F).build();

    public static final FoodProperties AYRAN = new FoodProperties.Builder().nutrition(0).saturationModifier(0.20F).build();

    public static final FoodProperties YOGURT = new FoodProperties.Builder().nutrition(0).saturationModifier(0.40F).build();

    public static final FoodProperties LOKUM = new FoodProperties.Builder().nutrition(3).saturationModifier(0.00F).build();

    public static final FoodProperties HELVA = new FoodProperties.Builder().nutrition(5).saturationModifier(0.00F).build();

    public static final FoodProperties RASGULLA = new FoodProperties.Builder().nutrition(0).saturationModifier(0.00F).build();

}
