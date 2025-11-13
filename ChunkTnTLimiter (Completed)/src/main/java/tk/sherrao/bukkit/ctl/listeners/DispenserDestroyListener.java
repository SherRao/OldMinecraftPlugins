package tk.sherrao.bukkit.ctl.listeners;

import org.bukkit.Chunk;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.BlockBreakEvent;

import tk.sherrao.bukkit.ctl.data.DispenserChunkManager;
import tk.sherrao.bukkit.utils.plugin.SherEventListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class DispenserDestroyListener extends SherEventListener {
    
    public DispenserDestroyListener( SherPlugin pl ) {
        super(pl);
    
    }
    
    @EventHandler( priority = EventPriority.HIGH )
    public void onDispenserDestroyListenerBreak( BlockBreakEvent event ) {
        if ( event.getBlock().getType() != Material.DISPENSER )
            return;
        
        Block dispenser = event.getBlock();
        Chunk chunk = dispenser.getChunk();
        DispenserChunkManager.removeDispenser( chunk );
        
    }
    
}