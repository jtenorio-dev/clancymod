package com.clancymod;

import net.fabricmc.api.ClientModInitializer;
import com.clancymod.utils.ClancyModUtil;

public class ClancymodClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ClancyModUtil.INSTANCE.initialize();
	}
}