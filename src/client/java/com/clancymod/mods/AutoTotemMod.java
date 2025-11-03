package com.clancymod.mods;

import net.minecraft.item.Items;
import net.minecraft.util.Hand;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;

public class AutoTotemMod
{
	private PlayerEntity playerEntity;
	
	public AutoTotemMod(PlayerEntity player) {
		this.playerEntity = player;
	}
	
	public static void register(PlayerEntity playerEntity) {
		if (playerEntity == null) return;
		
		if(playerEntity.getHealth() >= 2) return;
		
		AutoTotemMod mod = new AutoTotemMod(playerEntity);
		
		if(!mod.hasTotem()) return;
		
		mod.useTotem();
	}
	
	public boolean hasTotem() {
		boolean hasTotem = false;
		for(int i = 0; i < this.playerEntity.getInventory().size(); i++) {
			ItemStack stack = this.playerEntity.getInventory().getStack(i);
			if(stack.getItem() == Items.TOTEM_OF_UNDYING) {
				hasTotem = true;
				break;
			}
		}
		return hasTotem;
	}
	
	public void useTotem() {
		ItemStack offHandItem = this.playerEntity.getStackInHand(Hand.OFF_HAND);
		
		for(int i = 0; i < this.playerEntity.getInventory().size(); i++) {
			ItemStack stack = this.playerEntity.getInventory().getStack(i);
			if(stack.getItem() == Items.TOTEM_OF_UNDYING) {
				if(offHandItem != null) {
					this.playerEntity.getInventory().setStack(i, offHandItem);
				}
				this.playerEntity.setStackInHand(Hand.OFF_HAND, stack);
				break;
			}
		}
	}
}
