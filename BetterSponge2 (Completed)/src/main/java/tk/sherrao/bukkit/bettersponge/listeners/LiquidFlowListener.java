package tk.sherrao.bukkit.bettersponge.listeners;

import org.bukkit.Material;
import org.bukkit.WorldBorder;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.BlockFromToEvent;

import tk.sherrao.bukkit.utils.plugin.SherEventListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class LiquidFlowListener extends SherEventListener {
    
    protected int radius;
    
    public LiquidFlowListener( SherPlugin pl ) {
        super(pl);
        
        this.radius = config.getInt( "radius" );
        
    }
    
    @SuppressWarnings( "deprecation" )
    @EventHandler( priority = EventPriority.HIGHEST )
    public void onLiquidFlow( BlockFromToEvent event ) {
        Block block = event.getBlock();
        WorldBorder border = block.getWorld().getWorldBorder();
        double bx = block.getX(), bz = block.getZ(), size = border.getSize() / 2,
				bx1 = border.getCenter().getX() + size, bx2 = border.getCenter().getX() - size,
				bz1 = border.getCenter().getZ() + size, bz2 = border.getCenter().getZ() - size;
		
		if( bx > bx1 | bx < bx2 || bz > bz1 | bz < bz2 )
			return;

		else if( block.isLiquid() ) {
            for( int x = -radius; x < radius; x++ ) {
                for( int y = -radius; y < radius; y++ ) {
                    for( int z = -radius; z < radius; z++ ) {
                        Block b = block.getRelative( x, y, z );
                        if( b.getType() == Material.SPONGE && b.getData() == 0 )
                            event.setCancelled( true );
                            
                    }
                }
            }
        
		} else
			return;
        
    }
    
}