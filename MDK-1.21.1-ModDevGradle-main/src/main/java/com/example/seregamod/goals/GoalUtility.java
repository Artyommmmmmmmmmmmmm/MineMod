package com.example.seregamod.goals;

import com.example.seregamod.entity.custom.InterfaceEntity;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class GoalUtility {

    public static boolean isInRange(Monster mob, double distanceMin, double distanceMax) {
     return (mob.position().distanceTo(mob.getTarget().position()) < distanceMax && mob.position().distanceTo(mob.getTarget().position()) > distanceMin);
    }
    public static boolean isTargetInFront(Entity mob, Entity target,
                                   double range, double maxSideDistance) {
        // Горизонтальное направление взгляда
        if (mob.distanceTo(target) < maxSideDistance) return true;
        Vec3 look = mob.getLookAngle();
        Vec3 lookH = new Vec3(look.x, 0, look.z).normalize();

        // Вектор к цели (тоже горизонтальный)
        Vec3 toTarget = target.position().subtract(mob.position());
        Vec3 toTargetH = new Vec3(toTarget.x, 0, toTarget.z);

        // Расстояние вдоль взгляда
        double forward = toTargetH.dot(lookH);
        if (forward < 0 || forward > range) return false;

        // Перпендикулярное отклонение (расстояние до линии взгляда)
        Vec3 perpendicular = toTargetH.subtract(lookH.scale(forward));
        double sideDistance = perpendicular.length();

        return sideDistance <= maxSideDistance;
    }

    public static void meleeAttackExceptHive(InterfaceEntity mob, double distance, double maxSideDistance, double mobWidth, double damage) {
        AABB box = mob.getBoundingBox().inflate(mobWidth).expandTowards(mob.getLookAngle().scale(distance));
        spawnCornerParticles(mob.level(), box);
        for (Entity mobTarget : mob.level().getEntities(mob, box)) {
            if (mobTarget instanceof LivingEntity) {
                if (isTargetInFront(mob, mobTarget, distance, maxSideDistance)) {
                    if (!mobTarget.getTags().contains("hivemind")) {
                        mobTarget.hurt(mob.damageSources().mobAttack(mob), (float) damage);
                    }
                }
            }
        }
    }

    public static void animatedSummonAttackExceptHive(InterfaceEntity owner, Entity summon, double distance, double maxSideDistance, double mobWidth, double damage) {
        AABB box = summon.getBoundingBox().inflate(mobWidth+1).expandTowards(owner.getLookAngle().scale(distance));
        spawnCornerParticles(owner.level(), box);
        for (Entity mobTarget : owner.level().getEntities(owner, box)) {
            if (mobTarget instanceof LivingEntity) {
                if (isTargetInFront(summon, mobTarget, distance, maxSideDistance)) {
                    if (!mobTarget.getTags().contains("hivemind")) {
                        mobTarget.hurt(owner.damageSources().mobAttack(owner), (float) damage);
                    }
                }
            }
        }
    }

    public static void spawnCornerParticles(Level level, AABB box) {
        // 8 углов AABB: комбинации min/max по X, Y, Z
        double[] xs = { box.minX, box.maxX };
        double[] ys = { box.minY, box.maxY };
        double[] zs = { box.minZ, box.maxZ };

        for (double x : xs) {
            for (double y : ys) {
                for (double z : zs) {
                    if (level instanceof ServerLevel serverLevel) {
                        // На сервере — отправляем всем игрокам
                        serverLevel.sendParticles(
                                ParticleTypes.END_ROD,
                                x, y, z,
                                1,    // количество
                                0, 0, 0, // разброс
                                0     // скорость
                        );
                    } else {
                        // На клиенте — локально
                        level.addParticle(
                                ParticleTypes.END_ROD,
                                x, y, z,
                                0, 0, 0
                        );
                    }
                }
            }
        }
    }
//    if (mob.onGround() && mob instanceof Player) {
//        Vec3 velocity = mob.getDeltaMovement();
//        mob.setDeltaMovement(mob.getDeltaMovement().add(velocity.x*1.83, velocity.y*0.4, velocity.z*1.83));
//    }

}
