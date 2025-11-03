package com.clancymod.network;
import com.clancymod.mixin.client.MixinClientConnection;
import com.clancymod.utils.ClancyModUtil;

import net.minecraft.client.MinecraftClient;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.math.Vec3d;

public class PacketSender {

	public static void sendFallPacket(Vec3d pos) {
		MinecraftClient client = ClancyModUtil.INSTANCE.MC;
		
		MixinClientConnection conn = (MixinClientConnection)client.player.networkHandler.getConnection();
		Packet<ServerPlayPacketListener> packet = new PlayerMoveC2SPacket.PositionAndOnGround(pos.getX(), pos.getY(), pos.getZ(), false, false);
		conn.sendIm(packet, null, false);
	}
}
