package com.example.seregamod.client.renderer;

import com.example.seregamod.entity.projectiles.SpikeProjectile;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class SpikeProjectileRenderer extends ArrowRenderer<SpikeProjectile> {
    public SpikeProjectileRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(@NotNull SpikeProjectile spikeProjectile) {
        return ResourceLocation.fromNamespaceAndPath("seregamod", "textures/projectile/spike_projectile.png");
    }

}