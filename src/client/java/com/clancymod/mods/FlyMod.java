package com.clancymod.mods;

import com.clancymod.events.UpdateListener;
import com.clancymod.gui.ClancyModMenu;
import com.clancymod.network.PacketSender;
import com.clancymod.utils.ClancyModUtil;
import com.clancymod.utils.Mod;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

public class FlyMod extends Mod
	implements UpdateListener
{
	public static int ticks = 0;
	public static double oldY = 0.0D;
	
	
	public FlyMod() {
		this.name = "fly";
	}
	
	public static void flyMod(MinecraftClient client) {
		ClientPlayerEntity playerEntity = client.player;
		if(playerEntity == null) return;
		
		if(playerEntity.getAbilities().allowFlying != ClancyModMenu.fly) {
			playerEntity.getAbilities().allowFlying = ClancyModMenu.fly;
		}
		
		if(playerEntity.getY() >= oldY - 0.0433D)
			++ticks;
		
		oldY = playerEntity.getY();
		if(playerEntity.getAbilities().flying && ticks > ClancyModMenu.fly_ticks && ClancyModMenu.fly) {
			PacketSender.sendFallPacket(playerEntity.getPos().subtract(0, 0.0433D, 0));
			ticks = 0;
		}
	}

	@Override
	public void onUpdate() {
		ClientPlayerEntity playerEntity = ClancyModUtil.INSTANCE.MC.player;
		if(playerEntity == null) return;
		
		if(playerEntity.getY() >= oldY - 0.0433D)
			++ticks;
		
		oldY = playerEntity.getY();
		if(playerEntity.getAbilities().flying && ticks > ClancyModMenu.fly_ticks && ClancyModMenu.fly) {
			PacketSender.sendFallPacket(playerEntity.getPos().subtract(0, 0.0433D, 0));
			ticks = 0;
		}
		
		
	}

	@Override
	public void onEnable() {
		ClancyModUtil.INSTANCE.MC.player.getAbilities().allowFlying = ClancyModMenu.fly;
		ClancyModUtil.INSTANCE.getEventManager().add(UpdateListener.class, this);
		
	}

	@Override
	public void onDisable() {
		ClancyModUtil.INSTANCE.MC.player.getAbilities().allowFlying = ClancyModMenu.fly;
		ClancyModUtil.INSTANCE.getEventManager().remove(UpdateListener.class, this);
	}
}
