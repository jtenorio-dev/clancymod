package com.clancymod.mods;

import com.clancymod.events.UpdateListener;
import com.clancymod.utils.ClancyModUtil;
import com.clancymod.utils.Mod;

import net.minecraft.component.ComponentMap;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public class AutoEatMod extends Mod
	implements UpdateListener
{
	public static int consumeTicks = -1;
	public AutoEatMod() {
		this.name = "auto_eat";
	}

	@Override
	public void onUpdate() {
		PlayerEntity playerEntity = ClancyModUtil.INSTANCE.MC.player;
		if(playerEntity == null) return;
		
		if(--consumeTicks > 0)
			return;
		
		ItemStack activeItemStack = playerEntity.getStackInHand(Hand.MAIN_HAND);
		Item activeItem = activeItemStack.getItem();
		ComponentMap componentMap = activeItem.getComponents();
		
		if(activeItem == Items.WOODEN_SWORD ||
				activeItem == Items.STONE_SWORD ||
				activeItem == Items.NETHERITE_SWORD ||
				activeItem == Items.IRON_SWORD ||
				activeItem == Items.GOLDEN_SWORD ||
				activeItem == Items.DIAMOND_SWORD)
			return;
		
		
		// Check if the player is hunger then check if the player is holding a food.
		if(playerEntity.getHungerManager().isNotFull() || !componentMap.contains(DataComponentTypes.FOOD)) {
			
			// Check the inventory for food
			ItemStack stack;
			for(int i = 0; i < playerEntity.getInventory().size(); i++) {
				stack = playerEntity.getInventory().getStack(i);
				Item item = stack.getItem();
				componentMap = item.getComponents();
		
				if(componentMap.contains(DataComponentTypes.FOOD)) {
					consumeTicks = stack.getMaxUseTime(playerEntity);
					playerEntity.getInventory().setStack(i, activeItemStack);
					playerEntity.setStackInHand(Hand.MAIN_HAND, stack);
					break;
				}
			}
			ClancyModUtil.INSTANCE.MC.options.useKey.setPressed(true);
		} else if (playerEntity.getHungerManager().isNotFull() && componentMap.contains(DataComponentTypes.FOOD)) {
			consumeTicks = activeItem.getDefaultStack().getMaxUseTime(playerEntity);
			ClancyModUtil.INSTANCE.MC.options.useKey.setPressed(true);
		} else {
			ClancyModUtil.INSTANCE.MC.options.useKey.setPressed(false);
		}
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
