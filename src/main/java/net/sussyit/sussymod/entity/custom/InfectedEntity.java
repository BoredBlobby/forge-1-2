package net.sussyit.sussymod.entity.custom;

import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.Level;
import net.sussyit.sussymod.entity.client.InfectedAnimations;

public class InfectedEntity extends Zombie {

    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState hurtAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;

    public InfectedEntity(EntityType<? extends Zombie> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.FOLLOW_RANGE, 35.0)
                .add(Attributes.MOVEMENT_SPEED, 0.23F)
                .add(Attributes.ATTACK_DAMAGE, 3.0)
                .add(Attributes.ARMOR, 2.0)
                .add(Attributes.SPAWN_REINFORCEMENTS_CHANCE);
    }


    private void setupAnimationStates() {
        if (this.hurtAnimationState.isStarted()) {
            System.out.println("hurt animation is STILL playing");
            return;
        }
        if (this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = 80;
            this.idleAnimationState.start(this.tickCount);
        } else {
            --this.idleAnimationTimeout;
        }

    }

    @Override
    public boolean hurt(DamageSource pSource, float pAmount) {
        if (super.hurt(pSource, pAmount) && this.getLastHurtByMob() != null) {
            if (!this.level().isClientSide) {
                this.hurtAnimationState.start(this.tickCount);
                if (hurtAnimationState.isStarted()) {
                    System.out.println("hurt animation beginning at" + this.tickCount);
                }
            }

            return true;
        } else {
            return false;
        }
    }

    @Override
    public void tick() {
        super.tick();

        if (this.level().isClientSide()) {
            this.setupAnimationStates();
            System.out.println("Hurt Animation State: " + this.hurtAnimationState.isStarted() + " at tick " + this.tickCount);


            if(this.hurtAnimationState.isStarted()) {
                System.out.println("Hurt animation is still playing at tick" + this.tickCount);
            }


            // Stop the hurt animation if it has been running for more than 40 ticks
            if (this.hurtAnimationState.isStarted() && this.hurtAnimationState.getAccumulatedTime() > 40) {
                System.out.println("🛑 Stopping hurt animation at Tick: " + this.tickCount);
                this.hurtAnimationState.stop();
            }
        }
    }
}
