package tk.sherrao.bukkit.harvesthoe;

import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class HarvestHoe extends SherPlugin {

	@Override
	public void onEnable() {
		super.onEnable();
		
		super.registerEventListener( new HarvestHoeUseListener( this ) );
		
		super.complete();
		
	}
	
	@Override
	public void onDisable() {
		super.onDisable();
		
	}
	
}
