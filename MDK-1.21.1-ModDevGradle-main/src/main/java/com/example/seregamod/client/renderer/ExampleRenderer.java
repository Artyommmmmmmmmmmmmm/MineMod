package com.example.seregamod.client.renderer;

import com.example.seregamod.animators.ExampleAnimator;
import com.example.seregamod.entity.custom.DraggerEntity;
import com.example.seregamod.entity.custom.ExampleEntity;
import com.example.seregamod.entity.custom.ForwarderEntity;
import com.example.seregamod.entity.custom.SlasherEntity;
import com.example.seregamod.models.DraggerModel;
import com.example.seregamod.models.ExampleModel;
import com.example.seregamod.models.ForwarderModel;
import com.example.seregamod.models.SlasherModel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import mod.azure.azurelib.common.render.entity.AzEntityRenderer;
import mod.azure.azurelib.common.render.entity.AzEntityRendererConfig;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

import java.util.Optional;

public class ExampleRenderer extends AzEntityRenderer<ExampleEntity> {
    private static final ResourceLocation GEO = ResourceLocation.fromNamespaceAndPath(
            "seregamod", "geo/example.geo.json"
    );
    private static final ResourceLocation TEX = ResourceLocation.fromNamespaceAndPath(
            "seregamod", "textures/entity/example.png"
    );

    public ExampleRenderer(EntityRendererProvider.Context context) {
        super(
                AzEntityRendererConfig.<ExampleEntity>builder(GEO, TEX)
                        .setAnimatorProvider(ExampleAnimator::new)
                        .build(),
                context
        );
    }
}