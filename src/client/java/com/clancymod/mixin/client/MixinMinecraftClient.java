package com.clancymod.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.clancymod.events.UpdateListener.UpdateEvent;
import com.clancymod.gui.ClancyModMenu;
import com.clancymod.utils.ClancyModUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.player.PlayerEntity;

@Mixin(MinecraftClient.class)
public abstract class MixinMinecraftClient {

	@Inject(at = @At("HEAD"), method="tick")
	public void gameTick(CallbackInfo ci) {
		if(ClancyModUtil.INSTANCE.MC.player != null && ClancyModUtil.INSTANCE.MC.world != null)
			ClancyModUtil.INSTANCE.getEventManager().fire(new UpdateEvent());
	}
	
	@Inject(at = @At("HEAD"), method="hasOutline", cancellable=true)
	private void outlineEntities(Entity entity, CallbackInfoReturnable<Boolean> ci) 
	{
		if(ClancyModUtil.INSTANCE.MC.player != null &&
				ClancyModUtil.INSTANCE.MC.world != null &&
				entity != ClancyModUtil.INSTANCE.MC.player &&
				ClancyModMenu.entity_tracer &&
				entity instanceof Monster) {
			PlayerEntity player = ClancyModUtil.INSTANCE.MC.player;
			double maxDist = ClancyModMenu.scan_distance;
			double sqrtDist = entity.squaredDistanceTo(player);
			if(sqrtDist > maxDist * maxDist) ci.setReturnValue(false);
			ci.setReturnValue(true);
		}
	}
}
