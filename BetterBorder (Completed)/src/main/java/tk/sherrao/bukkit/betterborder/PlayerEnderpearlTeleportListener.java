package tk.sherrao.bukkit.betterborder;

import org.bukkit.Sound;
import org.bukkit.WorldBorder;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;

import tk.sherrao.bukkit.utils.plugin.SherEventListener;

public class PlayerEnderpearlTeleportListener extends SherEventListener {

	protected String notAllowedMsg;
	protected Sound notAllowedSound;
	
	public PlayerEnderpearlTeleportListener( BetterBorder pl ) {
		super(pl);
	
		this.notAllowedMsg = config.getString( "messages.not-allowed-epearl" );
		this.notAllowedSound = config.getSound( "sounds.not-allowed-epearl" );

	}
	
	@EventHandler( priority = EventPriority.HIGH ) 
	public void onPlayerEnderpearTeleport( PlayerTeleportEvent event ) {
		if( event.getCause() != TeleportCause.ENDER_PEARL )
			return;
		
		Player player = event.getPlayer();
		WorldBorder border = event.getPlayer().getWorld().getWorldBorder();
		double x = event.getTo().getX(), z = event.getTo().getZ(), size = border.getSize() / 2,
				bx1 = border.getCenter().getX() + size, bx2 = border.getCenter().getX() - size,
				bz1 = border.getCenter().getZ() + size, bz2 = border.getCenter().getZ() - size;
		
		if( x > bx1 | x < bx2 || z > bz1 | z < bz2 ) {
			event.setCancelled( true );
			player.sendMessage( notAllowedMsg );
			player.playSound( player.getLocation(), notAllowedSound, 1F, 1F );
			
		}
		
	}
	
	
}
