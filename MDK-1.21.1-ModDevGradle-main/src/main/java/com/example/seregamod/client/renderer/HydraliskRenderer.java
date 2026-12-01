package com.example.seregamod.client.renderer;

import com.example.seregamod.entity.custom.DraggerEntity;
import com.example.seregamod.entity.custom.HydraliskEntity;
import com.example.seregamod.entity.custom.SlasherEntity;
import com.example.seregamod.models.DraggerModel;
import com.example.seregamod.models.HydraliskModel;
import com.example.seregamod.models.SlasherModel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

import java.util.Optional;

public class HydraliskRenderer extends GeoEntityRenderer<HydraliskEntity> {
    public HydraliskRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new HydraliskModel()); // Ссылка на модель
    }
}