package com.clancymod.mods;

import com.clancymod.events.UpdateListener;
import com.clancymod.utils.ClancyModUtil;
import com.clancymod.utils.Mod;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public class AutoFishMod extends Mod
	implements UpdateListener
{
	public static int tick_counts = -1;
	
	public AutoFishMod() {
		this.name = "auto_fish";
	}

	@Override
	public void onUpdate() {
		if(ClancyModUtil.INSTANCE.MC.player == null) return;
//		ClancyModUtil.INSTANCE.LOGGER.error("Updating from fishing mod.");
		MinecraftClient client = ClancyModUtil.INSTANCE.MC;
		
		ItemStack heldItem = client.player.getMainHandStack();
		if(heldItem.getItem() != Items.FISHING_ROD) return;
		
		if (tick_counts > 0) {
			--tick_counts;
		}	
		
		if(tick_counts == 0) {
			client.interactionManager.interactItem(client.player, Hand.MAIN_HAND);
			tick_counts = -1;
		}
//		ClancyModUtil.INSTANCE.LOGGER.error("Exiting from fishing mod.");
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
