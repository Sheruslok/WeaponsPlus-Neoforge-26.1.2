package com.sheruslok.crucibleforged.tags;

import com.sheruslok.crucibleforged.CrucibleForged;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {

        private static TagKey<Block> createTag(String name) {
            return BlockTags.create(Identifier.fromNamespaceAndPath(CrucibleForged.MOD_ID, name));
        }
    }

    public static class Items {
        public static final TagKey<Item> LOW_TIER_WEAPON = createTag("low_tier_dagger");
        public static final TagKey<Item> MED_TIER_WEAPON = createTag("med_tier_dagger");
        public static final TagKey<Item> HIGH_TIER_WEAPON = createTag("high_tier_dagger");

        public static final TagKey<Item> POISON_TIPPED = createTag("poison_tipped");

        public static final TagKey<Item> BAT = createTag("bat");

        private static TagKey<Item> createTag(String name) {
            return ItemTags.create(Identifier.fromNamespaceAndPath(CrucibleForged.MOD_ID, name));
        }
    }
}
