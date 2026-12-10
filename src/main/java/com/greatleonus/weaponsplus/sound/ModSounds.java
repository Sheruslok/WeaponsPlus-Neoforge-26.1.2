package com.greatleonus.weaponsplus.sound;

import com.greatleonus.weaponsplus.WeaponsPlus;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENT = DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, WeaponsPlus.MOD_ID);

    public static final Supplier<SoundEvent> BAT_HIT = SOUND_EVENT.register("bat_hit", () -> SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(WeaponsPlus.MOD_ID, "bat_hit")));

    public static void register(IEventBus eventBus) {
        SOUND_EVENT.register(eventBus);
    }
}
