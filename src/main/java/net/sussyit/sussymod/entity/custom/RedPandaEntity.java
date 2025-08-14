package net.sussyit.sussymod.entity.custom;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.sussyit.sussymod.entity.ModEntities;
import net.sussyit.sussymod.entity.goals.PandaPanicGoal;
import net.sussyit.sussymod.entity.goals.PandaTemptGoal;
import net.sussyit.sussymod.entity.goals.RedPandaLookAroundGoal;
import org.jetbrains.annotations.Nullable;

import java.util.Random;

public class RedPandaEntity extends Animal {
    public final AnimationState idleAnimationState1 = new AnimationState();
    public final AnimationState idleAnimationState2 = new AnimationState();
    public final AnimationState runningAnimationState = new AnimationState();
    public final AnimationState sleepingAnimationState = new AnimationState();
    public final AnimationState sleepingIdleAnimationState = new AnimationState();
    private int idleAnimationCooldown = 200+this.random.nextInt(300);
    private final Random random = new Random();
    private static final EntityDataAccessor<Boolean> PLAY_IDLE_ANIM =
            SynchedEntityData.defineId(RedPandaEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> PLAY_RUNNING_ANIM =
            SynchedEntityData.defineId(RedPandaEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> IS_SLEEPING =
            SynchedEntityData.defineId(RedPandaEntity.class, EntityDataSerializers.BOOLEAN);



    public RedPandaEntity(EntityType<? extends Animal> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));

        this.goalSelector.addGoal(1, new PandaPanicGoal(this, 1.5) {
            @Override
            public boolean canUse() {
            return !RedPandaEntity.this.isAsleep() && super.canUse();
            }
        });
        this.goalSelector.addGoal(2, new BreedGoal(this, 1.0));
        this.goalSelector.addGoal(3, new PandaTemptGoal(this, 1.5, Ingredient.of(Items.BAMBOO), false) {
            @Override
            public boolean canUse() {
                return !RedPandaEntity.this.isAsleep() && super.canUse();
            }
        });

        this.goalSelector.addGoal(4, new FollowParentGoal(this, 1.0));

        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0) {
            @Override
            public boolean canUse() {
                return !RedPandaEntity.this.isAsleep() && super.canUse();
            }
        });


        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F) {
            @Override
            public boolean canUse() {
                return !RedPandaEntity.this.isAsleep() && super.canUse();
            }
        });
        this.goalSelector.addGoal(7, new RedPandaLookAroundGoal(this) {
            @Override
            public boolean canUse() {
                return !RedPandaEntity.this.isAsleep() && super.canUse();
            }
        });

    }

    public static AttributeSupplier.Builder createAttributes() {
        return Animal.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 30D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.FOLLOW_RANGE, 24D);

    }

    @Override
    public boolean isFood(ItemStack pStack) {
        return pStack.is(Items.BAMBOO);
    }

    @Nullable
    @Override
    public AgeableMob getBreedOffspring(ServerLevel pLevel, AgeableMob pOtherParent) {
        return ModEntities.RED_PANDA.get().create(pLevel);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(PLAY_IDLE_ANIM, false);
        builder.define(PLAY_RUNNING_ANIM, false);
        builder.define(IS_SLEEPING, false);
    }

    public void setShouldPlayIdle(boolean value) {
        this.entityData.set(PLAY_IDLE_ANIM, value);
    }

    public boolean getShouldPlayIdle() {
        return this.entityData.get(PLAY_IDLE_ANIM);
    }

    public boolean isAsleep() {
        return this.entityData.get(IS_SLEEPING);
    }

    public void setAsleep(boolean asleep) {
        this.entityData.set(IS_SLEEPING, asleep);
    }




    private boolean isPanicking = false;
    private boolean isTempted = false;

    public void setPanicking(boolean value) {
        this.isPanicking = value;
    }

    public void setTempted(boolean value) {
        this.isTempted = value;
    }

    public boolean isPanicking() {
        return this.isPanicking;
    }

    public boolean isTempted() {
        return this.isTempted;
    }

    private int sleepCooldown = 50 + this.random.nextInt(400);
    private int sleepTicks = 0;
    private int sleepTicksMax = 0;
    private int sleepStartTick = -1;

    @Override
    public void tick() {
        super.tick();

        if (this.level().isClientSide()) {
            this.setupAnimationStates();
        }

        if (!this.level().isClientSide()) {
            this.checkIdleAnimationTrigger();

            // running logic
            boolean shouldRun = this.isPanicking() || (this.isTempted() && this.getDeltaMovement().horizontalDistanceSqr() > 0.0005);
            this.entityData.set(PLAY_RUNNING_ANIM, shouldRun);

            // sleeping logic
            if (!this.isAsleep() && this.getTarget() == null && this.getNavigation().isDone()) {
                if (sleepCooldown <= 0 && this.random.nextInt(20) == 0) {
                    System.out.println("Going to sleep now!");
                    this.entityData.set(IS_SLEEPING, true);
                    sleepTicks = 2000 + this.random.nextInt(1000);
                    sleepTicksMax = sleepTicks;
                    sleepStartTick = this.tickCount;
                    this.getNavigation().stop();
                    this.setDeltaMovement(Vec3.ZERO);
                }
            }

            if (this.entityData.get(IS_SLEEPING)) {
                System.out.println("asleep=" + this.isAsleep() + " sleepingTicks=" + sleepTicks);
                sleepTicks--;
                if (sleepTicks <= 0) {
                    this.entityData.set(IS_SLEEPING, false);
                    sleepCooldown = 5000 + this.random.nextInt(4000);
                    this.getNavigation().recomputePath();
                }
            } else {
                sleepCooldown--;
            }
        }
    }


    private int justSetIdleAnim = 0;

    private void checkIdleAnimationTrigger() {
        boolean isIdle = this.getDeltaMovement().horizontalDistanceSqr() < 0.0005;

        //System.out.println("idle:" + isIdle);
        //System.out.println("idleAnimationCooldown:" + idleAnimationCooldown);
        //System.out.println("playing idle(server): " + this.entityData.get(PLAY_IDLE_ANIM));
        if(!this.isAsleep()) {
            if (this.idleAnimationCooldown <= 0 && isIdle) {
                idleAnimationCooldown = 200 + this.random.nextInt(600);

                if (!this.entityData.get(PLAY_IDLE_ANIM)) {
                    //System.out.println("SERVER: Triggering idle animation");
                    this.entityData.set(PLAY_IDLE_ANIM, true);
                    justSetIdleAnim = 2; // wait 2 ticks before resetting
                }

                this.setDeltaMovement(Vec3.ZERO);
            } else {
                idleAnimationCooldown--;
            }
        }

        if (justSetIdleAnim > 0) {
            justSetIdleAnim--;
            if (justSetIdleAnim == 0) {
                this.entityData.set(PLAY_IDLE_ANIM, false); // allow re-trigger
            }
        }
    }


    private boolean hasInitializedIdleAnimation = false;
    private int clientSleepStartTick = -1;

    private void setupAnimationStates() {

        //System.out.println("playing idle(server): " + this.entityData.get(PLAY_IDLE_ANIM));
        //System.out.println("_________________________________________");

        if (!hasInitializedIdleAnimation) {
            this.entityData.set(PLAY_IDLE_ANIM, false);
            hasInitializedIdleAnimation = true;
            return;
        }

        if (this.entityData.get(PLAY_IDLE_ANIM)) {
            this.entityData.set(PLAY_IDLE_ANIM, false);

            int choice = random.nextInt(2);
            if (choice == 0) {
                idleAnimationState1.start(this.tickCount);
            } else {
                idleAnimationState2.start(this.tickCount);
            }

        }

        if (this.entityData.get(PLAY_RUNNING_ANIM)) {
            if (!runningAnimationState.isStarted()) {
                runningAnimationState.start(this.tickCount);
            }
        } else {
            if (runningAnimationState.isStarted()) {
                runningAnimationState.stop(); // stop when not running
            }
        }


        if (this.entityData.get(IS_SLEEPING)) {
            if (clientSleepStartTick == -1) {
                clientSleepStartTick = this.tickCount; // client records sleep start tick once
            }
            int sleepElapsed = this.tickCount - clientSleepStartTick;
            //System.out.println("Client tick count" + clientSleepStartTick);

            if (sleepElapsed < 100) {
                if (!sleepingAnimationState.isStarted()) {
                    sleepingAnimationState.start(this.tickCount);
                }
            } else {
                if (!sleepingIdleAnimationState.isStarted()) {
                    sleepingIdleAnimationState.start(this.tickCount);
                }
            }
        } else {
            if (sleepingAnimationState.isStarted()) sleepingAnimationState.stop();
            if (sleepingIdleAnimationState.isStarted()) sleepingIdleAnimationState.stop();
            clientSleepStartTick = -1;
        }
    }
}
