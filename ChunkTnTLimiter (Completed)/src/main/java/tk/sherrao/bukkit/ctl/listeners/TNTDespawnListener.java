package tk.sherrao.bukkit.ctl.listeners;

import org.bukkit.Chunk;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.EntityType;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.entity.EntityExplodeEvent;

import tk.sherrao.bukkit.ctl.data.TNTChunkManager;
import tk.sherrao.bukkit.utils.plugin.SherEventListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class TNTDespawnListener extends SherEventListener {
    
    
    public TNTDespawnListener( SherPlugin pl ) {
        super(pl);
    
    }
    
    @EventHandler( priority = EventPriority.HIGH )
    public void onTNTBreak( BlockBreakEvent event ) {
        if ( event.getBlock().getType() != Material.TNT )
            return;
        
        Block tnt = event.getBlock();
        Chunk chunk = tnt.getChunk();
        TNTChunkManager.removeTNT( chunk );
        
    }
    
    @EventHandler( priority = EventPriority.HIGH ) 
    public void onTNTExplode( EntityExplodeEvent event ) {
        if( event.getEntityType() != EntityType.PRIMED_TNT ) 
            return;
        
        Chunk chunk = event.getLocation().getChunk();
        TNTChunkManager.removeTNT( chunk );

    }
    
}