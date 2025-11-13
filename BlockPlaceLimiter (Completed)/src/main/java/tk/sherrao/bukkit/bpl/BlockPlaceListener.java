package tk.sherrao.bukkit.bpl;

import java.util.List;

import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.BlockPlaceEvent;

import tk.sherrao.bukkit.utils.plugin.SherEventListener;

public class BlockPlaceListener extends SherEventListener {
	
	protected List<Integer> yLimit;
	protected String placementNotAllowedMsg;
	protected Sound placementNotAllowedSound;
	
	public BlockPlaceListener( BlockPlacementLimiter pl ) {
		super(pl);
		
		this.yLimit = pl.getBlockedYLocations();
		this.placementNotAllowedMsg = config.getString( "block-placement-not-allowed-msg" ).replace( "[coordinate]", String.valueOf( yLimit ) );
		this.placementNotAllowedSound = config.getSound( "block-placement-not-allowed-sound" );
		
	}
	
	@EventHandler( priority = EventPriority.HIGH )
	public void onBlockPlace( BlockPlaceEvent event ) {
		Block block = event.getBlock();
		if( block.getType() == Material.WATER || block.getType() == Material.LAVA || block.getType() == Material.STATIONARY_WATER || block.getType() == Material.STATIONARY_LAVA )
			return;
		
		Player player = event.getPlayer();
		if( yLimit.contains( block.getLocation().getBlockY() ) ) {
			player.sendMessage( placementNotAllowedMsg );
			player.playSound( player.getLocation(), placementNotAllowedSound, 1F, 1F );
			event.setCancelled( true );
			
		} else 
			return;
		
	}
	
}