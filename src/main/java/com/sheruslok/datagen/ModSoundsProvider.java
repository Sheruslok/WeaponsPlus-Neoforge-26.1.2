package com.sheruslok.datagen;

import com.sheruslok.crucibleforged.CrucibleForged;
import com.sheruslok.crucibleforged.sound.ModSounds;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.common.data.SoundDefinitionsProvider;

public class ModSoundsProvider extends SoundDefinitionsProvider {
    public ModSoundsProvider(PackOutput output) {
        super(output, CrucibleForged.MOD_ID);
    }

    @Override
    public void registerSounds() {
        add(ModSounds.BAT_HIT.get(), definition().subtitle("sound.crucibleforged.bat_hit").with(sound(Identifier.fromNamespaceAndPath(CrucibleForged.MOD_ID, "bat_hit"))));
    }
}
