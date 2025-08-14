package net.sussyit.sussymod.entity.custom;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.sussyit.sussymod.entity.ModEntities;
import net.sussyit.sussymod.item.ModItems;
import net.sussyit.sussymod.sound.ModSounds;
import org.jetbrains.annotations.Nullable;


public class TralaleroTralalaEntity extends Animal {
    public final AnimationState idleAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;



    public TralaleroTralalaEntity(EntityType<? extends Animal> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));

        this.goalSelector.addGoal(1, new PanicGoal(this, 0.5));
        this.goalSelector.addGoal(2, new BreedGoal(this, 1.0));
        this.goalSelector.addGoal(3, new TemptGoal(this, 0.5, stack -> stack.is(ModItems.AMOGUS.get()), false));

        this.goalSelector.addGoal(4, new FollowParentGoal(this, 1.0));

        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Animal.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 30D)
                .add(Attributes.MOVEMENT_SPEED, 1.0D)
                .add(Attributes.FOLLOW_RANGE, 24D);

    }

    @Override
    public boolean isFood(ItemStack pStack) {
        return pStack.is(ModItems.AMOGUS.get());
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel pLevel, AgeableMob pOtherParent) {
        return ModEntities.TRALALERO_TRALALA.get().create(pLevel);
    }

    private void setupAnimationStates() {
        if (this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = 40;
            this.idleAnimationState.start(this.tickCount);
        } else {
            --this.idleAnimationTimeout;
        }
    }

    @Override
    public void tick() {
        super.tick();

        if(this.level().isClientSide()) {
            this.setupAnimationStates();
        }
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
         return ModSounds.TRALALERO_TRALALA_SOUND.get();
    }

    @Override
    public void die(DamageSource cause) {
        this.playSound(ModSounds.TRALALERO_TRALALA_DEATH.get(), 1.0f, 1.0f);
        super.die(cause);

        // Check if killed by a player
        if (cause.getEntity() instanceof Player player) {

            // Get the direction the player is facing (unit vector)
            Vec3 look = player.getLookAngle();

            // Get player position
            Vec3 playerPos = player.position();

            // Calculate a position behind the player
            double spawnDistance = 2; // Distance behind
            Vec3 behind = playerPos.subtract(look.scale(spawnDistance));

            // Spawn 3 new mobs behind the player in a slight arc
            for (int i = 0; i < 30; i++) {
                double angleOffset = (i - 1) * 0.4; // -0.4, 0, +0.4 radians
                double xOffset = -look.z * Math.sin(angleOffset);
                double zOffset =  look.x * Math.sin(angleOffset);
                Vec3 spawnPos = behind.add(xOffset, 0, zOffset);

                // Create and position the new mob
                TralaleroTralalaEntity newMob = new TralaleroTralalaEntity(ModEntities.TRALALERO_TRALALA.get(), this.level());
                newMob.moveTo(spawnPos.x, spawnPos.y, spawnPos.z, player.getYRot(), 0.0F);

                // Spawn the entity
                this.level().addFreshEntity(newMob);
            }
        }
    }


}
