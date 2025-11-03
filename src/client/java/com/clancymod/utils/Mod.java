package com.clancymod.utils;

import com.clancymod.event.EventManager;

public abstract class Mod {
	protected String name;
	protected boolean status = false;
	public abstract void onEnable();
	public abstract void onDisable();
	protected EventManager EVENTS;
	
	public Mod() {
		 EVENTS = ClancyModUtil.INSTANCE.getEventManager();
	}
	
	public String getName() {
		return name;
	}
	
	public boolean getStatus() {
		return status;
	}
	
	public void setStatus(boolean status) {
		if(this.status != status) {
			this.status = status;
			
			if(status)
				this.onEnable();
			else 
				this.onDisable();
		}
	}
}
