package com.clancymod.utils;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import com.clancymod.event.EventManager;
import com.clancymod.events.UpdateListener;
import com.clancymod.gui.ClancyModMenu;
import com.clancymod.mods.AutoEatMod;
import com.clancymod.mods.AutoFishMod;
import com.clancymod.mods.AutoTotemMod;
import com.clancymod.mods.FireResistanceEffectMod;
//import com.clancymod.mods.FlyMod;
import com.clancymod.mods.GravityMod;
import com.clancymod.mods.NightVisionEffectMod;
import com.clancymod.mods.WaterBreathingEffectMod;

import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;

public class ModList 
	implements UpdateListener
{
	private final EventManager eventManager;
	private final HashMap<String, Mod> modList = new HashMap<String, Mod>();
//	public final FlyMod fly = new FlyMod();
	public final AutoFishMod auto_fish = new AutoFishMod();
	public final NightVisionEffectMod night_vision = new NightVisionEffectMod();
	public final FireResistanceEffectMod fire_resistance = new FireResistanceEffectMod();
	public final WaterBreathingEffectMod water_breathing = new WaterBreathingEffectMod();
	public final GravityMod fall_damage = new GravityMod();
	public final AutoEatMod auto_eat = new AutoEatMod();
	public final AutoTotemMod auto_totem = new AutoTotemMod();
	
	public ModList() {
		try
		{
			eventManager = ClancyModUtil.INSTANCE.getEventManager();
			List<String> fieldList = new ArrayList<String>();
			for(Field field: ClancyModMenu.class.getDeclaredFields())
				fieldList.add(field.getName().toString());
			
			for(Field field: ModList.class.getFields()) {
				if(fieldList.contains(field.getName().toString())) {
					Mod mod = (Mod)field.get(this);
					modList.put(mod.getName(),mod);
				}
			}
			
		} catch (Exception e)
		{
			String message = "Initializing Mods";
			CrashReport report = CrashReport.create(e, message);
			throw new CrashException(report);
		}
	}
	
	public Mod getModByName(String name) {
		return modList.get(name);
	}
	
	public boolean hasMod(String name) {
		return modList.containsKey(name);
	}

	@Override
	public void onUpdate() {
		

		eventManager.remove(UpdateListener.class, this);
	} 
	
}
