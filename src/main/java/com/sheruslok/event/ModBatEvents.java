package com.sheruslok.event;

import com.sheruslok.vanillaweaponsexpansion.VanillaWeaponsExpansion;
import com.sheruslok.vanillaweaponsexpansion.sound.ModSounds;
import com.sheruslok.vanillaweaponsexpansion.tags.ModTags;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.CriticalHitEvent;

@EventBusSubscriber(modid = VanillaWeaponsExpansion.MOD_ID)
public class ModBatEvents {
    @SubscribeEvent
    public static void onBatCriticalHit (CriticalHitEvent event) {
        if (!event.isCriticalHit()) return;
        if (!(event.getTarget() instanceof LivingEntity target)) return;
        Player player = event.getEntity();
        Level level = player.level();
        if (level.isClientSide()) return;
        ItemStack itemStack = player.getMainHandItem();
        if (!(itemStack.is(ModTags.Items.BAT))) return;

        double mobHeight = target.getBbHeight();
        spawnParticles(level, target.getX(), target.getY(), target.getZ(), mobHeight);
        level.playSound(target, target.getX(), target.getY(), target.getZ(), ModSounds.BAT_HIT.get(),
                SoundSource.PLAYERS, 1.5f, 1f + level.getRandom().nextFloat() * 0.4f);

        double xd = player.getX() - target.getX() + 1e-16;
        double zd = player.getZ() - target.getZ() + 1e-16;

        double knockbackPower;
        if (itemStack.is(ModTags.Items.LOW_TIER_WEAPON)) {
            knockbackPower = 2f;
        } else if (itemStack.is(ModTags.Items.MED_TIER_WEAPON)) {
            knockbackPower = 3f;
        } else if (itemStack.is(ModTags.Items.HIGH_TIER_WEAPON)) {
            knockbackPower = 4f;
        } else {
            knockbackPower = 0f;
        }
        target.knockback(knockbackPower, xd, zd);
    }

    private static void spawnParticles(Level level, double X, double Y, double Z, double mobHeight) {
        ServerLevel serverLevel = (ServerLevel) level;

        serverLevel.sendParticles(ParticleTypes.EXPLOSION, X, Y + (mobHeight/2), Z, 1,
                0, 0, 0, 0.1);
    }
}
