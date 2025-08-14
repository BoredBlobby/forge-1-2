package net.sussyit.sussymod.entity.goals;

import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.item.crafting.Ingredient;
import net.sussyit.sussymod.entity.custom.RedPandaEntity;

public class PandaTemptGoal extends TemptGoal {
    private final RedPandaEntity panda;

    public PandaTemptGoal(RedPandaEntity panda, double speed, Ingredient items, boolean canScare) {
        super(panda, speed, items, canScare);
        this.panda = panda;
    }

    @Override
    public void start() {
        super.start();
        panda.setTempted(true);
    }

    @Override
    public void stop() {
        super.stop();
        panda.setTempted(false);
    }
}

