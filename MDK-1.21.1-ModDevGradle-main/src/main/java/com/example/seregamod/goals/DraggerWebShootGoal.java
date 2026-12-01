
package com.example.seregamod.goals;

import com.example.seregamod.entity.ModEntities;
import com.example.seregamod.entity.custom.DraggerEntity;
import com.example.seregamod.entity.custom.HydraliskEntity;
import com.example.seregamod.entity.custom.InterfaceEntity;
import com.example.seregamod.entity.projectiles.SpikeProjectile;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.Monster;

import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

public class DraggerWebShootGoal extends Goal {
    private int timer = 10;
    private int baseTimer = 15;
    private final double maxDistance;
    public DraggerEntity mob;


    public DraggerWebShootGoal(DraggerEntity mob, double maxDistance) {
        this.mob = mob;
        this.maxDistance = maxDistance;
        this.setFlags(EnumSet.of(Flag.JUMP));
    }

    public boolean canUse() {//таймер может сильно превышать 10
        if (this.mob.getTarget() != null & this.mob.getTargetUUID().isEmpty()) {
            double distance = this.mob.position().distanceTo(this.mob.getTarget().position());
            if (timer >= baseTimer && distance < this.maxDistance && this.mob.hasLineOfSight(this.mob.getTarget())) {
                timer = baseTimer;
                return true;
            } else {
                timer++;
            }
        }

        return false;
    }

    public boolean canContinueToUse() {
        if (this.mob.getTarget() != null) {
            double distance = this.mob.position().distanceTo(this.mob.getTarget().position());
            return timer <= baseTimer && this.mob.getTarget() != null && distance < this.maxDistance && this.mob.hasLineOfSight(this.mob.getTarget());
        }
        return false;
    }

    public void tick() {
        if (timer >= baseTimer) {
            this.mob.playAttackAnimation();

        } else if (timer == baseTimer-2) {
            if (this.mob.getTarget() != null) {
                Level level = this.mob.level();
                ArrayList<SpikeProjectile> spikes = new ArrayList<>();
                for (int i = 0; i < 1; i++) {
                    spikes.add(new SpikeProjectile(
                            ModEntities.SPIKE_PROJECTILE.get(),
                            level
                    ));
                }
                for (SpikeProjectile spike : spikes) {
                    LivingEntity target = this.mob.getTarget();
                    spike.setPos(new Vec3(this.mob.getX(), this.mob.getEyeY() + 3, this.mob.getZ()).add(this.mob.getLookAngle()));
                    spike.setOwner(this.mob);
                    // Вектор к цели
                    double dx = target.getX() - this.mob.getX();
                    double dy = target.getY(0.333) - spike.getY();
                    double dz = target.getZ() - this.mob.getZ();

                    // Горизонтальное расстояние
                    double horizontal = Math.sqrt(dx * dx + dz * dz);

                    // Баллистическая поправка
                    double verticalAdjustment = horizontal * 0.2;

                    // Запуск
                    spike.shoot(dx + (Math.random() - 0.5), dy + verticalAdjustment + (Math.random() - 1.5), dz + (Math.random() - 0.5), 1.6F, 1.0F);
                    level.addFreshEntity(spike);
                }
            }
        }
        timer--;
        if (timer <= 0) {
            timer = baseTimer;
        }
    }
}
