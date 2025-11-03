package com.clancymod.events;

import java.util.ArrayList;

import com.clancymod.event.Event;
import com.clancymod.event.Listener;

public interface StatusEffectListener extends Listener
{
	public void onStatusEffect();
	
	public static class StatusEffectEvent extends Event<StatusEffectListener> {
		public static final StatusEffectEvent INSTANCE = new StatusEffectEvent();

		@Override
		public void fire(ArrayList<StatusEffectListener> listeners) {
			for(StatusEffectListener listener : listeners) {
				listener.onStatusEffect();
			}
			
		}

		@Override
		public Class<StatusEffectListener> getListenerType() {
			return StatusEffectListener.class;
		}
		
	}
}
