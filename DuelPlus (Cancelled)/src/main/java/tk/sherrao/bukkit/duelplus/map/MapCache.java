package tk.sherrao.bukkit.duelplus.map;

import com.sk89q.worldedit.BlockVector;
import com.sk89q.worldedit.bukkit.BukkitUtil;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.util.Vector;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map.Entry;

import tk.sherrao.bukkit.utils.config.SherConfiguration;
import tk.sherrao.bukkit.utils.logging.ColoredLogger;
import tk.sherrao.bukkit.utils.plugin.SherPlugin;
import tk.sherrao.bukkit.duelplus.DuelPlus;

public class MapCache {

    protected SherPlugin pl;
    protected ColoredLogger log;
    protected SherConfiguration config;
    
    protected WorldGuardPlugin wg;
    
    protected org.bukkit.World world;
    protected Material spawn1, spawn2;
    protected List<Map> maps;

    protected RegionManager regionMgr;

    public MapCache( SherPlugin pl ) {
        this.pl = pl;
        this.log = pl.getColoredLogger();
        this.config = pl.getCustomConfig();
        
        this.wg = ((DuelPlus) pl).getWorldGuard();
        
        this.world = Bukkit.getWorld( config.getString( "arenas.world-name" ) );
        this.spawn1 = config.getMaterial( "arenas.spawn-1-block" );
        this.spawn2 = config.getMaterial( "arenas.spawn-2-block" );
        this.maps = Collections.synchronizedList( new ArrayList<>() ); 
        
        this.regionMgr = wg.getRegionManager( world );
        Bukkit.getScheduler().runTaskAsynchronously( pl, () -> { resolveMaps(); } );

    }
    
    public int resolveMaps() {
        int loaded = 0;
    	synchronized( maps ) {
            maps.clear();
            for( Entry<String, ProtectedRegion> entry : regionMgr.getRegions().entrySet() ) {
                if( !entry.getKey().startsWith( "arena_" ) ) 
                    continue;
            
                ProtectedRegion protRegion = entry.getValue();
                @SuppressWarnings( "deprecation" )
                CuboidRegion region = new CuboidRegion( BukkitUtil.getLocalWorld( world ), protRegion.getMinimumPoint(), protRegion.getMaximumPoint() );
                String name = entry.getKey();
                Vector spawn1 = null, spawn2 = null;
                for( BlockVector vector : region ) {
                    Material mat = world.getBlockAt( vector.getBlockX(), vector.getBlockY(), vector.getBlockZ() ).getType();
                    if( mat == this.spawn1 )
                        spawn1 = new Vector( vector.getBlockX(), vector.getBlockY() + 1, vector.getBlockZ() );
                    
                    if( mat == this.spawn2 )
                        spawn2 = new Vector( vector.getBlockX(), vector.getBlockY() + 1, vector.getBlockZ() );

                }
            
                if( name != null && spawn1 != null && spawn2 != null ) { 
                    maps.add( new Map( this, name, spawn1, spawn2 ) );
                    loaded++;
                    log.info( "Found WorldGuard Region: " + name + " applicable for an arena" );
                    
                } else 
                    if( spawn1 == null || spawn2 == null )
                        log.warning( "The WorldGuard Region + " + name + " did not have valid spawn locations! Ignoring..." );
                    
            }
        }
    	
    	return loaded;
    	
    }
    
    public final Map getMapFromCache() {
        synchronized( maps ) {
            for( Map map : maps ) {
                if( map.available() ) {
                    map.setAvailable( false );
                    return map;
                    
                }
            }
            
            return null;

        }
    }
    
    public final void returnMapToCache( Map map ) {
        synchronized( maps ) {
            maps.get( maps.indexOf( map ) ).setAvailable( true );
            
        }
    }
    
    public World getWorld() { return world; }
    
    public Material getFirstSpawnMaterial() { return spawn1; }
    
    public Material getSecondSpawnMaterial() { return spawn2; }

}