package com.greatleonus.datagen;

import com.greatleonus.weaponsplus.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.crafting.BlockTagIngredient;
import net.neoforged.neoforge.common.crafting.CompoundIngredient;
import net.neoforged.neoforge.common.crafting.DataComponentIngredient;

import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    public static class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> registries) {
            super(packOutput, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
            return new ModRecipeProvider(registries, output);
        }

        @Override
        public String getName() {
            return "TutorilMod Recipes";
        }
    }

    @Override
    protected void buildRecipes() {
        // Normal Daggers
        buildDaggerItem(ModItems.COPPER_DAGGER.get(), Items.COPPER_INGOT);
        buildDaggerItem(ModItems.GOLDEN_DAGGER.get(), Items.GOLD_INGOT);
        buildDaggerItem(ModItems.IRON_DAGGER.get(), Items.IRON_INGOT);
        buildDaggerItem(ModItems.DIAMOND_DAGGER.get(), Items.DIAMOND);

        shaped(RecipeCategory.COMBAT, ModItems.WOODEN_DAGGER.get())
                .pattern("#")
                .pattern("S")
                .define('#', ItemTags.PLANKS)
                .define('S', Items.STICK)
                .unlockedBy("has_planks", has(ItemTags.PLANKS))
                .group("daggers")
                .save(output, "weaponsplus:" + getItemName(ModItems.WOODEN_DAGGER.get()) + "_from_materials");

        shaped(RecipeCategory.COMBAT, ModItems.STONE_DAGGER.get())
                .pattern("#")
                .pattern("S")
                .define('#', ItemTags.STONE_TOOL_MATERIALS)
                .define('S', Items.STICK)
                .unlockedBy("has_cobblestone", has(ItemTags.STONE_TOOL_MATERIALS))
                .group("daggers")
                .save(output, "weaponsplus:" + getItemName(ModItems.STONE_DAGGER.get()) + "_from_materials");

        SmithingTransformRecipeBuilder.smithing(Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE), Ingredient.of(ModItems.DIAMOND_DAGGER.get()), this.tag(ItemTags.NETHERITE_TOOL_MATERIALS), RecipeCategory.COMBAT, ModItems.NETHERITE_DAGGER.get())
                .unlocks("has_netherite_ingot", has(Items.NETHERITE_INGOT))
                .save(output, "weaponsplus:" + getItemName(ModItems.NETHERITE_DAGGER.get()) + "_from_materials");

        // Poisoned Daggers, application and removal
        buildPoisonedDagger(ModItems.POISON_TIPPED_WOODEN_DAGGER.get(), ModItems.WOODEN_DAGGER.get());
        buildPoisonedDagger(ModItems.POISON_TIPPED_STONE_DAGGER.get(), ModItems.STONE_DAGGER.get());
        buildPoisonedDagger(ModItems.POISON_TIPPED_COPPER_DAGGER.get(), ModItems.COPPER_DAGGER.get());
        buildPoisonedDagger(ModItems.POISON_TIPPED_GOLDEN_DAGGER.get(), ModItems.GOLDEN_DAGGER.get());
        buildPoisonedDagger(ModItems.POISON_TIPPED_IRON_DAGGER.get(), ModItems.IRON_DAGGER.get());
        buildPoisonedDagger(ModItems.POISON_TIPPED_DIAMOND_DAGGER.get(), ModItems.DIAMOND_DAGGER.get());
        buildPoisonedDagger(ModItems.POISON_TIPPED_NETHERITE_DAGGER.get(), ModItems.NETHERITE_DAGGER.get());

        // Bats
        buildBat(ModItems.COPPER_BAT.get(), Items.COPPER_INGOT);
        buildBat(ModItems.GOLDEN_BAT.get(), Items.GOLD_INGOT);
        buildBat(ModItems.IRON_BAT.get(), Items.IRON_INGOT);
        buildBat(ModItems.DIAMOND_BAT.get(), Items.DIAMOND);

        shaped(RecipeCategory.COMBAT, ModItems.WOODEN_BAT.get())
                .pattern("#")
                .pattern("#")
                .pattern("L")
                .define('#', ItemTags.PLANKS)
                .define('L', Items.LEATHER)
                .unlockedBy("has_planks", has(ItemTags.PLANKS))
                .group("bats")
                .save(output, "weaponsplus:" + getItemName(ModItems.WOODEN_BAT.get()) + "_from_materials");

        shaped(RecipeCategory.COMBAT, ModItems.STONE_BAT.get())
                .pattern("#")
                .pattern("#")
                .pattern("L")
                .define('#', ItemTags.STONE_TOOL_MATERIALS)
                .define('L', Items.LEATHER)
                .unlockedBy("has_cobblestone", has(ItemTags.STONE_TOOL_MATERIALS))
                .group("bats")
                .save(output, "weaponsplus:" + getItemName(ModItems.STONE_BAT.get()) + "_from_materials");

        SmithingTransformRecipeBuilder.smithing(Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE), Ingredient.of(ModItems.DIAMOND_BAT.get()), this.tag(ItemTags.NETHERITE_TOOL_MATERIALS), RecipeCategory.COMBAT, ModItems.NETHERITE_BAT.get())
                .unlocks("has_netherite_ingot", has(Items.NETHERITE_INGOT))
                .save(output, "weaponsplus:" + getItemName(ModItems.NETHERITE_BAT.get()) + "_from_materials");
    }

    private void buildBat(Item bat, Item batMaterial) {
        shaped(RecipeCategory.COMBAT, bat)
                .pattern("#")
                .pattern("#")
                .pattern("L")
                .define('#', batMaterial)
                .define('L', Items.LEATHER)
                .unlockedBy(getHasName(batMaterial), has(batMaterial))
                .group("bats")
                .save(output, "weaponsplus:" + getItemName(bat) + "_from_materials");
    }

    private void buildPoisonedDagger(Item poisonedDagger, Item baseDagger) {
        // Poisoning dagger
        shapeless(RecipeCategory.COMBAT, poisonedDagger)
                .requires(DataComponentIngredient.of(false, DataComponents.DAMAGE, 0, baseDagger))
                .requires(Items.SPIDER_EYE)
                .requires(Items.POISONOUS_POTATO)
                .unlockedBy(getHasName(baseDagger), has(baseDagger))
                .group("daggers")
                .save(output, "weaponsplus:" + getItemName(poisonedDagger) + "_from_infusion");

        // Cleaning Dagger
        shapeless(RecipeCategory.COMBAT, baseDagger)
                .requires(DataComponentIngredient.of(false, DataComponents.DAMAGE, 0, poisonedDagger))
                .requires(Items.PAPER)
                .unlockedBy(getHasName(poisonedDagger), has(poisonedDagger))
                .group("daggers")
                .save(output, "weaponsplus:" + getItemName(baseDagger) + "_from_cleaning");
    }

    private void buildDaggerItem(Item modItem, Item materialItem) {
        shaped(RecipeCategory.COMBAT, modItem)
                .pattern("#")
                .pattern("S")
                .define('#', materialItem)
                .define('S', Items.STICK)
                .unlockedBy(getHasName(materialItem), has(materialItem))
                .group("daggers")
                .save(output, "weaponsplus:" + getItemName(modItem) + "_from_materials");
    }
}
