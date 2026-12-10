package com.sheruslok.vanillaweaponsexpansion.item.custom;

import com.sheruslok.vanillaweaponsexpansion.tags.ModTags;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;

import java.util.function.Consumer;

public class BatItem extends Item {
    public BatItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
        if (itemStack.is(ModTags.Items.LOW_TIER_WEAPON)) {
            builder.accept(Component.translatable("tooltip.vanillaweaponsexpansion.low_tier_bat"));
        } else if (itemStack.is(ModTags.Items.MED_TIER_WEAPON)) {
            builder.accept(Component.translatable("tooltip.vanillaweaponsexpansion.med_tier_bat"));
        } else if (itemStack.is(ModTags.Items.HIGH_TIER_WEAPON)) {
        builder.accept(Component.translatable("tooltip.vanillaweaponsexpansion.high_tier_bat"));
        }
        super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
    }

    private void spawnParticles(Level level, double X, double Y, double Z, double mobHeight) {
        ServerLevel serverLevel = (ServerLevel) level;

        serverLevel.sendParticles(ParticleTypes.EXPLOSION, X, Y + (mobHeight/2), Z, 1,
                0, 0, 0, 0.1);
    }
}
