package com.clancymod.mods;

import com.clancymod.events.UpdateListener;
import com.clancymod.utils.ClancyModUtil;
import com.clancymod.utils.Mod;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;

public class GravityMod extends Mod
	implements UpdateListener
{
	
	public GravityMod() {
		this.name = "fall_damage";
	}

	@Override
	public void onUpdate() {
		ClientPlayerEntity playerEntity = ClancyModUtil.INSTANCE.MC.player;
		if(!playerEntity.getAbilities().flying && !playerEntity.isOnGround()) {
			ClancyModUtil.INSTANCE.LOGGER.warn("Not on the ground!");
			playerEntity.networkHandler
				.getConnection()
				.send((Packet<ServerPlayPacketListener>) new PlayerMoveC2SPacket.PositionAndOnGround(
						playerEntity.getX(),
						playerEntity.getY(),
						playerEntity.getZ(),
						true,
						false
				));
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
