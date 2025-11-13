package tk.sherrao.bukkit.salvageplugin;

import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class SalvagePlugin extends SherPlugin {

	@Override
	public void onEnable() {
		super.onEnable();
		
		super.registerEventListener( new AnvilInteractListener( this ) );
		
		super.complete();
		
	}
	
	@Override
	public void onDisable() {
		super.onDisable();
		
	}
	
	
	
}
