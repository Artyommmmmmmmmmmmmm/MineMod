package com.example.seregamod.entity.custom;

import com.example.seregamod.client.fx.BoneBoundEffectExecutor;
import com.example.seregamod.client.particle.ModParticles;
import com.example.seregamod.goals.*;
import com.lowdragmc.photon.client.fx.BlockEffectExecutor;
import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.client.fx.FX;
import com.lowdragmc.photon.client.fx.FXHelper;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.Turtle;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

import javax.annotation.Nullable;
import java.util.Optional;
import java.util.UUID;

public class HydraliskEntity extends InterfaceEntity implements GeoEntity {

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    public HydraliskEntity(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);
        this.addTag("hivemind");
    }


    @Override
    protected void registerGoals() {
        this.targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(
                this, Player.class, 10,
                false, false, null));
//        this.goalSelector.addGoal(0, new PullGoal(this));
//        this.goalSelector.addGoal(0, new LayTumorGoal((this)));

//        this.goalSelector.addGoal(2, new EarthSpikeAttack(this));
//        this.goalSelector.addGoal(2, new GrabPlayerGoal(this, 20, 5, 5));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 20, 4, 3, 10, 5));
        this.goalSelector.addGoal(2, new ShootSpikesGoal((this)));
        this.goalSelector.addGoal(3, new DirectionalAttackAimGoal<>(this, 20));
        this.goalSelector.addGoal(4, new FollowGoal(this, 1f, true));
//        this.goalSelector.addGoal(0, new JumpAttackGoal(this));
//        this.goalSelector.addGoal(1, new MeleeAttackGoal(
//                this, 1.0f, true
//        ));
        super.registerGoals();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.FOLLOW_RANGE, 35.0)
                .add(Attributes.MOVEMENT_SPEED, 0.23F)
                .add(Attributes.ATTACK_DAMAGE, 3.0)
                .add(Attributes.ARMOR, 2.0);
    }

    @Override
    public void tick() {
        if (this.getTarget() != null) {
            Path path = this.getNavigation().getPath();
            if (path != null) {
                for (int i = 0; i < path.getNodeCount(); i++) {
                    if (this.level() instanceof ServerLevel serverLevel) {
                        serverLevel.sendParticles(
                                ParticleTypes.CHERRY_LEAVES,
                                path.getNode(i).x, path.getNode(i).y, path.getNode(i).z,
                                2,
                                0.1, 0.1, 0.1,
                                0.1
                        );
                    }
                }
            }
        }
        super.tick();
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        // Контроллер 1: IDLE (простой) — играет всегда
        controllers.add(new AnimationController<>(this, "idle", 5, state -> {
            return state.setAndContinue(RawAnimation.begin().thenLoop("IDLE"));
        }));
        // Контроллер 2: attack (атака) — запускается вручную
        controllers.add(new AnimationController<>(this, "walk", 5, state -> {
            if (state.isMoving()) {
                return state.setAndContinue(RawAnimation.begin().thenLoop("walk"));
            }
            return PlayState.STOP;
        }));
        controllers.add(new AnimationController<>(this, "attack", 0, state -> PlayState.STOP)
                .triggerableAnim("attack", RawAnimation.begin().thenPlay("attack")));
        controllers.add(new AnimationController<>(this, "melee_attack", 0, state -> PlayState.STOP)
                .triggerableAnim("melee_attack", RawAnimation.begin().thenPlay("melee_attack")));
    }

    // Метод для запуска анимации атаки
    public void playAttackAnimation() {
        this.stopTriggeredAnim("attack", "attack");
        this.triggerAnim("attack", "attack");
    }
    public void playMeleeAttackAnimation() {
        this.stopTriggeredAnim("melee_attack", "melee_attack");
        this.triggerAnim("melee_attack", "melee_attack");
    }
    @Override
    public boolean doHurtTarget(Entity target) {
        this.playAttackAnimation();
        return super.doHurtTarget(target);
    }
    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

}
