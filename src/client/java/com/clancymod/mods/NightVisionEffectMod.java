package com.clancymod.mods;

import com.clancymod.events.StatusEffectListener;
import com.clancymod.events.UpdateListener;
import com.clancymod.gui.ClancyModMenu;
import com.clancymod.utils.ClancyModUtil;
import com.clancymod.utils.Mod;

import net.minecraft.entity.effect.StatusEffects;

public class NightVisionEffectMod extends Mod
	implements StatusEffectListener, UpdateListener
{
	
	public NightVisionEffectMod() {
		this.name = "night_vision";
	}

	@Override
	public void onStatusEffect() {
		ClancyModUtil.INSTANCE.setPlayerAbility(StatusEffects.NIGHT_VISION, ClancyModMenu.night_vision);
	}

	@Override
	public void onEnable() {
		ClancyModUtil.INSTANCE.getEventManager().add(UpdateListener.class, this);
		ClancyModUtil.INSTANCE.getEventManager().add(StatusEffectListener.class, this);
	}

	@Override
	public void onDisable() {
		ClancyModUtil.INSTANCE.getEventManager().fire(new StatusEffectEvent());
		ClancyModUtil.INSTANCE.getEventManager().remove(UpdateListener.class, this);
		ClancyModUtil.INSTANCE.getEventManager().remove(StatusEffectListener.class, this);
	}

	@Override
	public void onUpdate() {
		ClancyModUtil.INSTANCE.getEventManager().fire(new StatusEffectEvent());
		ClancyModUtil.INSTANCE.getEventManager().remove(UpdateListener.class, this);
	}
	

}
