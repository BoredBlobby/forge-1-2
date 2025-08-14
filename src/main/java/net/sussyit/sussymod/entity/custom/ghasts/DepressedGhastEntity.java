package net.sussyit.sussymod.entity.custom.ghasts;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class DepressedGhastEntity extends Ghast {

    public DepressedGhastEntity(EntityType<? extends Ghast> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 10.0)
                .add(Attributes.FOLLOW_RANGE, 100.0);
    }

    @Override
    public void aiStep() {
        super.aiStep();

        // Check every tick if near a player
        Player nearestPlayer = this.level().getNearestPlayer(this, 5.0);
        if (nearestPlayer != null) {
            Vec3 lookVec = this.getLookAngle().normalize();
            Vec3 toPlayerVec = nearestPlayer.position().subtract(this.position()).normalize();

            // Check if the ghast is looking at the player (dot product close to 1.0 means "facing toward")
            if (lookVec.dot(toPlayerVec) > 0.9) {
                if (!this.hasEffect(MobEffects.INVISIBILITY)) {
                    this.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 20 * 10, 0)); // 10 seconds
                }
            }
        }
    }


}
