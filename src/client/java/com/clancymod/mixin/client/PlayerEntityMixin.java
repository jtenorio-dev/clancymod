package com.clancymod.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.clancymod.mods.AutoTotemMod;
import com.clancymod.utils.ClancyModUtil;

import net.minecraft.entity.LivingEntity;

@Mixin(LivingEntity.class)
public class PlayerEntityMixin {

	@Inject(at = @At("TAIL"), method = "setHealth")
	public void setHealth(float health, CallbackInfo ci) {
		AutoTotemMod.register(ClancyModUtil.INSTANCE.MC.player);
				
	}
	
}
