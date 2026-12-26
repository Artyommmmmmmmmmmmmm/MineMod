package com.example.seregamod.client.renderer.azurelibRenderer;

import com.example.seregamod.item.animated.animators.ClawItemAnimator;
import mod.azure.azurelib.common.render.item.AzItemRenderer;
import mod.azure.azurelib.common.render.item.AzItemRendererConfig;
import net.minecraft.resources.ResourceLocation;

public class ClawItemRenderer extends AzItemRenderer {
    private static final ResourceLocation GEO = ResourceLocation.fromNamespaceAndPath(
            "seregamod", "geo/example.geo.json"
    );
    private static final ResourceLocation TEX = ResourceLocation.fromNamespaceAndPath(
            "seregamod", "textures/entity/example.png"
    );

    public ClawItemRenderer() {
        super(AzItemRendererConfig.builder(GEO, TEX)
                .setAnimatorProvider(ClawItemAnimator::new)
                .useNewOffset(true)
                .build());
    }
}