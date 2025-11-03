package com.clancymod.gui;

import eu.midnightdust.lib.config.MidnightConfig;

public class ClancyModMenu extends MidnightConfig {
	
	private static final String MODS_CATEGORY = "mods";
	private static final String MOD_SETTINGS_CATEGORY = "mod_settings";
	private static final String XRAY_BLOCKS_CATEGORY = "xray_blocks";
	private static final String XRAY_BLOCKS_COLOR = "xray_blocks_colors";
	
	
	@Entry(category=MODS_CATEGORY) public static boolean fly = false;
	@Entry(category=MODS_CATEGORY) public static boolean auto_fish = false;
	@Entry(category=MODS_CATEGORY) public static boolean xray = false;
	@Entry(category=MODS_CATEGORY) public static boolean auto_totem = false;
	@Entry(category=MODS_CATEGORY) public static boolean auto_eat = false;
	@Entry(category=MODS_CATEGORY) public static boolean fall_damage = false;
	@Entry(category=MODS_CATEGORY) public static boolean fire_resistance = false;
	@Entry(category=MODS_CATEGORY) public static boolean night_vision = false;
	@Entry(category=MODS_CATEGORY) public static boolean water_breathing = false;
	@Entry(category=MODS_CATEGORY) public static boolean entity_tracer = false; 
	
	@Entry(category=MOD_SETTINGS_CATEGORY, isSlider = true, min=2, max=10) public static int fly_ticks = 3;
	@Entry(category=MOD_SETTINGS_CATEGORY, isSlider = true, min=0, max=100) public static int recast_rod_ticks = 20;
	@Entry(category=MOD_SETTINGS_CATEGORY, isSlider = true, min=0, max=100) public static int scan_radius = 16;
	@Entry(category=MOD_SETTINGS_CATEGORY, isSlider = true, min=0d, max=100d) public static double scan_distance = 64.0d;
	
	
	@Entry(category=XRAY_BLOCKS_CATEGORY, name = "Diamond Ore") public static boolean diamond_ore = false;
	@Entry(category=XRAY_BLOCKS_CATEGORY, name = "Deepslate Diamond Ore") public static boolean deepslate_diamond_ore = false;
	@Entry(category=XRAY_BLOCKS_CATEGORY, name = "Gold Ore") public static boolean gold_ore = false;
	@Entry(category=XRAY_BLOCKS_CATEGORY, name = "Nether Gold Ore") public static boolean nether_gold_ore = false;
	@Entry(category=XRAY_BLOCKS_CATEGORY, name = "Deepslate Gold Ore") public static boolean deepslate_gold_ore = false;
	@Entry(category=XRAY_BLOCKS_CATEGORY, name = "Iron Ore") public static boolean iron_ore = false;
	@Entry(category=XRAY_BLOCKS_CATEGORY, name = "Deepslate Iron Ore") public static boolean deepslate_iron_ore = false;
	@Entry(category=XRAY_BLOCKS_CATEGORY, name = "Redstone Ore") public static boolean redstone_ore = false;
	@Entry(category=XRAY_BLOCKS_CATEGORY, name = "Deepslate Redstone Ore") public static boolean deepslate_redstone_ore = false;
	@Entry(category=XRAY_BLOCKS_CATEGORY, name = "Coal Ore") public static boolean coal_ore = false;
	@Entry(category=XRAY_BLOCKS_CATEGORY, name = "Deepslate Coal Ore") public static boolean deepslate_coal_ore = false;
	@Entry(category=XRAY_BLOCKS_CATEGORY, name = "Lapis Lazuli Ore") public static boolean lapis_ore = false;
	@Entry(category=XRAY_BLOCKS_CATEGORY, name = "Deepslate Lapis Lazuli Ore") public static boolean deepslate_lapis_ore = false;
	@Entry(category=XRAY_BLOCKS_CATEGORY, name = "Emerald Ore") public static boolean emerald_ore = false;
	@Entry(category=XRAY_BLOCKS_CATEGORY, name = "Deepslate Emerald Ore") public static boolean deepslate_emerald_ore = false;
	@Entry(category=XRAY_BLOCKS_CATEGORY, name = "Chest") public static boolean chest = false;
	
}
