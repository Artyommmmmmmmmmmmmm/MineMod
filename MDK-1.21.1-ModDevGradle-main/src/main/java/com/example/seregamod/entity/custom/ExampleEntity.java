package com.example.seregamod.entity.custom;

import com.example.seregamod.animDispatchers.ExampleDispatcher;
import com.example.seregamod.client.fx.BoneBoundEffectExecutor;
import com.example.seregamod.client.particle.ModParticles;
import com.example.seregamod.goals.*;
import com.lowdragmc.photon.client.fx.BlockEffectExecutor;
import com.lowdragmc.photon.client.fx.EntityEffectExecutor;
import com.lowdragmc.photon.client.fx.FX;
import com.lowdragmc.photon.client.fx.FXHelper;
import mod.azure.azurelib.common.util.MoveAnalysis;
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
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.Turtle;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.AABB;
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

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ExampleEntity extends Monster {
    public final ExampleDispatcher dispatcher;
    public final MoveAnalysis moveAnalysis;
    public boolean attack = false;
    public int attackTimer = 0;
    private final Map<String, AnchorState> anchorStates = new HashMap<>();
    public AnchorState getAnchorState(String legName) {
        return anchorStates.computeIfAbsent(legName, k -> new AnchorState());
    }
    public static class AnchorState {
        public double worldX, worldY, worldZ;
        public boolean initialized;
    }

    public ExampleEntity(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);
        this.dispatcher = new ExampleDispatcher(this);
        this.moveAnalysis = new MoveAnalysis(this);
        this.addTag("hivemind");
    }

    @Override
    protected void registerGoals() {
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(
                this, Player.class, 10,
                false, false, null));
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(1, new FollowGoal(this, 1f, true));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
    }
    @Override
    public void tick() {
        super.tick();
        if (this.getTarget() != null) {
            this.setLookTarget(this.getTarget());
        }
        if (this.tickCount % 100 == 0) {
            this.setAttacking(true);
            this.attack = true;
        }
        if (this.attack) {
            this.attackTimer ++;
        }
        if (this.attackTimer >= 20) {
            this.setAttacking(false);
            this.attack = false;
            this.attackTimer = 0;
        }
        moveAnalysis.update();

        if (this.level().isClientSide) {
            if (moveAnalysis.isMovingHorizontally() && this.onGround()) {
                this.dispatcher.walk();
            } else {
                this.dispatcher.idle();
            }
        }
    }
//    @Override
//    public boolean doHurtTarget(Entity target) {
//        this.dispatcher.attack();  // вместо triggerAnim
//        return super.doHurtTarget(target);
//    }
    private static final EntityDataAccessor<Integer> DATA_LOOK_TARGET_ID =
            SynchedEntityData.defineId(ExampleEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> IS_ATTACKING =
            SynchedEntityData.defineId(ExampleEntity.class, EntityDataSerializers.BOOLEAN);
    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_LOOK_TARGET_ID, -1);
        builder.define(IS_ATTACKING, false);
    }

    public void setAttacking(Boolean isAttacking) {
        this.entityData.set(IS_ATTACKING, isAttacking);
    }

    public Boolean getIsAttacking() {
        return this.entityData.get(IS_ATTACKING);
    }

    public void setLookTarget(Entity target) {
        this.entityData.set(DATA_LOOK_TARGET_ID, target != null ? target.getId() : -1);
    }

    public Entity getLookTarget() {
        int id = this.entityData.get(DATA_LOOK_TARGET_ID);
        if (id == -1) return null;
        return this.level().getEntity(id);
    }
    // остальные registerGoals, createAttributes, tick остаются без изменений
}