package com.example.seregamod.entity.custom;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;

public abstract class InterfaceEntity extends Monster {
    protected InterfaceEntity(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);
    }

    public void playAttackAnimation() {}
    public void playMeleeAttackAnimation() {}
    public void playRangedAttackAnimation() {}
}
