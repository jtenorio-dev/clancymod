package com.clancymod.gui;

import eu.midnightdust.lib.config.MidnightConfig;

public class ClancyModMenu extends MidnightConfig {
	
	@Entry(category="mods") public static boolean fly = false;
	@Entry(category="mods") public static boolean auto_fish = false;
	@Entry(category="mods") public static boolean xray = false;
	@Entry(category="mods") public static boolean auto_totem = false;
	@Entry(category="mods") public static boolean auto_eat = false;
	@Entry(category="mods") public static boolean fall_damage = false;
	@Entry(category="mods") public static boolean fire_resistance = false;
	@Entry(category="mods") public static boolean night_vision = false;
	@Entry(category="mods") public static boolean water_breathing = false;
	@Entry(category="mods") public static boolean entity_tracer = false; 
	
	@Entry(category="mod_settings", isSlider = true, min=2, max=10) public static int fly_ticks = 3;
	@Entry(category="mod_settings", isSlider = true, min=0, max=100) public static int recast_rod_ticks = 20;
	@Entry(category="mod_settings", isSlider = true, min=0, max=100) public static int scan_radius = 16;
	@Entry(category="mod_settings", isSlider = true, min=0d, max=100d) public static double scan_distance = 64.0d;
//	@Entry(category="mod_settings", name="XRay Blocks") public static List<String> xrayBlocks = Lists.newArrayList();

}
