package com.armorgirls;

import net.fabricmc.api.ClientModInitializer;

/** Client entrypoint. Stage 1: only proves the mod loads. */
public class ArmorGirlsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ArmorGirls.LOGGER.info("Armor Girls loaded (stage 1: build check only).");
    }
}
