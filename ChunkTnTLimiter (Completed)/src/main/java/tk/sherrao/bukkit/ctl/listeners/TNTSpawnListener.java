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
import org.bukkit.event.block.BlockDispenseEvent;
import org.bukkit.event.block.BlockPlaceEvent;

import tk.sherrao.bukkit.ctl.data.TNTChunkManager;
import tk.sherrao.bukkit.utils.plugin.SherEventListener;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class TNTSpawnListener extends SherEventListener {
    
    /** Intrinsic Lock */
    private class Lock {  }
    private final Object lock = new Lock();
    
    protected boolean warnPlayer;
    protected String warnPlayerMsg;
    protected Sound warnPlayerSound;
    
    protected boolean warnOp;
    protected String warnOpMsg;
    protected Sound warnOpSound;
    
    public TNTSpawnListener( SherPlugin pl ) {
        super(pl);
        
        this.warnPlayer = config.getBoolean( "tnt-warning.player.warn" );
        this.warnPlayerMsg = config.getString( "tnt-warning.player.message" );
        this.warnPlayerSound = config.getSound( "tnt-warning.player.sound" );
        
        this.warnOp = config.getBoolean( "tnt-warning.op.warn" );
        this.warnOpMsg = config.getString( "tnt-warning.op.message" );
        this.warnOpSound = config.getSound( "tnt-warning.op.sound" );
        
    }
    
    private void warnOp( Location loc, Chunk chunk, Player source ) {
        String formatted = warnOpMsg.replace( "[x]", String.valueOf( loc.getX() ) )
                .replace( "[y]", String.valueOf( loc.getY() ) )
                .replace( "[z]", String.valueOf( loc.getZ() ) )
                .replace( "[executor]", source.getName() )
                .replace( "[tnt-amount]", String.valueOf( TNTChunkManager.getAmountOfTNTFor( chunk ) ))
                .replace( "[tnt-max]", String.valueOf( TNTChunkManager.getLimit() ) );
        
        Bukkit.broadcast( formatted, "ctl.tnt.warn-op" );
        for( Player player : Bukkit.getOnlinePlayers() ) 
            if( player.hasPermission( "ctl.tnt.warn-op" ) )
                player.playSound( player.getLocation(), warnOpSound, 1F, 1F );
        
    }
    
    private void warnPlayer( Location loc, Chunk chunk, Player source ) {
        String formatted = warnPlayerMsg.replace( "[x]", String.valueOf( loc.getX() ) )
                .replace( "[y]", String.valueOf( loc.getY() ) )
                .replace( "[z]", String.valueOf( loc.getZ() ) )
                .replace( "[tnt-amount]", String.valueOf( TNTChunkManager.getAmountOfTNTFor( chunk ) ))
                .replace( "[tnt-max]", String.valueOf( TNTChunkManager.getLimit() ) );
        
        source.sendMessage( formatted );
        source.playSound( source.getLocation(), warnPlayerSound, 1F, 1F );
    
    }
    
    //@EventHandler( priority = EventPriority.HIGHEST )
    public void onTNTDispense( Object obj, BlockDispenseEvent event ) {
        if( event.getItem().getType() != Material.TNT )
            return;
     
        synchronized( lock ) { 
            Block tnt = event.getBlock();
            Chunk chunk = tnt.getChunk();
            TNTChunkManager.addTNT( chunk );
            if( TNTChunkManager.getAmountOfTNTFor( chunk ) < TNTChunkManager.getLimit() )
                return;
            
            TNTChunkManager.removeTNT( chunk );
            if( warnOp )
                warnOp( tnt.getLocation(), chunk, null );

            event.setCancelled( true );

        }        
    }
    
    @EventHandler( priority = EventPriority.HIGHEST )
    public void onTNTPlace( BlockPlaceEvent event ) {
        if( event.getBlock().getType() != Material.TNT ) 
            return;
        
        synchronized( lock ) { 
            Block tnt = event.getBlock();
            Chunk chunk = tnt.getChunk();
            TNTChunkManager.addTNT( chunk );
            if( TNTChunkManager.getAmountOfTNTFor( chunk ) < TNTChunkManager.getLimit() )
                return;
            
            TNTChunkManager.removeTNT( chunk );
            if( warnOp )
                warnOp( tnt.getLocation(), chunk, event.getPlayer() );
        
            if( warnPlayer )
                warnPlayer( tnt.getLocation(), chunk, event.getPlayer() );

            event.setCancelled( true );

        }        
    }
    
}