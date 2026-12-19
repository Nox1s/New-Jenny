package com.schnurritv.sexmod;

import com.schnurritv.sexmod.network.ModNetworking;
import com.schnurritv.sexmod.registry.ModBiomeSpawns;
import com.schnurritv.sexmod.registry.ModBlocks;
import com.schnurritv.sexmod.registry.ModCreativeTabs;
import com.schnurritv.sexmod.registry.ModEntities;
import com.schnurritv.sexmod.registry.ModItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SexMod implements ModInitializer {
    public static final String MOD_ID = "sexmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModBlocks.initialize();
        ModItems.initialize();
        ModEntities.initialize();
        ModBiomeSpawns.initialize();
        ModCreativeTabs.initialize();
        ModNetworking.register();
        LOGGER.info("SexMod Fabric 26.3+ initialized");
    }
}
