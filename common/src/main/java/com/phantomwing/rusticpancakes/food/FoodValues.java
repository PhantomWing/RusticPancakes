package com.phantomwing.rusticpancakes.food;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Items;

public class FoodValues {
    // Cooking products
    public static final FoodProperties BATTER = (new FoodProperties.Builder())
            .nutrition(2).saturationModifier(0.2F)
            .effect(new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.3F).fast().usingConvertsTo(Items.BOWL).build();
    public static final FoodProperties SYRUP = (new FoodProperties.Builder())
            .nutrition(2).saturationModifier(0.2F)
            .effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 300, 0, false, false), 1.0F).build();

    // Pancakes
    public static final FoodProperties PANCAKE = (new FoodProperties.Builder())
            .nutrition(4).saturationModifier(0.6F).build();
    public static final FoodProperties HONEY_PANCAKE = (new FoodProperties.Builder())
            .nutrition(4).saturationModifier(0.6F)
            .effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 900, 0, false, false), 1.0F).build();
    public static final FoodProperties CHOCOLATE_PANCAKE = (new FoodProperties.Builder())
            .nutrition(4).saturationModifier(0.6F)
            .effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 900, 0, false, false), 1.0F).build();
    public static final FoodProperties CHERRY_BLOSSOM_PANCAKE = (new FoodProperties.Builder())
            .nutrition(4).saturationModifier(0.6F)
            .effect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 600, 0, false, false), 1.0F).build();
    public static final FoodProperties VEGETABLE_PANCAKE = (new FoodProperties.Builder())
            .nutrition(4).saturationModifier(0.6F)
            .effect(new MobEffectInstance(MobEffects.DIG_SPEED, 600, 0, false, false), 1.0F).build();
    public static final FoodProperties PUMPKIN_PANCAKE = (new FoodProperties.Builder())
            .nutrition(4).saturationModifier(0.6F)
            .effect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 600, 0, false, false), 1.0F).build();
    public static final FoodProperties FROZEN_PANCAKE = (new FoodProperties.Builder())
            .nutrition(4).saturationModifier(0.6F)
            .effect(new MobEffectInstance(MobEffects.NIGHT_VISION, 900, 0, false, false), 1.0F).build();
}