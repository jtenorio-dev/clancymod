package com.clancymod.event;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;
import com.clancymod.utils.ClancyModUtil;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;

public final class EventManager {
	private final ClancyModUtil UTIL;
	private final HashMap<Class<? extends Listener>, ArrayList<? extends Listener>> listenerMap =
			new HashMap<Class<? extends Listener>, ArrayList<? extends Listener>>();
	
	public EventManager(ClancyModUtil util) {
		UTIL = util;
	}
	
	public <L extends Listener, E extends Event<L>> void fire(E event)
	{
		EventManager eventManager = UTIL.getEventManager();
		if(eventManager == null)
			return;
		
		eventManager.fireImpl(event);
//		ClancyModUtil.INSTANCE.LOGGER.error("fired event manager");
	}
	
	private <L extends Listener, E extends Event<L>> void fireImpl(E event)
	{	
		try
		{
			Class<L> type = event.getListenerType();
			@SuppressWarnings("unchecked")
			ArrayList<L> listeners = (ArrayList<L>)listenerMap.get(type);
			
			if(listeners == null || listeners.isEmpty())
				return;
				
			ArrayList<L> listeners2 = new ArrayList<>(listeners);
//			ClancyModUtil.INSTANCE.LOGGER.error(listeners2.toString());
			
			listeners2.removeIf(Objects::isNull);
			
			event.fire(listeners2);
			
		}catch(Throwable e)
		{
			e.printStackTrace();
			
			CrashReport report = CrashReport.create(e, "Firing Wurst event");
			CrashReportSection section = report.addElement("Affected event");
			section.add("Event class", () -> event.getClass().getName());
			
			throw new CrashException(report);
		}
	}
	
	public <L extends Listener> void add(Class<L> type, L listener)
	{
		try
		{
			@SuppressWarnings("unchecked")
			ArrayList<L> listeners = (ArrayList<L>)listenerMap.get(type);
			
			if(listeners == null)
			{
				listeners = new ArrayList<>(Arrays.asList(listener));
				listenerMap.put(type, listeners);
				return;
			} else {
				if(listeners.contains(listener)) {
//					ClancyModUtil.INSTANCE.LOGGER.error("Contains!");
					return;
				}
			}
			
			listeners.add(listener);
			
		}catch(Throwable e)
		{
			e.printStackTrace();
			
			CrashReport report =
				CrashReport.create(e, "Adding Wurst event listener");
			CrashReportSection section = report.addElement("Affected listener");
			section.add("Listener type", () -> type.getName());
			section.add("Listener class", () -> listener.getClass().getName());
			
			throw new CrashException(report);
		}
//		ClancyModUtil.INSTANCE.LOGGER.error("add event manager");
	}
	
	public <L extends Listener> void remove(Class<L> type, L listener)
	{
		try
		{
			@SuppressWarnings("unchecked")
			ArrayList<L> listeners = (ArrayList<L>)listenerMap.get(type);
			
			if(listeners != null)
				listeners.remove(listener);
			
		}catch(Throwable e)
		{
			e.printStackTrace();
			
			CrashReport report =
				CrashReport.create(e, "Removing Wurst event listener");
			CrashReportSection section = report.addElement("Affected listener");
			section.add("Listener type", () -> type.getName());
			section.add("Listener class", () -> listener.getClass().getName());
			
			throw new CrashException(report);
		}
	}
}
