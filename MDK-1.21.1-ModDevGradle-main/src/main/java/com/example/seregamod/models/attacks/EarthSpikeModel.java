package com.example.seregamod.models.attacks;

import com.example.seregamod.SeregaMod;
import com.example.seregamod.entity.attackAnimEntities.EarthSpike;
import com.example.seregamod.entity.custom.DraggerEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class EarthSpikeModel extends GeoModel<EarthSpike> {
    @Override
    public ResourceLocation getModelResource(EarthSpike animatable) {
        return ResourceLocation.fromNamespaceAndPath(SeregaMod.MODID, "geo/earth_spike.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(EarthSpike animatable) {
        return ResourceLocation.fromNamespaceAndPath(SeregaMod.MODID, "textures/entity/earth_spike.png");
    }

    @Override
    public ResourceLocation getAnimationResource(EarthSpike animatable) {
        return ResourceLocation.fromNamespaceAndPath(SeregaMod.MODID, "animations/earth_spike.animation.json");
    }
}