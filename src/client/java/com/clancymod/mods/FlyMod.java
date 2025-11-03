package com.clancymod.mods;

import com.clancymod.gui.ClancyModMenu;
import com.clancymod.network.PacketSender;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

public class FlyMod {
	public static int ticks = 0;
	public static double oldY = 0.0D;
	
	public static void flyMod(MinecraftClient client) {
		ClientPlayerEntity playerEntity = client.player;
		if(playerEntity == null) return;
		
		if(playerEntity.getAbilities().allowFlying != ClancyModMenu.fly) {
			playerEntity.getAbilities().allowFlying = ClancyModMenu.fly;
		}
		
		if(playerEntity.getY() >= oldY - 0.0533D)
			++ticks;
		
		oldY = playerEntity.getY();
		if(playerEntity.getAbilities().flying && ticks > ClancyModMenu.fly_ticks && ClancyModMenu.fly) {
			PacketSender.sendFallPacket(playerEntity.getEntityPos().subtract(0, 0.0533D, 0));
			ticks = 0;
		}
	}
}
