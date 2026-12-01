package com.example.seregamod.item.custom;

import com.example.seregamod.entity.ModEntities;
import com.example.seregamod.entity.custom.GrapleEntity;
import com.example.seregamod.entity.custom.RopeGrapleEntity;
import com.example.seregamod.entity.custom.RopeNodeEntity;
import com.example.seregamod.entity.projectiles.SpikeProjectile;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class RopeItem extends Item {

    RopeGrapleEntity grapleBond;
    RopeNodeEntity node1;
    RopeNodeEntity node2;

    public RopeItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        SpikeProjectile spike = new SpikeProjectile(
                ModEntities.SPIKE_PROJECTILE.get(),
                level
        );
        spike.setPos(player.getEyePosition());
        level.addFreshEntity(spike);
        return super.use(level, player, usedHand);
    }
}
