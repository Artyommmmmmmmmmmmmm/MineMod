package com.example.seregamod.client.renderer;

import com.example.seregamod.entity.custom.DraggerEntity;
import com.example.seregamod.models.DraggerModel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import java.util.Optional;

public class DraggerRenderer extends GeoEntityRenderer<DraggerEntity> {
    public DraggerRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new DraggerModel()); // Ссылка на модель
    }

    @Override
    public void renderRecursively(PoseStack poseStack, DraggerEntity animatable, GeoBone bone, RenderType renderType, MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay, int colour) {
        Optional<GeoBone> hammerBone = this.getGeoModel().getBone("web_anchor");

        if (hammerBone.isPresent() && this.getAnimatable() instanceof DraggerEntity mob) {
            // Получаем мировую позицию кости
            Vector3d worldPos = hammerBone.get().getWorldPosition();

            // Сохраняем её в мобе для использования в tick()
            mob.setSpikeWorldPos(new Vec3(worldPos.x, worldPos.y, worldPos.z));
        }
        super.renderRecursively(poseStack, animatable, bone, renderType, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, colour);
    }
    @Override
    public RenderType getRenderType(DraggerEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
        // Используем entityTranslucent для поддержки полупрозрачных пикселей
        return RenderType.entityTranslucent(getTextureLocation(animatable));
    }
    @Override
    public void actuallyRender(PoseStack poseStack, DraggerEntity animatable, BakedGeoModel model,
                               RenderType renderType, MultiBufferSource bufferSource,
                               VertexConsumer buffer, boolean isReRender, float partialTick,
                               int packedLight, int packedOverlay,
                               int colour) {
        // Вычисление альфа-значения на основе состояния сущности

        // Передача вычисленного альфа-значения в родительский метод рендеринга
        super.actuallyRender(poseStack, animatable, model, renderType, bufferSource, buffer,
                isReRender, partialTick, packedLight, packedOverlay,
                FastColor.ARGB32.color(animatable.opacity, 255, 255, 255));
    }
}