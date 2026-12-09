package net.meee.betterladdersmod.fabric;

import net.fabricmc.api.ModInitializer;
import net.meee.betterladdersmod.BetterLadders;

public final class BetterLaddersFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        BetterLadders.init();
    }
}
