package tk.sherrao.bukkit.bettersponge.listeners;

import com.massivecraft.factions.listeners.FactionsBlockListener;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.BlockBreakEvent;

import tk.sherrao.bukkit.utils.plugin.SherEventListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class SpongeBreakListenerNew extends SherEventListener {

    protected int radius;
    
    public SpongeBreakListenerNew( SherPlugin pl ) {
        super( pl );
    
        this.radius = config.getInt( "radius" );

    }
    
    @SuppressWarnings( { "deprecation" } )
    @EventHandler( priority = EventPriority.HIGHEST )
    public void onBlockBreak( BlockBreakEvent event ) {
        Block block = event.getBlock();
        if( !FactionsBlockListener.playerCanBuildDestroyBlock( event.getPlayer(), event.getBlock().getLocation(), "destroy", true ) ) {
        	if( block.getType() == Material.SPONGE && block.getData() == 0 ) { 
        		for( int x = -radius - 1; x < radius + 1; x++ ) {
        			for( int y = -radius - 1; y < radius + 1; y++ ) {
        				for( int z = -radius - 1; z < radius + 1; z++ ) {
        					Block b = block.getRelative( x, y, z );
        					if( b.isLiquid() ) {
        						b.setType( b.getType() );
        						b.setData( b.getData() );
                            
        					} else
        						continue;
        				}
                    }
                }
            }
        }
    }
    
}