package com.sheruslok.vanillaweaponsexpansion.creativetab;

import com.sheruslok.vanillaweaponsexpansion.VanillaWeaponsExpansion;
import com.sheruslok.vanillaweaponsexpansion.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, VanillaWeaponsExpansion.MOD_ID);

    public static final Supplier<CreativeModeTab> WEAPONS_PLUS = CREATIVE_MODE_TABS.register("vanilla_weapons_expansion_tab", () -> CreativeModeTab.builder()
            .icon(() -> new ItemStack(ModItems.DIAMOND_DAGGER.get()))
            .title(Component.translatable("creativetab.vanillaweaponsexpansion.vanilla_weapons_expansion"))
            .displayItems((itemDisplayParameters, output) -> {
                output.accept(ModItems.WOODEN_DAGGER);
                output.accept(ModItems.STONE_DAGGER);
                output.accept(ModItems.COPPER_DAGGER);
                output.accept(ModItems.GOLDEN_DAGGER);
                output.accept(ModItems.IRON_DAGGER);
                output.accept(ModItems.DIAMOND_DAGGER);
                output.accept(ModItems.NETHERITE_DAGGER);

                output.accept(ModItems.POISON_TIPPED_WOODEN_DAGGER);
                output.accept(ModItems.POISON_TIPPED_STONE_DAGGER);
                output.accept(ModItems.POISON_TIPPED_COPPER_DAGGER);
                output.accept(ModItems.POISON_TIPPED_GOLDEN_DAGGER);
                output.accept(ModItems.POISON_TIPPED_IRON_DAGGER);
                output.accept(ModItems.POISON_TIPPED_DIAMOND_DAGGER);
                output.accept(ModItems.POISON_TIPPED_NETHERITE_DAGGER);

                output.accept(ModItems.WOODEN_BAT);
                output.accept(ModItems.STONE_BAT);
                output.accept(ModItems.COPPER_BAT);
                output.accept(ModItems.GOLDEN_BAT);
                output.accept(ModItems.IRON_BAT);
                output.accept(ModItems.DIAMOND_BAT);
                output.accept(ModItems.NETHERITE_BAT);
            })
            .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
