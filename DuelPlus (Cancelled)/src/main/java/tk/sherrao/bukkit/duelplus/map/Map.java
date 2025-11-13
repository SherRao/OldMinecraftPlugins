package tk.sherrao.bukkit.duelplus.map;

import org.bukkit.Location;
import org.bukkit.util.Vector;

public class Map {
    
    protected MapCache cache;
    
    protected final String name;
    protected final Vector spawn1, spawn2;
    protected final Location loc1, loc2;
    protected boolean available;
    
    public Map( MapCache cache, final String name, final Vector spawn1, final Vector spawn2 ) {
        this.cache = cache;
        
        this.name = name;
        this.spawn1 = spawn1;
        this.spawn2 = spawn2;
        this.loc1 = spawn1.toLocation( cache.getWorld() );
        this.loc2 = spawn2.toLocation( cache.getWorld() );
        this.available = true;
        
    }

    public void setAvailable( boolean available ) { this.available = available; }
    
    public boolean available() { return available; }
    
    public String getName() { return name; }
    
    public Vector getFirstSpawn() { return spawn1; }
    
    public Vector getSecondSpawn() { return spawn2; }

    public Location getFirstSpawnLocation() { return loc1; }
    
    public Location getSecondSpawnLocation() { return loc2; }
    
}