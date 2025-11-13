package tk.sherrao.bukkit.xppay;

import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class XpPay extends SherPlugin {

	@Override
	public void onLoad() {
		super.onLoad();
		
	}
	
	@Override
	public void onEnable() {
		super.onEnable();
		super.registerCommand( "xppay", new XpPayCommand( this ) );
		super.complete();
		
	}
	
	@Override
	public void onDisable() {
		super.onDisable();
		
	}
	
}