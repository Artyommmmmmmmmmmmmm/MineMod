package com.example.seregamod.entity.attackAnimEntities;

import com.example.seregamod.entity.custom.InterfaceEntity;
import com.example.seregamod.goals.GoalUtility;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.checkerframework.checker.units.qual.N;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

public class EarthSpike extends Entity implements GeoEntity {

    public InterfaceEntity owner;

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    public EarthSpike(EntityType<?> entityType, Level level) {
        super((EntityType<? extends Monster>) entityType, level);
    }

    public void setOwner(InterfaceEntity owner) {
        this.owner = owner;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
    }

    @Override
    public void tick() {
        if (this.tickCount == 6 & this.owner != null) {
            GoalUtility.animatedSummonAttackExceptHive(this.owner, this, 2, 1, 1, 5);
        }
        if (this.tickCount >= 40) {
            this.discard();
        }
        super.tick();
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {

        // Контроллер 2: attack (атака) — запускается вручную
        controllers.add(new AnimationController<>(this, "attack", 0, state -> PlayState.STOP)
                .triggerableAnim("spikeAttack", RawAnimation.begin().thenPlay("spikeAttack"))
        );
    }

    // Метод для запуска анимации атаки
    public void playAttackAnimation() {
        this.stopTriggeredAnim("attack", "spikeAttack");
        this.triggerAnim("attack", "spikeAttack");
    }
    @Override
    public void readAdditionalSaveData(CompoundTag compoundTag) {

    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compoundTag) {

    }
}
