package com.example.seregamod.animDispatchers;

import com.example.seregamod.entity.custom.ExampleEntity;
import mod.azure.azurelib.common.animation.dispatch.command.AzCommand;
import mod.azure.azurelib.common.animation.play_behavior.AzPlayBehaviors;

public class ExampleDispatcher {
    private static final AzCommand IDLE_COMMAND = AzCommand.create(
            "base_controller", "idle", AzPlayBehaviors.LOOP
    );
    private static final AzCommand WALK_COMMAND = AzCommand.create(
            "base_controller", "walk", AzPlayBehaviors.LOOP
    );
    private final ExampleEntity entity;

    public ExampleDispatcher(ExampleEntity animatable) {
        this.entity = animatable;
    }

    public void idle() {
        IDLE_COMMAND.sendForEntity(entity);
    }
    public void walk() {
        WALK_COMMAND.sendForEntity(entity);
    }
}