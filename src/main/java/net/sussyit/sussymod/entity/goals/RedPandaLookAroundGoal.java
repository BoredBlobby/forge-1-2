package net.sussyit.sussymod.entity.goals;

import net.minecraft.world.entity.ai.goal.Goal;
import net.sussyit.sussymod.entity.custom.RedPandaEntity;

import java.util.EnumSet;

public class RedPandaLookAroundGoal extends Goal {
    private final RedPandaEntity panda;

    public RedPandaLookAroundGoal(RedPandaEntity panda) {
        this.panda = panda;
        this.setFlags(EnumSet.of(Goal.Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        return !panda.isAsleep(); // check your custom sleeping flag
    }

    @Override
    public void tick() {
        // mimic RandomLookAroundGoal:
        if (panda.getRandom().nextFloat() < 0.02F) {
            panda.yHeadRot += (panda.getRandom().nextFloat() - 0.5F) * 20.0F;
        }
        super.tick();
    }
}

