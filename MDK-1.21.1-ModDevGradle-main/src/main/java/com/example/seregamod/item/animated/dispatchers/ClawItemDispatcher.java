package com.example.seregamod.item.animated.dispatchers;

import mod.azure.azurelib.common.animation.dispatch.command.AzCommand;
import mod.azure.azurelib.common.animation.play_behavior.AzPlayBehaviors;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;

public class ClawItemDispatcher {
    private static final AzCommand ATTACK_COMMAND = AzCommand.create(
            "base_controller", "walk", AzPlayBehaviors.LOOP
    );

    public void attack(Entity entity, ItemStack stack) {
        ATTACK_COMMAND.sendForItem(entity, stack);
    }
}