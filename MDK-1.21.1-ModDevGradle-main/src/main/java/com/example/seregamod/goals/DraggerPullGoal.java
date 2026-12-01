package com.example.seregamod.goals;

import com.example.seregamod.entity.custom.DraggerEntity;
import com.example.seregamod.util.TestRenders;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;
import java.util.UUID;

public class DraggerPullGoal extends Goal {

    protected final DraggerEntity mob;
    private final double baseCooldown = 10;
    private double cooldown = baseCooldown;
    private final double baseTimer = 20;
    private double range;
    private double timer = baseTimer;

    public DraggerPullGoal(DraggerEntity mob, double range) {
        this.mob = mob;
        this.range = range;
        this.setFlags(EnumSet.of(Goal.Flag.JUMP));
    }

    @Override
    public boolean canUse() {
        this.cooldown--;
        if (this.mob.getTarget() != null & this.cooldown <= 0) {
            if (this.mob.getTargetUUID().isPresent() && this.mob.getTarget() != null) {
                UUID saved = this.mob.getTargetUUID().get();
                UUID current = this.mob.getTarget().getUUID();
                if (saved.equals(current)) {
                    this.timer = this.baseTimer;
                    return this.mob.hasLineOfSight(this.mob.getTarget()) &&
                            !(this.mob.position().distanceTo(this.mob.getTarget().position()) < 1.5) &&
                            !(this.mob.position().distanceTo(this.mob.getTarget().position()) > range);

                }
            }

        }
        return false;
    }

    @Override
    public boolean canContinueToUse() {
        if (this.mob.getTargetUUID().isPresent() && this.mob.getTarget() != null) {
            UUID saved = this.mob.getTargetUUID().get();
            UUID current = this.mob.getTarget().getUUID();
            return this.cooldown <= 0 & saved.equals(current);
        }
        return false;
    }

    @Override
    public void tick() {
        if (this.mob.getTarget() != null && this.mob.level() instanceof ServerLevel  serverLevel) {
            Vec3 hookPos = this.mob.position().add(0, 4.5, 0);
            double distance = hookPos.distanceTo(this.mob.getTarget().position());
            double power = distance*distance/(20+distance*distance);
            if (this.timer >= baseTimer) {
                this.mob.playPullAnimation();
//            } else if (this.timer == 14) {
//                this.mob.getTarget().hurtMarked = true;
//                Vec3 targPos = this.mob.getTarget().position();
//                this.mob.getTarget().teleportTo(targPos.x(), targPos.y()+0.5, targPos.z());
            } else if (this.timer < 14 & this.timer > 9) {
                this.mob.getTarget().hurtMarked = true;
                Vec3 mobPos = hookPos;
                Vec3 targetPos = this.mob.getTarget().position().add(0, 1.1, 0);
//                TestRenders.drawParticleLine(serverLevel, mobPos, targetPos, ParticleTypes.END_ROD, 10);
                this.mob.getTarget().setDeltaMovement(this.mob.getTarget().getDeltaMovement()
                        .add(new Vec3(
                                        mobPos.x - targetPos.x,
                                        mobPos.y - targetPos.y,
                                        mobPos.z - targetPos.z
                                ).normalize().scale(power)
                        ).scale(power)

                );

            } else if (this.timer == 9) {
                this.mob.getTarget().setDeltaMovement(Vec3.ZERO);
                this.mob.getTarget().hurtMarked = false;
                this.mob.getTarget().hasImpulse = false;
            }

        }
        this.timer--;
        if (this.timer <= 0) {
            this.cooldown = this.baseCooldown;
        }
        super.tick();
    }
}
