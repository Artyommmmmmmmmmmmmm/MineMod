package com.example.seregamod.goals;

import com.example.seregamod.entity.ModEntities;
import com.example.seregamod.entity.attackAnimEntities.EarthSpike;
import com.example.seregamod.entity.custom.InterfaceEntity;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class EarthSpikeAttack extends Goal {

    protected final InterfaceEntity mob;
    protected int cooldown = 40;

    public EarthSpikeAttack(InterfaceEntity mob) {
        this.mob = mob;
    }

    @Override
    public boolean canUse() {
        if (this.cooldown != 0) {
            this.cooldown--;
            return false;
        }

        return this.mob.getTarget() != null;
    }

    @Override
    public boolean canContinueToUse() {
        return cooldown == 0;
    }

    @Override
    public void tick() {
        if (this.mob.getTarget() != null) {
            EarthSpike spike = new EarthSpike(ModEntities.EARTH_SPIKE.get(), this.mob.level());
            spike.setOwner(this.mob);
            Vec3 target = this.mob.getTarget().position();
            Vec3 mob = this.mob.position();
            Vec3 dir = mob.subtract(target);
            Vec3 toTarget = target.subtract(mob);
            spike.setPos(this.mob.getTarget().position().add(new Vec3(dir.x(), 0, dir.z()).normalize()));
            float yaw = (float)(Math.atan2(toTarget.z, toTarget.x) * 180.0 / Math.PI) - 90.0F;
            spike.setYRot(yaw);
            this.mob.level().addFreshEntity(spike);
            spike.playAttackAnimation();
        }



        this.cooldown = 40;
        super.tick();
    }
}