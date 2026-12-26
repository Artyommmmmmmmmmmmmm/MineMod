package com.example.seregamod.animators;

import com.example.seregamod.entity.custom.ExampleEntity;
import mod.azure.azurelib.common.animation.AzAnimatorConfig;
import mod.azure.azurelib.common.animation.controller.AzAnimationController;
import mod.azure.azurelib.common.animation.controller.AzAnimationControllerContainer;
import mod.azure.azurelib.common.animation.impl.AzEntityAnimator;
import mod.azure.azurelib.common.animation.pose.*;
import mod.azure.azurelib.common.animation.pose.ik.AzIkChain;
import mod.azure.azurelib.common.animation.pose.ik.AzIkSolvers;
import mod.azure.azurelib.common.animation.pose.ik.AzIkTarget;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

public class ExampleAnimator extends AzEntityAnimator<ExampleEntity> {
    private static final ResourceLocation ANIMATIONS = ResourceLocation.fromNamespaceAndPath(
            "seregamod", "animations/entity/quadruped.animation.json"
    );

    public ExampleAnimator() {
        super(AzAnimatorConfig.defaultConfig());
    }

    @Override
    public void registerControllers(AzAnimationControllerContainer<ExampleEntity> container) {
        container.add(
                AzAnimationController.builder(this, "base_controller").build()
        );
    }

    @Override
    public @NotNull ResourceLocation getAnimationLocation(ExampleEntity animatable) {
        return ANIMATIONS;
    }

    private static final AzBoneConstraint RIGHT_FRONT_LEG_LIMIT = AzBoneConstraints.limit("right_front_leg", -45, 45, -45, 45, -45, 30);
    private static final AzBoneConstraint RIGHT_FRONT_MIDEND_LIMIT = AzBoneConstraints.limit("right_front_midend", 0, 0, 0, 0, 0, -30);
    private static final AzBoneConstraint RIGHT_FRONT_END_LIMIT = AzBoneConstraints.limit("right_front_end", 0, 0, 0, 0, 0, 0);
    private static final AzBoneConstraint RIGHT_FRONT_MIDDLE_LIMIT = AzBoneConstraints.limit("right_front_middle", -30, 30, -30, 30, 0, 120);
    private static final AzBoneConstraint LEFT_FRONT_LEG_LIMIT = AzBoneConstraints.limit("left_front_leg", -45, 45, -45, 45, -30, 45);
    private static final AzBoneConstraint LEFT_FRONT_MIDDLE_LIMIT = AzBoneConstraints.limit("left_front_middle", -30, 30, -30, 30, -120, 0);
    private static final AzBoneConstraint LEFT_FRONT_END_LIMIT = AzBoneConstraints.limit("left_front_end", 0, 0, 0, 0, 0, 0);
    private static final AzBoneConstraint LEFT_FRONT_MIDEND_LIMIT = AzBoneConstraints.limit("left_front_midend", 0, 0, 0, 0, 0, 30);
    private static final AzBoneConstraint RIGHT_BACK_LEG_LIMIT = AzBoneConstraints.limit("right_back_leg", -45, 45, -45, 45, -45, 30);
    private static final AzBoneConstraint RIGHT_BACK_MIDDLE_LIMIT = AzBoneConstraints.limit("right_back_middle", -30, 30, -30, 30, 0, 120);
    private static final AzBoneConstraint RIGHT_BACK_END_LIMIT = AzBoneConstraints.limit("right_back_end", 0, 0, 0, 0, 0, 0);
    private static final AzBoneConstraint RIGHT_BACK_MIDEND_LIMIT = AzBoneConstraints.limit("right_back_midend", 0, 0, 0, 0, 0, -30);
    private static final AzBoneConstraint LEFT_BACK_LEG_LIMIT = AzBoneConstraints.limit("left_back_leg", -45, 45, -45, 45, -30, 45);
    private static final AzBoneConstraint LEFT_BACK_MIDDLE_LIMIT = AzBoneConstraints.limit("left_back_middle", -30, 30, -30, 30, -120, 0);
    private static final AzBoneConstraint LEFT_BACK_END_LIMIT = AzBoneConstraints.limit("left_back_end", 0, 0, 0, 0, 0, 0);
    private static final AzBoneConstraint LEFT_BACK_MIDEND_LIMIT = AzBoneConstraints.limit("left_back_midend", 0, 0, 0, 0, 0, 30);

    @Override
    protected void registerPoseModifiers(AzPoseModifierRegistry<ExampleEntity> modifiers) {
        modifiers.add("right_front_leg_ik", AzIkChain.<ExampleEntity>builder(
                        "right_front_leg", "right_front_middle", "right_front_midend", "right_front_end", "right_front_ik_toucher")
                .solver(AzIkSolvers.ccd(10, 0.1F))
                .target(calculateAnchor("right_front"))
                .constraint(RIGHT_FRONT_LEG_LIMIT, RIGHT_FRONT_MIDDLE_LIMIT, RIGHT_FRONT_MIDEND_LIMIT, RIGHT_FRONT_END_LIMIT)
                .build()).priority(50);

        modifiers.add("right_back_leg_ik", AzIkChain.<ExampleEntity>builder(
                        "right_back_leg", "right_back_middle", "right_back_midend", "right_back_end", "right_back_ik_toucher")
                .solver(AzIkSolvers.ccd(10, 0.1F))
                .target(calculateAnchor("right_back"))
                .constraint(RIGHT_BACK_LEG_LIMIT, RIGHT_BACK_MIDDLE_LIMIT, RIGHT_BACK_MIDEND_LIMIT, RIGHT_BACK_END_LIMIT)
                .build()).priority(50);

        modifiers.add("left_back_leg_ik", AzIkChain.<ExampleEntity>builder(
                        "left_back_leg", "left_back_middle", "left_back_midend", "left_back_end", "left_back_ik_toucher")
                .solver(AzIkSolvers.ccd(10, 0.1F))
                .target(calculateAnchor("left_back"))
                .constraint(LEFT_BACK_LEG_LIMIT, LEFT_BACK_MIDDLE_LIMIT, LEFT_BACK_MIDEND_LIMIT, LEFT_BACK_END_LIMIT)
                .build()).priority(50);

        modifiers.add("left_front_leg_ik", AzIkChain.<ExampleEntity>builder(
                        "left_front_leg", "left_front_middle", "left_front_midend", "left_front_end", "left_front_ik_toucher")
                .solver(AzIkSolvers.ccd(10, 0.1F))
                .target(calculateAnchor("left_front"))
                .constraint(LEFT_FRONT_LEG_LIMIT, LEFT_FRONT_MIDDLE_LIMIT, LEFT_FRONT_MIDEND_LIMIT, LEFT_FRONT_END_LIMIT)
                .build()).priority(50);

        modifiers.add("step_targets", pose -> {
            ExampleEntity entity = pose.animatable();
            Vec3 move = entity.getDeltaMovement();
            if (move.horizontalDistanceSqr() < 1.0E-4) return;
            Vec3 dir = new Vec3(move.x, 0, move.z).normalize();
            float threshold = 8.0F;
            float step = 6.0F;
            // stepTarget(pose, dir, "left_front_ik_target", "left_front_leg", threshold, step);
            // ... остальные ноги
        }).priority(40);
    }

    /**
     * Замыкание: возвращает AzIkTarget, захватывающий legName.
     * Состояние якоря хранится в ExampleEntity (entity.getAnchorState(legName)),
     * потому что pose.state() конфликтует с ChainState внутри AzIkChain.
     */
    private static AzIkTarget<ExampleEntity> calculateAnchor(String legName) {
        return (pose, effector, dest) -> {
            ExampleEntity entity = (ExampleEntity) pose.animatable();
            ExampleEntity.AnchorState state = entity.getAnchorState(legName);

            state.initialized = true;

            if (state == null || !state.initialized) return false;
            Vector3f modelPos = AzEntityModelSpace.DEFAULT.worldToModel(
                    entity,
                    pose.partialTick(),
                    (float) state.worldX,
                    (float) state.worldY,
                    (float) state.worldZ,
                    new Vector3f()
            );

            dest.set(modelPos.x(), modelPos.y(), modelPos.z());
            return true;
        };
    }
}
//
//    private static void stepTarget(AzPoseContext pose, Vec3 dir,
//                                   String targetName, String legRootName,
//                                   float threshold, float step) {
//        TargetPosition targPos = (TargetPosition) pose.state(TargetPosition::new);
//        ExampleEntity entity = (ExampleEntity) pose.animatable();
//        var target = pose.bone(targetName);
//        var legRoot = pose.bone(legRootName);
//        targPos.x += (float)entity.getDeltaMovement().x();
//        targPos.z += (float)entity.getDeltaMovement().z();
//        Vector3fc targetVec = new Vec3(targPos.x, 0, targPos.z).toVector3f();
//        Vector3fc legVec = legRoot.currentPosition();
//
//        double dist = targetVec.distance(legVec);
//
//        if (dist > 5) {
//
//            targPos.x += targPos.x + (float)entity.getDeltaMovement().x();
//            targPos.z += targPos.z + (float)entity.getDeltaMovement().z();
//            target.setPosition(targPos.x, 0, targPos.z);
//        }
//    }
//
//}