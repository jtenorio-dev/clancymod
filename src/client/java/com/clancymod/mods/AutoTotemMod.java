package com.clancymod.mods;

import com.clancymod.events.UpdateListener;
import com.clancymod.utils.ClancyModUtil;
import com.clancymod.utils.Mod;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public class AutoTotemMod extends Mod
	implements UpdateListener
{
	public AutoTotemMod() {
		this.name = "auto_totem";
	}

	@Override
	public void onUpdate() {
		PlayerEntity playerEntity = ClancyModUtil.INSTANCE.MC.player;
		if(playerEntity == null) return;
		
		for(int i = 0; i < playerEntity.getInventory().size(); i++) {
			ItemStack stack = playerEntity.getInventory().getStack(i);
			if(stack.getItem() == Items.TOTEM_OF_UNDYING) {
				ItemStack firstSlot = playerEntity.getInventory().getStack(0);
				playerEntity.getInventory().setStack(i, firstSlot);
				playerEntity.getInventory().setStack(0, stack);
				
				playerEntity.setStackInHand(Hand.OFF_HAND, stack);
			}
		}
		ClancyModUtil.INSTANCE.getEventManager().remove(UpdateListener.class, this);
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
