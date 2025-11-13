package tk.sherrao.bukkit.startwl;

import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class StartupWhitelist extends SherPlugin {

	protected long toggleWhitelistMillis;
	protected String toggleWhitelistMsg;
	protected Sound toggleWhitelistSound;
	
	@Override
	public void onLoad() {
		super.onLoad();
		
	}
	
	@Override
	public void onEnable() {
		super.onEnable();

		this.toggleWhitelistMillis = config.getInt( "allow-whitelist-after" ) * 20L;
		this.toggleWhitelistMsg = config.getString( "whitelist-toggled-msg" );
		this.toggleWhitelistSound = config.getSound( "whitelist-toggled-sound" );
		
		Bukkit.setWhitelist( true );
		Bukkit.getScheduler().scheduleSyncDelayedTask( this, () -> { 
			Bukkit.setWhitelist( false ); 
			if( !toggleWhitelistMsg.equals( "null" ) )
				Bukkit.broadcastMessage( toggleWhitelistMsg );
			
			if( toggleWhitelistSound != null )
				for( Player player : Bukkit.getOnlinePlayers()  )
					player.playSound( player.getLocation(), toggleWhitelistSound, 1F, 1F );
					
		}, toggleWhitelistMillis );
		
		super.complete();
		
	}
	
	@Override
	public void onDisable() {
		super.onDisable();
		
	}
	
}