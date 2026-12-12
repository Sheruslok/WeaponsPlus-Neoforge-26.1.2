package com.sheruslok.datagen;

import com.sheruslok.crucibleforged.CrucibleForged;
import com.sheruslok.crucibleforged.item.ModItems;
import com.sheruslok.crucibleforged.tags.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {

    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, CrucibleForged.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ModTags.Items.LOW_TIER_WEAPON)
                .add(ModItems.POISON_TIPPED_WOODEN_DAGGER.get())
                .add(ModItems.POISON_TIPPED_STONE_DAGGER.get())
                .add(ModItems.WOODEN_BAT.get())
                .add(ModItems.STONE_BAT.get());

        tag(ModTags.Items.MED_TIER_WEAPON)
                .add(ModItems.POISON_TIPPED_COPPER_DAGGER.get())
                .add(ModItems.POISON_TIPPED_GOLDEN_DAGGER.get())
                .add(ModItems.POISON_TIPPED_IRON_DAGGER.get())
                .add(ModItems.COPPER_BAT.get())
                .add(ModItems.GOLDEN_BAT.get())
                .add(ModItems.IRON_BAT.get());

        tag(ModTags.Items.HIGH_TIER_WEAPON)
                .add(ModItems.POISON_TIPPED_DIAMOND_DAGGER.get())
                .add(ModItems.POISON_TIPPED_NETHERITE_DAGGER.get())
                .add(ModItems.DIAMOND_BAT.get())
                .add(ModItems.NETHERITE_BAT.get());

        tag(ModTags.Items.POISON_TIPPED)
                .add(ModItems.POISON_TIPPED_WOODEN_DAGGER.get())
                .add(ModItems.POISON_TIPPED_STONE_DAGGER.get())
                .add(ModItems.POISON_TIPPED_COPPER_DAGGER.get())
                .add(ModItems.POISON_TIPPED_GOLDEN_DAGGER.get())
                .add(ModItems.POISON_TIPPED_IRON_DAGGER.get())
                .add(ModItems.POISON_TIPPED_DIAMOND_DAGGER.get())
                .add(ModItems.POISON_TIPPED_NETHERITE_DAGGER.get());

        tag(ModTags.Items.BAT)
                .add(ModItems.WOODEN_BAT.get())
                .add(ModItems.STONE_BAT.get())
                .add(ModItems.COPPER_BAT.get())
                .add(ModItems.GOLDEN_BAT.get())
                .add(ModItems.IRON_BAT.get())
                .add(ModItems.DIAMOND_BAT.get())
                .add(ModItems.NETHERITE_BAT.get());

        tag(ItemTags.SWORDS)
                .add(ModItems.WOODEN_DAGGER.get())
                .add(ModItems.STONE_DAGGER.get())
                .add(ModItems.COPPER_DAGGER.get())
                .add(ModItems.GOLDEN_DAGGER.get())
                .add(ModItems.IRON_DAGGER.get())
                .add(ModItems.DIAMOND_DAGGER.get())
                .add(ModItems.NETHERITE_DAGGER.get())
                .add(ModItems.POISON_TIPPED_WOODEN_DAGGER.get())
                .add(ModItems.POISON_TIPPED_STONE_DAGGER.get())
                .add(ModItems.POISON_TIPPED_COPPER_DAGGER.get())
                .add(ModItems.POISON_TIPPED_GOLDEN_DAGGER.get())
                .add(ModItems.POISON_TIPPED_IRON_DAGGER.get())
                .add(ModItems.POISON_TIPPED_DIAMOND_DAGGER.get())
                .add(ModItems.POISON_TIPPED_NETHERITE_DAGGER.get())
                .add(ModItems.WOODEN_BAT.get())
                .add(ModItems.STONE_BAT.get())
                .add(ModItems.COPPER_BAT.get())
                .add(ModItems.GOLDEN_BAT.get())
                .add(ModItems.IRON_BAT.get())
                .add(ModItems.DIAMOND_BAT.get())
                .add(ModItems.NETHERITE_BAT.get());
    }
}
