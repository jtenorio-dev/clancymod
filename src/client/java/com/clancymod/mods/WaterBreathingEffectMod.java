package com.clancymod.mods;

import com.clancymod.events.StatusEffectListener;
import com.clancymod.gui.ClancyModMenu;
import com.clancymod.utils.ClancyModUtil;
import com.clancymod.utils.Mod;

import net.minecraft.entity.effect.StatusEffects;

public class WaterBreathingEffectMod extends Mod
	implements StatusEffectListener
{
	public WaterBreathingEffectMod() {
		this.name = "water_breathing";
	}
	
	@Override
	public void onStatusEffect() {
		ClancyModUtil.INSTANCE.LOGGER.error("On Status Effect Water Effect!");
		ClancyModUtil.INSTANCE.setPlayerAbility(StatusEffects.WATER_BREATHING, ClancyModMenu.water_breathing);
		ClancyModUtil.INSTANCE.getEventManager().remove(StatusEffectListener.class, this);
	}

	@Override
	public void onEnable() {
		ClancyModUtil.INSTANCE.getEventManager().add(StatusEffectListener.class, this);
		ClancyModUtil.INSTANCE.getEventManager().fire(new StatusEffectEvent());
	}

	@Override
	public void onDisable() {
		ClancyModUtil.INSTANCE.getEventManager().add(StatusEffectListener.class, this);
		ClancyModUtil.INSTANCE.getEventManager().fire(new StatusEffectEvent());
		
	}

}
