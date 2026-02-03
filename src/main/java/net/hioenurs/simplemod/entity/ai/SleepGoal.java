package net.hioenurs.simplemod.entity.ai;

import net.hioenurs.simplemod.entity.custom.BuilderEntity;
import net.minecraft.world.entity.ai.goal.Goal;

public class SleepGoal extends Goal {
    private final BuilderEntity builder;

    public SleepGoal(BuilderEntity builder) {
        this.builder = builder;
    }

    @Override
    public boolean canUse() {
        long time = builder.level().getDayTime() % 24000;
        if (time >= 13000 && !builder.isAsleep()) {
            builder.setAsleep(true);
            return true;
        }
        if (time < 12000 && builder.isAsleep()) {
            builder.setAsleep(false);
            return true;
        }
        return false;
    }
}
