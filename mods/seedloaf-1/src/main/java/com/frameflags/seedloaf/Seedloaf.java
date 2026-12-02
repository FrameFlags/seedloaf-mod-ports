package com.frameflags.seedloaf;

import net.fabricmc.api.ModInitializer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class Seedloaf implements ModInitializer {
    public static final String MOD_ID = "seedloaf";
    
    public static final Item SEED_LOAF = new Item(new Item.Settings().food(SeedloafFoodComponents.SEED_LOAF).maxCount(64));

    @Override
    public void onInitialize() {
        Registry.register(Registries.ITEM, Identifier.of(MOD_ID, "seed_loaf"), SEED_LOAF);
        SeedloafCreativeTab.register();
    }
}
