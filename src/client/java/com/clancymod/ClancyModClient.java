package com.clancymod;

import net.fabricmc.api.ClientModInitializer;
import com.clancymod.utils.ClancyModUtil;

public class ClancyModClient implements ClientModInitializer {
	
	@Override
	public void onInitializeClient() {
		ClancyModUtil.INSTANCE.initialize();
		
	}
}