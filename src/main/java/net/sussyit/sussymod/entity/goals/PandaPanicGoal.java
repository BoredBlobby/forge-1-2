package net.sussyit.sussymod.entity.goals;

import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.sussyit.sussymod.entity.custom.RedPandaEntity;

public class PandaPanicGoal extends PanicGoal {
    private final RedPandaEntity panda;

    public PandaPanicGoal(RedPandaEntity panda, double speed) {
        super(panda, speed);
        this.panda = panda;
    }

    @Override
    public void start() {
        super.start();
        panda.setPanicking(true);
    }

    @Override
    public void stop() {
        super.stop();
        panda.setPanicking(false);
    }
}

