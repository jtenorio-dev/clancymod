package com.clancymod.mods;

import com.clancymod.events.UpdateListener;
import com.clancymod.utils.ClancyModUtil;
import com.clancymod.utils.Mod;

public class AutoEatMod extends Mod
	implements UpdateListener
{

	@Override
	public void onUpdate() {
		
		
	}

	@Override
	public void onEnable() {
		ClancyModUtil.INSTANCE.getEventManager().add(UpdateListener.class, this);
	}

	@Override
	public void onDisable() {
		ClancyModUtil.INSTANCE.getEventManager().remove(UpdateListener.class, this);
	}

}
