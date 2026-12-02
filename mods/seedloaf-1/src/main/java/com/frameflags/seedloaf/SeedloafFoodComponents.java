package com.frameflags.seedloaf;

import net.minecraft.component.type.FoodComponent;

public class SeedloafFoodComponents {
    public static final FoodComponent SEED_LOAF = new FoodComponent.Builder()
        .nutrition(6)
        .saturationModifier(0.6f)
        .build();
}
