package tk.sherrao.bukkit.bpl;

import java.util.List;

import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.entity.EntityChangeBlockEvent;

import tk.sherrao.bukkit.utils.plugin.SherEventListener;

public class FallingBlockToBlockListener extends SherEventListener {

	protected List<Integer> blockedYPlacement;
	
	public FallingBlockToBlockListener( BlockPlacementLimiter pl ) {
		super(pl);
		
		this.blockedYPlacement = pl.getBlockedYLocations();
		
	}

	@EventHandler( priority = EventPriority.HIGHEST )
	public void onBlockCreate( EntityChangeBlockEvent event ) {
		Block block = event.getBlock();
		if( blockedYPlacement.contains( block.getLocation().getBlockY() ) )
			event.setCancelled( true );
		
		else
			return;
			
	}
	
}