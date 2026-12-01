package com.example.seregamod.client.renderer.vfx;

import com.example.seregamod.entity.custom.DraggerEntity;
import com.example.seregamod.entity.custom.HydraliskEntity;
import com.example.seregamod.entity.projectiles.SpikeProjectile;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

import java.util.List;

@EventBusSubscriber(modid = "seregamod", value = Dist.CLIENT)
public class BeamRendererHandler {

    private static final ResourceLocation CHAIN_TEXTURE =
            ResourceLocation.fromNamespaceAndPath("seregamod", "textures/entity/chain.png");

    private static final float TEXTURE_LENGTH_IN_BLOCKS = 1.0f;
    private static final float BEAM_WIDTH = 0.15f;
    private static Vec3 spikePos = Vec3.ZERO;
    private static Vec3 prevSpikePos = Vec3.ZERO;

    @SubscribeEvent
    public static void onRenderLevel(RenderLevelStageEvent event) {
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_TRANSLUCENT_BLOCKS) {
            return;
        }

        Level level = Minecraft.getInstance().level;
        if (level == null) return;

        var myMobs = level.getEntitiesOfClass(DraggerEntity.class,
                new AABB(event.getCamera().getPosition(), event.getCamera().getPosition()).inflate(100)
        );
        for (DraggerEntity myMob: myMobs){
            if (myMob == null) return;

            List<SpikeProjectile> projectiles = level.getEntitiesOfClass(SpikeProjectile.class,
                            myMob.getBoundingBox().inflate(100)
                    ).stream()
                    .filter(p -> p.getOwner() == myMob)
                    .toList();

            PoseStack poseStack = event.getPoseStack();
            MultiBufferSource.BufferSource bufferSource = Minecraft.getInstance().renderBuffers().bufferSource();
            Vec3 camera = event.getCamera().getPosition();

            poseStack.pushPose();
            poseStack.translate(-camera.x, -camera.y, -camera.z);

            // entityCutoutNoCull — отключает отсечение задних граней, чтобы луч был виден с любой стороны.
            // Если хотите оставить culling — используйте entityCutout.
            RenderType renderType = RenderType.entityCutoutNoCull(CHAIN_TEXTURE);
            VertexConsumer consumer = bufferSource.getBuffer(renderType);


            prevSpikePos = myMob.getOldSpikePos();
            spikePos = myMob.getSpikePos();

            DeltaTracker delta = event.getPartialTick();
            float partialTick = delta.getGameTimeDeltaPartialTick(true);
            Vec3 start = new Vec3(
                    Mth.lerp(partialTick, prevSpikePos.x, spikePos.x),
                    Mth.lerp(partialTick, prevSpikePos.y, spikePos.y),
                    Mth.lerp(partialTick, prevSpikePos.z, spikePos.z)
            );

            if (!projectiles.isEmpty()) {
                for (SpikeProjectile projectile : projectiles) {
                    Vec3 end = projectile.getPosition(partialTick);
                    drawBeamCrossed(poseStack, consumer, level, start, end, BEAM_WIDTH);
                }
            }

            if (myMob.getTargetUUID().isPresent()) {
                LivingEntity target = myMob.getTargetUUID()
                        .flatMap(uuid -> level.getEntitiesOfClass(LivingEntity.class,
                                        myMob.getBoundingBox().inflate(100))
                                .stream()
                                .filter(e -> e.getUUID().equals(uuid))
                                .findFirst())
                        .orElse(null);
                if (target instanceof Player player) {
                    if (player.isCreative()) {
                        return;
                    }
                }
                if (target.isAlive()) {
                    Vec3 end = target.getEyePosition(partialTick).subtract(0, 0.5, 0);
                    drawBeamCrossed(poseStack, consumer, level, start, end, BEAM_WIDTH);
                }

            }
            poseStack.popPose();
        }

        // НЕ вызываем endBatch вручную — NeoForge завершит пакет в конце кадра.
        // Ручной endBatch для глобального bufferSource может конфликтовать с другими системами.
    }

    private static void drawBeamCrossed(PoseStack poseStack, VertexConsumer consumer, Level level,
                                        Vec3 start, Vec3 end, float width) {
        Vec3 beamDir = end.subtract(start);
        if (beamDir.lengthSqr() < 1.0E-6) return;
        beamDir = beamDir.normalize();

        // Ось A: перпендикулярна лучу и "верху"
        Vec3 up = new Vec3(0, 1, 0);
        Vec3 sideADir = beamDir.cross(up);
        if (sideADir.lengthSqr() < 0.001) {
            sideADir = beamDir.cross(new Vec3(1, 0, 0));
        }
        sideADir = sideADir.normalize();

        // Ось B: перпендикулярна лучу и оси A
        Vec3 sideBDir = beamDir.cross(sideADir).normalize();

        Vec3 sideA = sideADir.scale(width * 0.5f);
        Vec3 sideB = sideBDir.scale(width * 0.5f);

        float distance = (float) start.distanceTo(end);
        float uMax = distance / TEXTURE_LENGTH_IN_BLOCKS;

        int lightStart = LevelRenderer.getLightColor(level, BlockPos.containing(start));
        int lightEnd = LevelRenderer.getLightColor(level, BlockPos.containing(end));

        // Нормали для каждой полосы
        Vec3 normalA = beamDir.cross(sideADir).normalize();
        Vec3 normalB = beamDir.cross(sideBDir).normalize();

        // Полоса A
        Vec3 a1 = start.add(sideA);
        Vec3 a2 = start.subtract(sideA);
        Vec3 a3 = end.add(sideA);
        Vec3 a4 = end.subtract(sideA);

        addVertex(consumer, poseStack, a1, 0.0f, 0.0f, lightStart, normalA);
        addVertex(consumer, poseStack, a2, 0.0f, 1.0f, lightStart, normalA);
        addVertex(consumer, poseStack, a3, uMax, 0.0f, lightEnd, normalA);

        addVertex(consumer, poseStack, a2, 0.0f, 1.0f, lightStart, normalA);
        addVertex(consumer, poseStack, a4, uMax, 1.0f, lightEnd, normalA);
        addVertex(consumer, poseStack, a3, uMax, 0.0f, lightEnd, normalA);

        // Полоса B
        Vec3 b1 = start.add(sideB);
        Vec3 b2 = start.subtract(sideB);
        Vec3 b3 = end.add(sideB);
        Vec3 b4 = end.subtract(sideB);

        addVertex(consumer, poseStack, b1, 0.0f, 0.0f, lightStart, normalB);
        addVertex(consumer, poseStack, b2, 0.0f, 1.0f, lightStart, normalB);
        addVertex(consumer, poseStack, b3, uMax, 0.0f, lightEnd, normalB);

        addVertex(consumer, poseStack, b2, 0.0f, 1.0f, lightStart, normalB);
        addVertex(consumer, poseStack, b4, uMax, 1.0f, lightEnd, normalB);
        addVertex(consumer, poseStack, b3, uMax, 0.0f, lightEnd, normalB);
    }

    private static void addVertex(VertexConsumer consumer, PoseStack poseStack,
                                  Vec3 pos, float u, float v, int packedLight, Vec3 normal) {
        consumer.addVertex(poseStack.last().pose(), (float) pos.x, (float) pos.y, (float) pos.z)
                .setColor(1.0f, 1.0f, 1.0f, 1.0f)
                .setUv(u, v)
                .setOverlay(OverlayTexture.NO_OVERLAY)
                .setLight(packedLight)
                .setNormal((float) normal.x, (float) normal.y, (float) normal.z);
    }
}