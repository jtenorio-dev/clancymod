package com.clancymod.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.clancymod.event.EventManager;
import com.clancymod.events.SavedChangesListener;
import com.clancymod.events.UpdateListener;
import com.clancymod.gui.ClancyModMenu;
import com.clancymod.mods.AutoTotemMod;
import com.clancymod.mods.FlyMod;
//import com.clancymod.mods.XRayMod;
//import com.clancymod.network.PacketSender;

import eu.midnightdust.lib.config.MidnightConfig;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
//import net.fabricmc.fabric.api.client.r;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
//import net.minecraft.client.render.state.WorldRenderState;S
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.registry.entry.RegistryEntry;

public enum ClancyModUtil {
	INSTANCE;
	
	public MinecraftClient MC;
	public EventManager EVENTS;
	public KeyBinding MOD_KEY;
	public String MOD_ID = "clancymod";
	public final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public ModList MODLIST;
	
	public void initialize() {
		MC = MinecraftClient.getInstance();
		EVENTS = new EventManager(this);
		MODLIST = new ModList();
		MOD_KEY = KeyBindingHelper.registerKeyBinding(new KeyBinding("Open Mods", InputUtil.Type.KEYSYM, InputUtil.GLFW_KEY_P, null));
		ClientTickEvents.END_CLIENT_TICK.register(FlyMod::flyMod);
//		ClientTickEvents.END_CLIENT_TICK.register(AutoTotemMod::register);
		
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			if (MOD_KEY.wasPressed()) {
				client.setScreen(MidnightConfig.getScreen(MC.currentScreen, MOD_ID));
			}
		});
		
		MidnightConfig.init(MOD_ID, ClancyModMenu.class);
		EVENTS.add(UpdateListener.class, new SavedChangesListener());
	}
	
	public EventManager getEventManager() {
		return EVENTS;
	}
	
	public void setPlayerAbility(RegistryEntry<StatusEffect> effect, boolean apply) {
		if (!apply && MC.player.hasStatusEffect(effect)) {
			MC.player.removeStatusEffect(effect);
			return;
		}
		
		if(!MC.player.hasStatusEffect(effect) && apply)
			MC.player.addStatusEffect(new StatusEffectInstance(effect, StatusEffectInstance.INFINITE, 2));
	}
}
