package com.example.seregamod.goals;

import com.example.seregamod.entity.custom.InterfaceEntity;
import net.minecraft.world.entity.ai.goal.Goal;

import java.util.EnumSet;

import static com.example.seregamod.goals.GoalUtility.meleeAttackExceptHive;

public class MeleeAttackGoal extends Goal {
    private final InterfaceEntity mob;
    private double cooldown;
    private final double baseCooldown;
    private final double distance;
    private final double damage;
    private final double animationDuration;
    private final double ticksBeforeAttack;
    private double timer;
    public MeleeAttackGoal(InterfaceEntity mob, double animationDuration, double ticksBeforeAttack, double distance, double cooldown, double damage) {
        this. mob = mob;
        this.animationDuration = animationDuration;
        this.ticksBeforeAttack = ticksBeforeAttack;
        this.distance = distance;
        this.timer = animationDuration;
        this.cooldown = cooldown;
        this.baseCooldown = cooldown;
        this.damage = damage;
        this.setFlags(EnumSet.of(Flag.JUMP));
    }

    @Override
    public boolean canUse() {
        if (this.mob.getTarget() != null ) {
        if (this.cooldown != 0) {
            this.cooldown--;
        }
        if(!this.mob.hasLineOfSight(this.mob.getTarget())) {
            return false;
        }
        if (GoalUtility.isInRange(this.mob, 0, distance) && cooldown == 0) {
            this.timer = animationDuration;
            return true;
        }
        }
        return false;
    }

    @Override
    public boolean canContinueToUse() {
        return this.cooldown == 0;
    }

    @Override
    public void tick() {
        if (this.mob.getTarget() != null) {
            if (this.timer == this.animationDuration) {
                this.mob.playMeleeAttackAnimation();
            }
            if (this.timer == this.animationDuration - this.ticksBeforeAttack){
                meleeAttackExceptHive(this.mob, this.distance, 1, 2, this.damage);
            }
            this.timer--;
        }
        if (this.timer == 0) {
            this.cooldown = this.baseCooldown;
        }
        super.tick();
    }

}