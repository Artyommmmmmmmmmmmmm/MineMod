package com.example.seregamod.item.eggs;

import com.example.seregamod.entity.ModEntities;
import com.example.seregamod.entity.custom.LurkerEntity;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;

public class LurkerEgg extends Item {
    public LurkerEgg(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (!context.getLevel().isClientSide()) {
            LurkerEntity forwarder = new LurkerEntity(
                    ModEntities.LURKER_ENTITY.get(),
                    context.getLevel()
            );
            forwarder.setPos(context.getClickLocation());
            forwarder.hurtMarked = true;
            context.getLevel().addFreshEntity(forwarder);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.SUCCESS;
    }
}
