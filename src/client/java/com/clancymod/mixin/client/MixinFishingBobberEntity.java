package com.clancymod.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.clancymod.gui.ClancyModMenu;
import com.clancymod.mods.AutoFishMod;
import com.clancymod.utils.ClancyModUtil;
import org.spongepowered.asm.mixin.injection.At;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.projectile.FishingBobberEntity;
import net.minecraft.util.Hand;

@Mixin(FishingBobberEntity.class)
public class MixinFishingBobberEntity {
	@Shadow private boolean caughtFish;
	
    @Inject(at = @At("TAIL"), method = "onTrackedDataSet")
    public void onTrackedDataSet(CallbackInfo ci) {
        if (caughtFish && ClancyModMenu.auto_fish) {
        	MinecraftClient client = ClancyModUtil.INSTANCE.MC;
        	AutoFishMod.tick_counts = ClancyModMenu.recast_rod_ticks;
            client.interactionManager.interactItem(client.player, Hand.MAIN_HAND);
        }
    }
}
