package com.seedloaf;

import net.fabricmc.api.ModInitializer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Seedloaf implements ModInitializer {
    public static final String MOD_ID = "seedloaf";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final String MOD_LOADED = "[CF-PORTER-SENTINEL] MOD_LOADED";
    public static final String HELLO_IN_GAME = "[CF-PORTER-SENTINEL] HELLO_IN_GAME seedloaf";

    public static final Item SEED_LOAF = new Item(new Item.Settings().food(SeedloafFoodComponents.SEED_LOAF).maxCount(64));

    @Override
    public void onInitialize() {
        Registry.register(Registries.ITEM, Identifier.of(MOD_ID, "seed_loaf"), SEED_LOAF);
        SeedloafCreativeTab.register();
        LOGGER.info(MOD_LOADED);
        LOGGER.info(HELLO_IN_GAME);
    }
}