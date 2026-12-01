package com.example.seregamod.client.renderTypes;

import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;

public class ModRenderTypes extends RenderType {
    // Приватный конструктор, так как мы наследуемся от RenderType
    private ModRenderTypes(String name, VertexFormat format, VertexFormat.Mode mode, int bufferSize, boolean affectsCrumbling, boolean sortOnUpload, Runnable setupState, Runnable clearState) {
        super(name, format, mode, bufferSize, affectsCrumbling, sortOnUpload, setupState, clearState);
    }

    public static final RenderType LIT_QUADS = RenderType.create(
            "seregamod:lit_quads",
            DefaultVertexFormat.POSITION_COLOR_LIGHTMAP, // Формат с lightmap
            VertexFormat.Mode.QUADS,
            256,
            false,
            true,
            RenderType.CompositeState.builder()
                    .setShaderState(RenderStateShard.RENDERTYPE_LIGHTNING_SHADER) // Или другой подходящий шейдер
                    .setLightmapState(RenderStateShard.LIGHTMAP) // Включаем lightmap
                    .setTransparencyState(RenderStateShard.TRANSLUCENT_TRANSPARENCY)
                    .setCullState(RenderStateShard.NO_CULL) // Отключаем отсечение, чтобы квады были видны с обеих сторон
                    .createCompositeState(false)
    );
}