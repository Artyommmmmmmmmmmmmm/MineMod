package com.example.seregamod.goals;

import com.example.seregamod.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.Monster;

import java.util.EnumSet;
import net.minecraft.world.level.Level;

public class LayTumorGoal extends Goal {
    private int cooldown = 20;
    public Monster mob;

    public LayTumorGoal(Monster mob) {
        this.mob = mob;
    }

    public boolean canUse() {
        if (cooldown <= 0) {
            return true;
        } else {
            cooldown--;
        }
        return false;
    }

    public boolean canContinueToUse() {
        return cooldown <= 0;
    }

    public void start() {
    }

    public void stop() {
    }


    public boolean requiresUpdateEveryTick() {
        return true;
    }

    public void tick() {
        Level level = this.mob.level();
        BlockPos blockPos = BlockPos.containing(this.mob.position().subtract(0, 0.5, 0));
        level.setBlock(blockPos, ModBlocks.TUMOR_BLOCK.get().defaultBlockState(), 3);
        level.scheduleTick(blockPos, ModBlocks.TUMOR_BLOCK.get(), 2);
        cooldown = 1200;
    }
}
