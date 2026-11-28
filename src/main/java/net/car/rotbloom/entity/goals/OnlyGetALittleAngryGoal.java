package net.car.rotbloom.entity.goals;

import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.entity.ai.goal.RevengeGoal;
import net.minecraft.entity.mob.PathAwareEntity;

public class OnlyGetALittleAngryGoal extends MeleeAttackGoal {
    public OnlyGetALittleAngryGoal(PathAwareEntity mob, double speed, boolean pauseWhenMobIdle) {
        super(mob, speed, pauseWhenMobIdle);
    }

    @Override
    public void tick() {
        if (mob.getLastAttackedTime() > 60){
            mob.setTarget(null);
            mob.setAttacking(false);
            mob.getNavigation().stop();
        }
        super.tick();
    }
}
