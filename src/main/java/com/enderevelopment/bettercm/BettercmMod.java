package com.enderevelopment.bettercm;

import net.fabricmc.api.ModInitializer;

public final class BettercmMod implements ModInitializer {
    public static final String MOD_ID = "bettercm_core";

    @Override
    public void onInitialize() {
        ModItems.init();
        ModCommands.init();
        ModEvents.init();
    }
}
