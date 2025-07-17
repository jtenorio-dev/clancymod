package com.clancymod.events;

import java.lang.reflect.Field;

import com.clancymod.gui.ClancyModMenu;
import com.clancymod.utils.ClancyModUtil;
import com.clancymod.utils.Mod;

public class SavedChangesListener 
	implements UpdateListener
{

	@Override
	public void onUpdate() {
		try 
		{
			for(Field field: ClancyModMenu.class.getDeclaredFields())
			{
				String modName = field.getName().toString();
				if(ClancyModUtil.INSTANCE.MODLIST.hasMod(modName) && field.getType() == boolean.class) {
					Mod mod = ClancyModUtil.INSTANCE.MODLIST.getModByName(modName);
					boolean value = (boolean)field.get(null);
					mod.setStatus(value);
					
				}
			}
		} catch (Exception e)
		{
			ClancyModUtil.INSTANCE.LOGGER.error(e.getMessage());
		}
	}

}
