package com.greatleonus.weaponsplus;

import com.greatleonus.datagen.ModItemTagsProvider;
import com.greatleonus.datagen.ModModelProvider;
import com.greatleonus.datagen.ModRecipeProvider;
import com.greatleonus.datagen.ModSoundsProvider;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = WeaponsPlus.MOD_ID)
public class WeaponsPlusDataGen {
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
