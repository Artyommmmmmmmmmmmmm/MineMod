package com.example.seregamod.client.renderer;

import com.example.seregamod.entity.custom.LurkerEntity;
import com.example.seregamod.models.LurkerModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class LurkerRenderer extends GeoEntityRenderer<LurkerEntity> {
    public LurkerRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new LurkerModel()); // Ссылка на модель
    }
}