package tk.sherrao.bukkit.ctl.listeners;

import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.BlockPlaceEvent;

import tk.sherrao.bukkit.ctl.data.DispenserChunkManager;
import tk.sherrao.bukkit.utils.plugin.SherEventListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class DispenserPlaceListener extends SherEventListener {
    
    /** Intrinsic Lock */
    private class Lock {  }
    private final Object lock = new Lock();
    
    protected boolean warnPlayer;
    protected String warnPlayerMsg;
    protected Sound warnPlayerSound;
    
    protected boolean warnOp;
    protected String warnOpMsg;
    protected Sound warnOpSound;
    
    public DispenserPlaceListener( SherPlugin pl ) {
        super(pl);
        
        this.warnPlayer = config.getBoolean( "dispenser-warning.player.warn" );
        this.warnPlayerMsg = config.getString( "dispenser-warning.player.message" );
        this.warnPlayerSound = config.getSound( "dispenser-warning.player.sound" );
        
        this.warnOp = config.getBoolean( "dispenser-warning.op.warn" );
        this.warnOpMsg = config.getString( "dispenser-warning.op.message" );
        this.warnOpSound = config.getSound( "dispenser-warning.op.sound" );
        
    }
    
    private void warnOp( Location loc, Chunk chunk, Player source ) {
        String formatted = warnOpMsg.replace( "[x]", String.valueOf( loc.getX() ) )
                .replace( "[y]", String.valueOf( loc.getY() ) )
                .replace( "[z]", String.valueOf( loc.getZ() ) )
                .replace( "[executor]", source == null ? "N/A (Dispenser?)" : source.getName() )
                .replace( "[dispenser-amount]", String.valueOf( DispenserChunkManager.getAmountOfDispenserFor( chunk ) ))
                .replace( "[dispenser-max]", String.valueOf( DispenserChunkManager.getLimit() ) );
        
        Bukkit.broadcast( formatted, "ctl.dispenser.warn-op" );
        for( Player player : Bukkit.getOnlinePlayers() ) 
            if( player.hasPermission( "ctl.dispenser.warn-op" ) )
                player.playSound( player.getLocation(), warnOpSound, 1F, 1F );
        
    }
    
    private void warnPlayer( Location loc, Chunk chunk, Player source ) {
        String formatted = warnPlayerMsg.replace( "[x]", String.valueOf( loc.getX() ) )
                .replace( "[y]", String.valueOf( loc.getY() ) )
                .replace( "[z]", String.valueOf( loc.getZ() ) )
                .replace( "[dispenser-amount]", String.valueOf( DispenserChunkManager.getAmountOfDispenserFor( chunk ) ))
                .replace( "[dispenser-max]", String.valueOf( DispenserChunkManager.getLimit() ) );
        
        source.sendMessage( formatted );
        source.playSound( source.getLocation(), warnPlayerSound, 1F, 1F );
    
    }
    
    @EventHandler( priority = EventPriority.HIGHEST )
    public void onDispenserPlace( BlockPlaceEvent event ) {
        if( event.getBlock().getType() != Material.DISPENSER ) 
            return;
        
        synchronized( lock ) { 
            Block dispenser = event.getBlock();
            Chunk chunk = dispenser.getChunk();
            DispenserChunkManager.addDispenser( chunk );
            if( DispenserChunkManager.getAmountOfDispenserFor( chunk ) < DispenserChunkManager.getLimit() )
                return;
            
            DispenserChunkManager.removeDispenser( chunk );
            if( warnOp )
                warnOp( dispenser.getLocation(), chunk, event.getPlayer() );
        
            if( warnPlayer )
                warnPlayer( dispenser.getLocation(), chunk, event.getPlayer() );

            event.setCancelled( true );

        }        
    }
    
}