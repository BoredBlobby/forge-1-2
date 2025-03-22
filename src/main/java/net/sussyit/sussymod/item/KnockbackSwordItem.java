package net.sussyit.sussymod.item;

import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class KnockbackSwordItem extends SwordItem {
    public KnockbackSwordItem(Tier tier, Properties properties) {
        super(tier, properties);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (attacker instanceof ServerPlayer serverplayer) {
            // Apply extra knockback to the target
            target.knockback(1.5, target.getX() - serverplayer.getX(), target.getZ() - serverplayer.getZ());

            target.setDeltaMovement(target.getDeltaMovement().x, 1.5, target.getDeltaMovement().z);

            if (serverplayer.fallDistance > 0.0F && !serverplayer.onGround() && !serverplayer.isInWater()) {
                float critMultiplier = 100.0f; // Double damage on crit
                target.hurt(serverplayer.damageSources().playerAttack(serverplayer), (float) (ModToolTiers.STARDROP.getAttackDamageBonus() * critMultiplier));

                ServerLevel serverlevel = (ServerLevel)attacker.level();

                if (target.onGround()) {
                    serverplayer.setSpawnExtraParticlesOnFall(true);
                }
                SoundEvent soundevent = serverplayer.fallDistance > 1.0F ? SoundEvents.MACE_SMASH_GROUND_HEAVY : SoundEvents.MACE_SMASH_GROUND;
                serverlevel.playSound(
                        null, serverplayer.getX(), serverplayer.getY(), serverplayer.getZ(), soundevent, serverplayer.getSoundSource(), 1.0F, 1.0F);

                double knockbackPower = 1.1; // Adjust the force of knockback
                double upwardBoost = 1.4; // Adjust vertical boost

                // Calculate knockback direction
                Vec3 direction = serverplayer.getLookAngle().normalize().scale(-knockbackPower); // Reversed direction
                Vec3 knockbackVec = new Vec3(direction.x, upwardBoost, direction.z);

                serverplayer.setDeltaMovement(attacker.getDeltaMovement().add(knockbackVec));
                serverplayer.connection.send(new ClientboundSetEntityMotionPacket(serverplayer));
            }
        }
        return super.hurtEnemy(stack, target, attacker);
    }


}

