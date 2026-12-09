package net.meee.betterladdersmod;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class BetterLadders {
    public static final String MOD_ID = "betterladdersmod";
    public static final Logger LOGGER = LoggerFactory.getLogger("BetterLadders");

    private BetterLadders() {
    }

    public static void init() {
        LOGGER.info("Better Ladders (Continued) initialized");
    }
}
