package com.greatleonus.weaponsplus.item.custom;

import com.greatleonus.weaponsplus.tags.ModTags;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.function.Consumer;

public class DaggerItem extends Item {
    public DaggerItem(Properties properties) {
        super(properties);
    }

    int poisonAmp = 0;
    int duration;

    @Override
    public void hurtEnemy(ItemStack itemStack, LivingEntity mob, LivingEntity attacker) {
        if (itemStack.is(ModTags.Items.POISON_TIPPED)) {
            if (itemStack.is(ModTags.Items.LOW_TIER_WEAPON)) {
                duration = 50;
            } else if (itemStack.is(ModTags.Items.MED_TIER_WEAPON)) {
                duration = 100;
            } else if (itemStack.is(ModTags.Items.HIGH_TIER_WEAPON)) {
                duration = 200;
            }
            mob.addEffect(new MobEffectInstance(MobEffects.POISON, duration, poisonAmp));
        }
        super.hurtEnemy(itemStack, mob, attacker);
    }

    @Override
    public void onCraftedBy(ItemStack itemStack, Player player) {
        itemStack.getItemName();
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
        if (itemStack.is(ModTags.Items.POISON_TIPPED)) {
            if (itemStack.is(ModTags.Items.LOW_TIER_WEAPON)) {
                builder.accept(Component.translatable("tooltip.weaponsplus.low_tier_dagger"));
            } else if (itemStack.is(ModTags.Items.MED_TIER_WEAPON)) {
                builder.accept(Component.translatable("tooltip.weaponsplus.med_tier_dagger"));
            } else if (itemStack.is(ModTags.Items.HIGH_TIER_WEAPON)) {
                builder.accept(Component.translatable("tooltip.weaponsplus.high_tier_dagger"));
            }
        }
        super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
    }
}
