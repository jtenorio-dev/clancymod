package com.clancymod.mods;

import com.clancymod.events.StatusEffectListener;
import com.clancymod.events.UpdateListener;
import com.clancymod.gui.ClancyModMenu;
import com.clancymod.utils.ClancyModUtil;
import com.clancymod.utils.Mod;

import net.minecraft.entity.effect.StatusEffects;

public class FireResistanceEffectMod extends Mod
	implements StatusEffectListener, UpdateListener
{
	
	public FireResistanceEffectMod() {
		this.name = "fire_resistance";
	}

	@Override
	public void onStatusEffect() {
		ClancyModUtil.INSTANCE.setPlayerAbility(StatusEffects.FIRE_RESISTANCE, ClancyModMenu.fire_resistance);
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
