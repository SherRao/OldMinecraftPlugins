package tk.sherrao.bukkit.bettersponge.listeners;

import org.bukkit.Material;
import org.bukkit.WorldBorder;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.BlockPlaceEvent;

import com.massivecraft.factions.listeners.FactionsBlockListener;

import tk.sherrao.bukkit.utils.plugin.SherEventListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class SpongePlaceListener extends SherEventListener {
    
    protected int radius;
    
    public SpongePlaceListener( SherPlugin pl ) {
        super( pl );
        
        this.radius = config.getInt( "radius" );
        
    }
    
    @SuppressWarnings( "deprecation" )
    @EventHandler( priority = EventPriority.HIGHEST )
    public void onBlockPlace( BlockPlaceEvent event ) {
    	if( !FactionsBlockListener.playerCanBuildDestroyBlock( event.getPlayer(), event.getBlock().getLocation(), "build", true ) ) 
    		return;
    	
    	Block block = event.getBlock();
        WorldBorder border = block.getWorld().getWorldBorder();
        double bx = block.getX(), bz = block.getZ(), size = border.getSize() / 2,
				bx1 = border.getCenter().getX() + size, bx2 = border.getCenter().getX() - size,
				bz1 = border.getCenter().getZ() + size, bz2 = border.getCenter().getZ() - size;
		
		if( bx > bx1 | bx < bx2 || bz > bz1 | bz < bz2 )
			return;
		
		else if( block.getType() == Material.SPONGE && block.getData() == 0 ) { 
            for( int x = -radius; x < radius; x++ ) {
                for( int y = -radius; y < radius; y++ ) {
                    for( int z = -radius; z < radius; z++ ) {
                        Block b = block.getRelative( x, y, z );
                        if( b.isLiquid() ) 
                            b.setType( Material.AIR );
                    
                    }
                }
            }
        
            block.setType( Material.SPONGE );
            block.setData( (byte) 0 );
        
		} else
			return;
        
    }
}