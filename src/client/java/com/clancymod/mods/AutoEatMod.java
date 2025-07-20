package com.clancymod.mods;

import com.clancymod.events.UpdateListener;
import com.clancymod.utils.ClancyModUtil;
import com.clancymod.utils.Mod;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public class AutoEatMod extends Mod
	implements UpdateListener
{
	public static int consumeTicks = 0;
	public AutoEatMod() {
		this.name = "auto_eat";
	}

	@Override
	public void onUpdate() {
		PlayerEntity playerEntity = ClancyModUtil.INSTANCE.MC.player;
		if(playerEntity == null) return;
		ClancyModUtil.INSTANCE.LOGGER.error("EATING");
		
		if(consumeTicks > 0) { --consumeTicks; return;}
		
		ItemStack activeItemStack = playerEntity.getStackInHand(Hand.MAIN_HAND);
		Item activeItem = activeItemStack.getItem();
		if(activeItem == Items.WOODEN_SWORD ||
				activeItem == Items.STONE_SWORD ||
				activeItem == Items.NETHERITE_SWORD ||
				activeItem == Items.IRON_SWORD ||
				activeItem == Items.GOLDEN_SWORD ||
				activeItem == Items.DIAMOND_SWORD)
			return;
		
		if(playerEntity.getHungerManager().isNotFull()) {
			ItemStack stack;
			for(int i = 0; i < playerEntity.getInventory().size(); i++) {
				stack = playerEntity.getInventory().getStack(i);
				Item item = stack.getItem();
				if(item.isFood() && item.getFoodComponent() != null) {
					consumeTicks = stack.getMaxUseTime();
					playerEntity.getInventory().setStack(i, activeItemStack);
					playerEntity.setStackInHand(Hand.MAIN_HAND, stack);
					break;
				}
			}
			ClancyModUtil.INSTANCE.MC.options.useKey.setPressed(true);
			return;
		} 
		ClancyModUtil.INSTANCE.MC.options.useKey.setPressed(false);
	}

	@Override
	public void onEnable() {
		ClancyModUtil.INSTANCE.getEventManager().add(UpdateListener.class, this);
	}

	@Override
	public void onDisable() {
		ClancyModUtil.INSTANCE.getEventManager().remove(UpdateListener.class, this);
	}

}
