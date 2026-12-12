package com.sheruslok.crucibleforged;

import com.sheruslok.crucibleforged.creativetab.ModCreativeModeTabs;
import com.sheruslok.crucibleforged.item.ModItems;
import com.sheruslok.crucibleforged.sound.ModSounds;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file. Dont Change
@Mod(CrucibleForged.MOD_ID)
public class CrucibleForged {
    public static final String MOD_ID = "crucibleforged"; // Mod ID for easy reference
    public static final Logger LOGGER = LogUtils.getLogger(); // Logger, describes application flow, errors, warnings, events, etc

    // Constructor. Automatically recognises modEventBus and modContainer. FML is Forge Mod Loader
    public CrucibleForged(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        ModItems.register(modEventBus);
        ModCreativeModeTabs.register(modEventBus);
        ModSounds.register(modEventBus);

        NeoForge.EVENT_BUS.register(this);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }
}
