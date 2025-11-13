package tk.sherrao.bukkit.betterborder;

import tk.sherrao.bukkit.betterborder.commands.BorderCommand;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class BetterBorder extends SherPlugin {

	@Override
	public void onLoad() {
		super.onLoad();
		
	}
	
	@Override
	public void onEnable() {
		super.onEnable();
	
		super.registerEventListener( new PlayerEnderpearlTeleportListener( this ) );
		super.registerCommand( "border", new BorderCommand( this ) );

		super.complete();
		
	}
	
	@Override
	public void onDisable() {
		super.onDisable();
		
	}
	
}