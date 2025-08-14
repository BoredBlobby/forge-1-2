package net.sussyit.sussymod.entity.goals;

import net.minecraft.world.entity.ai.goal.Goal;
import net.sussyit.sussymod.entity.custom.RedPandaEntity;

import java.util.EnumSet;

public class SleepGoal extends Goal {
    private final RedPandaEntity panda;

    public SleepGoal(RedPandaEntity panda) {
        this.panda = panda;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        return panda.getRandom().nextInt(200) == 0 && !panda.isSleeping() && !panda.isInWater() && panda.onGround() && panda.getTarget() == null;
    }

    @Override
    public void start() {
        panda.getNavigation().stop();
        panda.startSleeping(panda.blockPosition());
    }

    @Override
    public boolean canContinueToUse() {
        return panda.isSleeping();
    }

    @Override
    public void stop() {
        panda.stopSleeping();
    }

    @Override
    public void tick() {
        // Optional: stay still, animate, etc.
    }
}

