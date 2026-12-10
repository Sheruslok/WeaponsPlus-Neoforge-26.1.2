package com.sheruslok.datagen;

import com.sheruslok.vanillaweaponsexpansion.VanillaWeaponsExpansion;
import com.sheruslok.vanillaweaponsexpansion.sound.ModSounds;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.common.data.SoundDefinitionsProvider;

public class ModSoundsProvider extends SoundDefinitionsProvider {
    public ModSoundsProvider(PackOutput output) {
        super(output, VanillaWeaponsExpansion.MOD_ID);
    }

    @Override
    public void registerSounds() {
        add(ModSounds.BAT_HIT.get(), definition().subtitle("sound.vanillaweaponsexpansion.bat_hit").with(sound(Identifier.fromNamespaceAndPath(VanillaWeaponsExpansion.MOD_ID, "bat_hit"))));
    }
}
