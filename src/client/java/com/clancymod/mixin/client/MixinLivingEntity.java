package com.clancymod.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Redirect;

import com.clancymod.utils.ClancyModUtil;

import org.spongepowered.asm.mixin.injection.At;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.entity.player.PlayerEntity;

@Mixin(LivingEntity.class)
public class MixinLivingEntity {

	@Redirect(method="baseTick", at = @At(value="INVOKE", target = "Lnet/minecraft/entity/LivingEntity;setAir(I)V"))
	private void handleAirUpdate(LivingEntity entity, int air) {
		if(ClancyModUtil.INSTANCE.MC.player != null && ClancyModUtil.INSTANCE.MC.world != null) {
			PlayerEntity playerEntity = ClancyModUtil.INSTANCE.MC.player;
			if(StatusEffectUtil.hasWaterBreathing(playerEntity)) {
				ClancyModUtil.INSTANCE.MC.player.setAir(ClancyModUtil.INSTANCE.MC.player.getMaxAir());
				return;
			}
		}
		if(entity != null)
			entity.setAir(air);	
	}
	
	
}
