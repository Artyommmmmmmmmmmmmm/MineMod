package com.example.seregamod.client;

import com.example.seregamod.client.renderer.*;
import com.example.seregamod.client.renderer.attacks.EarthSpikeRenderer;
import com.example.seregamod.client.renderer.azurelibRenderer.ClawItemRenderer;
import com.example.seregamod.entity.ModEntities;
import com.example.seregamod.entity.attackAnimEntities.EarthSpike;
import com.example.seregamod.entity.custom.DraggerEntity;
import com.example.seregamod.entity.custom.RopeNodeEntity;
import com.example.seregamod.entity.custom.SlasherEntity;
import com.example.seregamod.entity.custom.StomperEntity;
import com.example.seregamod.item.ModItems;
import com.example.seregamod.models.attacks.EarthSpikeModel;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import mod.azure.azurelib.common.animation.cache.AzIdentityRegistry;
import mod.azure.azurelib.common.render.item.AzItemRendererRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;

@EventBusSubscriber(modid = "seregamod", value = Dist.CLIENT)
public class ClientModEvents {

    @SubscribeEvent
    public static void RegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(
                ModEntities.GRAPLE_ENTITY.get(),
                GrapleRenderer::new
        );
        event.registerEntityRenderer(
                ModEntities.DRAGGER_ENTITY.get(),
                DraggerRenderer::new
        );
        event.registerEntityRenderer(
                ModEntities.SLASHER_ENTITY.get(),
                SlasherRenderer::new
        );
        event.registerEntityRenderer(
                ModEntities.ROPE_GRAPLE_ENTITY.get(),
                RopeGrapleRenderer::new
        );
        event.registerEntityRenderer(
                ModEntities.ROPE_NODE_ENTITY.get(),
                RopeNodeRenderer::new
        );
        event.registerEntityRenderer(
                ModEntities.ZERGLING_ENTITY.get(),
                ZerglingRenderer::new
        );
        event.registerEntityRenderer(
                ModEntities.STOMPER_ENTITY.get(),
                StomperRenderer::new
        );
        event.registerEntityRenderer(
                ModEntities.FORWARDER_ENTITY.get(),
                ForwarderRenderer::new
        );
        event.registerEntityRenderer(
                ModEntities.SPIKE_PROJECTILE.get(),
                SpikeProjectileRenderer::new
        );
        event.registerEntityRenderer(
                ModEntities.HYDRALISK_ENTITY.get(),
                HydraliskRenderer::new
        );
        event.registerEntityRenderer(
                ModEntities.EARTH_SPIKE.get(),
                EarthSpikeRenderer::new
        );
        event.registerEntityRenderer(
                ModEntities.LURKER_ENTITY.get(),
                LurkerRenderer::new
        );
        event.registerEntityRenderer(
                ModEntities.EXAMPLE_ENTITY.get(),
                ExampleRenderer::new
        );

//        event.enqueueWork(() -> {
//            AzItemRendererRegistry.register(
//                    ClawItemRenderer::new,
//                    ModItems.CLAW_ITEM.get()
//            );
//        });

    }
    @SubscribeEvent
    private static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            AzItemRendererRegistry.register(ClawItemRenderer::new,
                    ModItems.CLAW_ITEM.get()
            );
        });
    }
}
