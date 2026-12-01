package com.example.seregamod.models;

import com.example.seregamod.SeregaMod;
import com.example.seregamod.entity.custom.DraggerEntity;
import com.example.seregamod.entity.custom.ForwarderEntity;
import com.example.seregamod.entity.custom.HydraliskEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class HydraliskModel extends GeoModel<HydraliskEntity> {
    @Override
    public ResourceLocation getModelResource(HydraliskEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(SeregaMod.MODID, "geo/hydralisk.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(HydraliskEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(SeregaMod.MODID, "textures/entity/hydralisk.png");
    }

    @Override
    public ResourceLocation getAnimationResource(HydraliskEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(SeregaMod.MODID, "animations/hydralisk.animation.json");
    }
}