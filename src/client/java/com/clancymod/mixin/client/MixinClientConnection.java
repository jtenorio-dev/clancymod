package com.clancymod.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import io.netty.channel.ChannelFutureListener;
import net.minecraft.network.ClientConnection;
//import net.minecraft.network.PacketCallbacks;
import net.minecraft.network.packet.Packet;

@Mixin(ClientConnection.class)
public interface MixinClientConnection {
	
	@Invoker("sendImmediately")
	public void sendIm(Packet<?> packet, ChannelFutureListener channelFutureListener, boolean flus);
}
