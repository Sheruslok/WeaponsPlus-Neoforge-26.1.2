package com.sheruslok.vanillaweaponsexpansion.item;

import com.sheruslok.vanillaweaponsexpansion.VanillaWeaponsExpansion;
import com.sheruslok.vanillaweaponsexpansion.item.custom.BatItem;
import com.sheruslok.vanillaweaponsexpansion.item.custom.DaggerItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ToolMaterial;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems extends Items {
    // Define the Deferred Register
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(VanillaWeaponsExpansion.MOD_ID);

    public static final DeferredItem<Item> WOODEN_DAGGER = ITEMS.registerItem("wooden_dagger", properties -> new DaggerItem(properties.sword(ToolMaterial.WOOD, 0.5f, -1.8f)));
    public static final DeferredItem<Item> STONE_DAGGER = ITEMS.registerItem("stone_dagger", properties -> new DaggerItem(properties.sword(ToolMaterial.STONE, 0.5f, -1.8f)));
    public static final DeferredItem<Item> COPPER_DAGGER = ITEMS.registerItem("copper_dagger", properties -> new DaggerItem(properties.sword(ToolMaterial.COPPER, 0.5f, -1.8f)));
    public static final DeferredItem<Item> GOLDEN_DAGGER = ITEMS.registerItem("golden_dagger", properties -> new DaggerItem(properties.sword(ToolMaterial.GOLD, 0.5f, -1.8f)));
    public static final DeferredItem<Item> IRON_DAGGER = ITEMS.registerItem("iron_dagger", properties -> new DaggerItem(properties.sword(ToolMaterial.IRON, 0.5f, -1.8f)));
    public static final DeferredItem<Item> DIAMOND_DAGGER = ITEMS.registerItem("diamond_dagger", properties -> new DaggerItem(properties.sword(ToolMaterial.DIAMOND, 0.5f, -1.8f)));
    public static final DeferredItem<Item> NETHERITE_DAGGER = ITEMS.registerItem("netherite_dagger", properties -> new DaggerItem(properties.sword(ToolMaterial.NETHERITE, 0.5f, -1.8f)));

    public static final DeferredItem<Item> POISON_TIPPED_WOODEN_DAGGER = ITEMS.registerItem("poison_tipped_wooden_dagger", properties -> new DaggerItem(properties.sword(ToolMaterial.WOOD, 0.5f, -1.8f)));
    public static final DeferredItem<Item> POISON_TIPPED_STONE_DAGGER = ITEMS.registerItem("poison_tipped_stone_dagger", properties -> new DaggerItem(properties.sword(ToolMaterial.STONE, 0.5f, -1.8f)));
    public static final DeferredItem<Item> POISON_TIPPED_COPPER_DAGGER = ITEMS.registerItem("poison_tipped_copper_dagger", properties -> new DaggerItem(properties.sword(ToolMaterial.COPPER, 0.5f, -1.8f)));
    public static final DeferredItem<Item> POISON_TIPPED_GOLDEN_DAGGER = ITEMS.registerItem("poison_tipped_golden_dagger", properties -> new DaggerItem(properties.sword(ToolMaterial.GOLD, 0.5f, -1.8f)));
    public static final DeferredItem<Item> POISON_TIPPED_IRON_DAGGER = ITEMS.registerItem("poison_tipped_iron_dagger", properties -> new DaggerItem(properties.sword(ToolMaterial.IRON, 0.5f, -1.8f)));
    public static final DeferredItem<Item> POISON_TIPPED_DIAMOND_DAGGER = ITEMS.registerItem("poison_tipped_diamond_dagger", properties -> new DaggerItem(properties.sword(ToolMaterial.DIAMOND, 0.5f, -1.8f)));
    public static final DeferredItem<Item> POISON_TIPPED_NETHERITE_DAGGER = ITEMS.registerItem("poison_tipped_netherite_dagger", properties -> new DaggerItem(properties.sword(ToolMaterial.NETHERITE, 0.5f, -1.8f)));

    public static final DeferredItem<Item> WOODEN_BAT = ITEMS.registerItem("wooden_bat", properties -> new BatItem(properties.sword(ToolMaterial.WOOD, 1.0f, -2.4f)));
    public static final DeferredItem<Item> STONE_BAT = ITEMS.registerItem("stone_bat", properties -> new BatItem(properties.sword(ToolMaterial.STONE, 1.0f, -2.4f)));
    public static final DeferredItem<Item> COPPER_BAT = ITEMS.registerItem("copper_bat", properties -> new BatItem(properties.sword(ToolMaterial.COPPER, 1.0f, -2.4f)));
    public static final DeferredItem<Item> GOLDEN_BAT = ITEMS.registerItem("golden_bat", properties -> new BatItem(properties.sword(ToolMaterial.GOLD, 1.0f, -2.4f)));
    public static final DeferredItem<Item> IRON_BAT = ITEMS.registerItem("iron_bat", properties -> new BatItem(properties.sword(ToolMaterial.IRON, 1.0f, -2.4f)));
    public static final DeferredItem<Item> DIAMOND_BAT = ITEMS.registerItem("diamond_bat", properties -> new BatItem(properties.sword(ToolMaterial.DIAMOND, 1.0f, -2.4f)));
    public static final DeferredItem<Item> NETHERITE_BAT = ITEMS.registerItem("netherite_bat", properties -> new BatItem(properties.sword(ToolMaterial.NETHERITE, 1.0f, -2.4f)));

    public static void register(IEventBus eventBus) {ITEMS.register(eventBus);}
}
