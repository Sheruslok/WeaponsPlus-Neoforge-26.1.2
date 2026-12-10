package com.sheruslok.vanillaweaponsexpansion;

import com.sheruslok.datagen.ModItemTagsProvider;
import com.sheruslok.datagen.ModModelProvider;
import com.sheruslok.datagen.ModRecipeProvider;
import com.sheruslok.datagen.ModSoundsProvider;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = VanillaWeaponsExpansion.MOD_ID)
public class VanillaWeaponsExpansionDataGen {
    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        var lookupProvider = event.getLookupProvider();

        generator.addProvider(true, new ModModelProvider(packOutput));
        generator.addProvider(true, new ModRecipeProvider.Runner(packOutput, lookupProvider));
        generator.addProvider(true, new ModItemTagsProvider(packOutput, lookupProvider));
        generator.addProvider(true, new ModSoundsProvider(packOutput));
    }
}
