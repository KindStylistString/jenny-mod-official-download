package com.jennymod;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod("jenny_mod_archive")
public class JennyArchiveMain {
    public static final Logger LOGGER = LogManager.getLogger();
    public static final String MOD_ID = "jenny_mod_archive";

    public JennyArchiveMain() {
        LOGGER.info("Initializing Jenny Mod (Archive Hub)...");
    }

    @SubscribeEvent
    public void onCommonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("Registering archived NPC entities...");
    }
}
