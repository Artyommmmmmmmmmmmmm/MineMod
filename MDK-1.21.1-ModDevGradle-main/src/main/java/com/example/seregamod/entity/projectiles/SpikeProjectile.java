package com.example.seregamod.entity.projectiles;

import com.example.seregamod.entity.custom.DraggerEntity;
import com.example.seregamod.entity.custom.HydraliskEntity;
import com.example.seregamod.item.ModItems;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

public class SpikeProjectile extends AbstractArrow {
    public SpikeProjectile(EntityType<SpikeProjectile> entityEntityType, Level level) {
        super(entityEntityType, level);
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        Entity target = result.getEntity();
        if (target instanceof LivingEntity living) {
            living.hurt(this.damageSources().arrow(this, this.getOwner()), (float) this.getBaseDamage());
            if (this.getOwner() instanceof DraggerEntity dragger) {
                dragger.setTargetUUID(living);
            }
        }
        this.discard(); // Удаляем снаряд
        // Ваша логика, например, поджог или взрыв
//        result.getEntity().setRemainingFireTicks(100);
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        this.discard();
    }

    @Override
    protected ItemStack getPickupItem() {
        return new ItemStack(ModItems.SEREGA_HOE.get()); // Что подбирается с земли
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return new ItemStack(ModItems.SEREGA_HOE.get());
    }
}