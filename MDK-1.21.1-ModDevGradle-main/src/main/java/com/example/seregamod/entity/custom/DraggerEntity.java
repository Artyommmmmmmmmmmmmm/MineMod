package com.example.seregamod.entity.custom;

import com.example.seregamod.client.fx.BoneBoundEffectExecutor;
import com.example.seregamod.goals.DirectionalAttackAimGoal;
import com.example.seregamod.goals.DraggerPullGoal;
import com.example.seregamod.goals.DraggerWebShootGoal;
import com.example.seregamod.goals.MeleeAttackGoal;
import com.lowdragmc.photon.client.fx.FX;
import com.lowdragmc.photon.client.fx.FXHelper;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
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

public class DraggerEntity extends InterfaceEntity implements GeoEntity {

    private static final EntityDataAccessor<Optional<UUID>> DATA_TARGET_UUID =
            SynchedEntityData.defineId(DraggerEntity.class, EntityDataSerializers.OPTIONAL_UUID);
    private static final EntityDataAccessor<Float> TAIL_X =
            SynchedEntityData.defineId(DraggerEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> TAIL_Y =
            SynchedEntityData.defineId(DraggerEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> TAIL_Z =
            SynchedEntityData.defineId(DraggerEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> TAIL_XO =
            SynchedEntityData.defineId(DraggerEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> TAIL_YO =
            SynchedEntityData.defineId(DraggerEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> TAIL_ZO =
            SynchedEntityData.defineId(DraggerEntity.class, EntityDataSerializers.FLOAT);
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private Vec3 spikeWorldPos = new Vec3(0, 0, 0);
    public int opacity = 255;
    private BoneBoundEffectExecutor effectExecutor;
    private double range;
    private double noTargTimer;
    public DraggerEntity(EntityType<? extends Monster> entityType, Level level) {

        super(entityType, level);
        this.noTargTimer = 0;
        this.setSpikePos();
        this.setOldSpikePos();
        this.addTag("hivemind");
    }


    @Override
    protected void registerGoals() {
        this.range = 20;
        this.targetSelector.addGoal(0, new NearestAttackableTargetGoal<>(
                this, Player.class, 10,
                false, false, null));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 20, 5, 6, 10, 10));
        this.goalSelector.addGoal(2, new DraggerPullGoal(this, this.range));
        this.goalSelector.addGoal(3, new DraggerWebShootGoal(this, this.range));
        this.goalSelector.addGoal(4, new DirectionalAttackAimGoal<>(this, 13));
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
        this.opacity--;
        if(this.opacity <= 1) {
            this.opacity = 255;
        }
        this.setOldSpikePos();
        this.setSpikePos();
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
        if (this.getTargetUUID().isPresent() && this.getTarget() != null) {
            UUID saved = this.getTargetUUID().get();
            UUID current = this.getTarget().getUUID();
            if (saved.equals(current)) {
                var target = this.getTarget();
                if (this.distanceTo(target) > this.range) {
                    this.setTargetUUID(null);
                }
            } else {
                this.setTargetUUID(null);
            }
        }
//        if (this.level().isClientSide() && this.spikeWorldPos != null) {
//            FX fx = FXHelper.getFX(ResourceLocation.parse("seregamod:simspaceworld"));
//            double x = this.spikeWorldPos.x();
//            double y = this.spikeWorldPos.y();
//            double z = this.spikeWorldPos.z();
//
//            if (fx != null) {
//                System.out.println(x);System.out.println(y);System.out.println(z);
//                if (this.effectExecutor == null){
//                    this.effectExecutor = new BoneBoundEffectExecutor((ClientLevel) level());
//                    effectExecutor.start(fx);
//                }
//
//                effectExecutor.setPos(new Vector3f((float) x, (float) y, (float) z));
//            }
//        }

        super.tick();
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        // Контроллер 1: IDLE (простой) — играет всегда
        controllers.add(new AnimationController<>(this, "idle", 5, state -> {
            return state.setAndContinue(RawAnimation.begin().thenLoop("idle"));
        }));

        // Контроллер 2: attack (атака) — запускается вручную
        controllers.add(new AnimationController<>(this, "attack", 0, state -> PlayState.STOP)
                .triggerableAnim("attack", RawAnimation.begin().thenPlay("melee_attack"))
                .triggerableAnim("pull_web", RawAnimation.begin().thenPlay("pull_web"))
                );
    }

    // Метод для запуска анимации атаки
    public void playMeleeAttackAnimation() {
        this.stopTriggeredAnim("attack", "attack");
        this.triggerAnim("attack", "attack");
    }
    public void playPullAnimation() {
        this.stopTriggeredAnim("attack", "pull_web");
        this.triggerAnim("attack", "pull_web");
    }

    public void setSpikeWorldPos(Vec3 vec) {
        this.spikeWorldPos = vec;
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


    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_TARGET_UUID, Optional.empty());
        builder.define(TAIL_X, (float) 0.0);
        builder.define(TAIL_Y, (float) 0.0);
        builder.define(TAIL_Z, (float) 0.0);
        builder.define(TAIL_XO, (float) 0.0);
        builder.define(TAIL_YO, (float) 0.0);
        builder.define(TAIL_ZO, (float) 0.0);
    }

    public void setTargetUUID(@Nullable LivingEntity target) {
        this.entityData.set(DATA_TARGET_UUID, Optional.ofNullable(target).map(LivingEntity::getUUID));
    }

    public Optional<UUID> getTargetUUID() {
        return this.entityData.get(DATA_TARGET_UUID);
    }
    public void setSpikePos() {
        this.entityData.set(TAIL_X, (float)this.spikeWorldPos.x);
        this.entityData.set(TAIL_Y, (float)this.spikeWorldPos.y);
        this.entityData.set(TAIL_Z, (float)this.spikeWorldPos.z);
    }

    public Vec3 getSpikePos() {
        return new Vec3(this.entityData.get(TAIL_X),
                        this.entityData.get(TAIL_Y),
                        this.entityData.get(TAIL_Z));
    }
    public void setOldSpikePos() {
        this.entityData.set(TAIL_XO, this.entityData.get(TAIL_X));
        this.entityData.set(TAIL_YO, this.entityData.get(TAIL_Y));
        this.entityData.set(TAIL_ZO, this.entityData.get(TAIL_Z));
    }

    public Vec3 getOldSpikePos() {
        return new Vec3(this.entityData.get(TAIL_XO),
                        this.entityData.get(TAIL_YO),
                        this.entityData.get(TAIL_ZO));
    }
}
