package tk.sherrao.bukkit.ctl.data;

import org.bukkit.Chunk;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class DispenserChunkManager {
    
    private static final class Lock {}
    private static final Object lock = new Lock();
    
    protected static Map<Chunk, Integer> placedDispenser;
    protected static int limit;
    
    public DispenserChunkManager( SherPlugin pl ) {
        placedDispenser = Collections.synchronizedMap( new HashMap<>() );
        limit = pl.getCustomConfig().getInt( "limits.dispenser" ) + 1; 
                
    }
    
    public static final void addDispenser( Chunk chunk ) {
        synchronized( lock ) {
            if( placedDispenser.containsKey( chunk ) )
                placedDispenser.put( chunk, placedDispenser.get( chunk ) + 1 );

            else 
                placedDispenser.put( chunk, 1 );
        
        }
    }
    
    public static final void removeDispenser( Chunk chunk ) {
        synchronized( lock ) {
            if( placedDispenser.containsKey( chunk ) && placedDispenser.get( chunk ) != 0 ) 
                placedDispenser.put( chunk, placedDispenser.get( chunk ) - 1 );
                
            else
                placedDispenser.put( chunk, 0 );
        
        }                
    }
    
    public static final boolean isDispenserOverLimitIn( Chunk chunk ) {
        synchronized( lock ) { return placedDispenser.get( chunk ) > limit; }
        
    }
    
    public static final int getAmountOfDispenserFor( Chunk chunk ) {
        synchronized( lock ) { 
            if( !placedDispenser.containsKey( chunk ) )
                return 0;
            
            return placedDispenser.get( chunk ); 
            
        }
        
    }
    
    public static final int getLimit() { return limit; }
    
}