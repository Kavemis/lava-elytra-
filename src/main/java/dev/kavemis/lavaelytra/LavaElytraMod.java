package dev.kavemis.lavaelytra;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LavaElytraMod implements ModInitializer {
    public static final String MOD_ID = "lavaelytra";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Lava Elytra iniciado!");
    }
}
