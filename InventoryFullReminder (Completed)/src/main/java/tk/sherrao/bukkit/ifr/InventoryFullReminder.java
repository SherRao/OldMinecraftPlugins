package tk.sherrao.bukkit.ifr;

import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class InventoryFullReminder extends SherPlugin {

	@Override
	public void onLoad() {
		super.onLoad();
		
	}
	
	@Override
	public void onEnable() {
		super.onEnable();
		super.registerAsyncRepeatingTask( new PlayerItemPickListener( this ), 1, 1 );
		super.complete();
		
	}
	
	@Override
	public void onDisable() {
		super.onDisable();
		
	}
	
}
