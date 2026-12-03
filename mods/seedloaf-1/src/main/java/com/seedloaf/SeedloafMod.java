package com.seedloaf;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class SeedloafMod {
    public static final String ITEM = "[CF-PORTER-SENTINEL] ITEM seedloaf";
    public static final String RECIPE = "[CF-PORTER-SENTINEL] RECIPE seedloaf";
    
    public static final Item SEEDLOAF_ITEM = Registries.ITEM.get(Identifier.of("seedloaf", "seed_loaf"));
    public static final String SEEDLOAF_RECIPE = "seedloaf:seed_loaf";
}
