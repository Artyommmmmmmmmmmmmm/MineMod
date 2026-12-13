package com.example.seregamod.models;

import com.example.seregamod.SeregaMod;
import com.example.seregamod.entity.custom.LurkerEntity;
import com.example.seregamod.entity.custom.SlasherEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class LurkerModel extends GeoModel<LurkerEntity> {
    @Override
    public ResourceLocation getModelResource(LurkerEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(SeregaMod.MODID, "geo/lurker.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(LurkerEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(SeregaMod.MODID, "textures/entity/lurker.png");
    }

    @Override
    public ResourceLocation getAnimationResource(LurkerEntity animatable) {
        return ResourceLocation.fromNamespaceAndPath(SeregaMod.MODID, "animations/lurker.animation.json");
    }
}
