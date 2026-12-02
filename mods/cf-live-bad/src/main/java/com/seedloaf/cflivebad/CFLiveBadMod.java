package com.seedloaf.cflivebad;

import net.fabricmc.api.DedicatedServerModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CFLiveBadMod implements DedicatedServerModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("cf-live-bad");

    public static final String MOD_LOADED = "[CF-PORTER-SENTINEL] MOD_LOADED";
    public static final String HELLO_IN_GAME = "[CF-PORTER-SENTINEL] HELLO_IN_GAME hello";

    @Override
    public void onInitializeServer() {
        LOGGER.info(MOD_LOADED);
        LOGGER.info(HELLO_IN_GAME);
    }
}
