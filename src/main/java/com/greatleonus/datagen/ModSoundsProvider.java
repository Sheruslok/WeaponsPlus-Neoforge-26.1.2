package com.greatleonus.datagen;

import com.greatleonus.weaponsplus.WeaponsPlus;
import com.greatleonus.weaponsplus.sound.ModSounds;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.common.data.SoundDefinitionsProvider;

public class ModSoundsProvider extends SoundDefinitionsProvider {
    public ModSoundsProvider(PackOutput output) {
        super(output, WeaponsPlus.MOD_ID);
    }

    @Override
    public void registerSounds() {
        add(ModSounds.BAT_HIT.get(), definition().subtitle("sound.weaponsplus.bat_hit").with(sound(Identifier.fromNamespaceAndPath(WeaponsPlus.MOD_ID, "bat_hit"))));
    }
}
