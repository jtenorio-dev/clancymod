package com.clancymod.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.clancymod.events.UpdateListener.UpdateEvent;
import com.clancymod.utils.ClancyModUtil;
import net.minecraft.client.MinecraftClient;

@Mixin(MinecraftClient.class)
public class MixinMinecraftClient {

	@Inject(at = @At("HEAD"), method="tick")
	public void gameTick(CallbackInfo ci) {
		if(ClancyModUtil.INSTANCE.MC.player != null && ClancyModUtil.INSTANCE.MC.world != null)
			ClancyModUtil.INSTANCE.getEventManager().fire(new UpdateEvent());
	}
}
