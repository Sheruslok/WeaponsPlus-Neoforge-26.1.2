package com.greatleonus.weaponsplus.item.custom;

import com.greatleonus.weaponsplus.sound.ModSounds;
import com.greatleonus.weaponsplus.tags.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.CriticalHitEvent;

import java.util.function.Consumer;

public class BatItem extends Item {
    public BatItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
        if (itemStack.is(ModTags.Items.LOW_TIER_WEAPON)) {
            builder.accept(Component.translatable("tooltip.weaponsplus.low_tier_bat"));
        } else if (itemStack.is(ModTags.Items.MED_TIER_WEAPON)) {
            builder.accept(Component.translatable("tooltip.weaponsplus.med_tier_bat"));
        } else if (itemStack.is(ModTags.Items.HIGH_TIER_WEAPON)) {
        builder.accept(Component.translatable("tooltip.weaponsplus.high_tier_bat"));
        }
        super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
    }

    private void spawnParticles(Level level, double X, double Y, double Z, double mobHeight) {
        ServerLevel serverLevel = (ServerLevel) level;

        serverLevel.sendParticles(ParticleTypes.EXPLOSION, X, Y + (mobHeight/2), Z, 1,
                0, 0, 0, 0.1);
    }
}
