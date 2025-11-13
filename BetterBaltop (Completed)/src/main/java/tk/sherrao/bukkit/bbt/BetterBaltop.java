package tk.sherrao.bukkit.bbt;

import com.earth2me.essentials.Essentials;

import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class BetterBaltop extends SherPlugin {

	protected Essentials ess;
	protected BalanceUpdater balUpdater;
	
	@Override
	public void onLoad() {
		super.onLoad();
		
	}
	
	@Override
	public void onEnable() {
		super.onEnable();
		if( super.getServer().getPluginManager().getPlugin( "Essentials" ) == null )
			log.severe( "Could not detect Vault installation! Is Essentials installed?", new IllegalStateException() );
		
		ess = (Essentials) super.getServer().getPluginManager().getPlugin( "Essentials" );
		
		balUpdater = new BalanceUpdater( this );
		super.registerCommand( "baltop", new BaltopCommand( this ) );
		super.complete();
		
		
	}
	
	@Override
	public void onDisable() {
		super.onDisable();
		
	}
	
	public Essentials getEss() {
		return ess;
		
	}
	
	public BalanceUpdater getBalanceUpdater() {
		return balUpdater;
		
	}
	
}