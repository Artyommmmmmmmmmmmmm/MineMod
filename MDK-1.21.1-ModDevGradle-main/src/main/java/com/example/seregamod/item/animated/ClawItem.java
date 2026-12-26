package com.example.seregamod.item.animated;

import com.example.seregamod.item.animated.dispatchers.ClawItemDispatcher;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class ClawItem extends Item {
    public final ClawItemDispatcher dispatcher = new ClawItemDispatcher();

    public ClawItem(Properties properties) {
        super(properties);
    }

    @Override
    public void onUseTick(Level level, LivingEntity entity, ItemStack stack, int remaining) {
        if (entity instanceof Player player && !level.isClientSide()) {
            dispatcher.attack(player, stack);
            // Здесь можно добавить логику урона/эффектов
        }
    }
}