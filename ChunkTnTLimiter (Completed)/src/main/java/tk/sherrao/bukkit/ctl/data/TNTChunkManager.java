package tk.sherrao.bukkit.ctl.data;

import org.bukkit.Chunk;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import tk.sherrao.bukkit.utils.plugin.SherPlugin;

public class TNTChunkManager {
    
    private static final class Lock {}
    private static final Object lock = new Lock();
    
    protected static Map<Chunk, Integer> placedTNT;
    protected static int limit;
    
    public TNTChunkManager( SherPlugin pl ) {
        placedTNT = Collections.synchronizedMap( new HashMap<>() );
        limit = pl.getCustomConfig().getInt( "limits.tnt" ) + 1; 
                
    }
    
    public static final void addTNT( Chunk chunk ) {
        synchronized( lock ) {
            if( placedTNT.containsKey( chunk ) )
                placedTNT.put( chunk, placedTNT.get( chunk ) + 1 );

            else 
                placedTNT.put( chunk, 1 );
        
        }
    }
    
    public static final void removeTNT( Chunk chunk ) {
        synchronized( lock ) {
            if( placedTNT.containsKey( chunk ) && placedTNT.get( chunk ) != 0 ) 
                placedTNT.put( chunk, placedTNT.get( chunk ) - 1 );
                
            else
                placedTNT.put( chunk, 0 );
        
        }                
    }
    
    public static final boolean isTNTOverLimitIn( Chunk chunk ) {
        synchronized( lock ) { return placedTNT.get( chunk ) > limit; }
        
    }
    
    public static final int getAmountOfTNTFor( Chunk chunk ) {
        synchronized( lock ) { 
            if( !placedTNT.containsKey( chunk ) )
                return 0;
            
            return placedTNT.get( chunk ); 
            
        }
        
    }
    
    public static final int getLimit() { return limit; }
    
}