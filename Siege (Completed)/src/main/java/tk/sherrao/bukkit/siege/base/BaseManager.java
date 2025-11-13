package tk.sherrao.bukkit.siege.base;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.file.FileConfiguration;

import com.sk89q.worldedit.bukkit.WorldEditPlugin;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import com.sk89q.worldguard.protection.managers.RegionManager;

import tk.sherrao.bukkit.siege.SchematicManipulator;
import tk.sherrao.bukkit.siege.Siege;
import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;

public class BaseManager extends SherPluginFeature {

	private final class Lock {}
	private final Object lock = new Lock();
	
	protected WorldEditPlugin wePlugin;
	protected WorldGuardPlugin wgPlugin;
	
    protected World world;
	protected RegionManager regionMgr;
	protected SchematicManipulator schematicMgr;
	
	protected File dataFile;
	protected FileConfiguration data;
	protected List<Base> bases;
	
	protected int minX, maxX, minZ, maxZ;
	
	public BaseManager( Siege pl ) {
		super( pl );

		this.wgPlugin = pl.getWorldGuardPlugin();
		this.wePlugin = pl.getWorldEditPlugin();

		this.world = Bukkit.getWorld( "world" );
		this.regionMgr = wgPlugin.getRegionManager( world );
		this.schematicMgr = pl.getSchematicManipulator();
		
		this.dataFile = pl.getBaseDataFile();
		this.data = pl.getBaseData();
		this.bases = new ArrayList<>();
		
	}
	
	public void load() {
		synchronized( lock ) {
			for( String key : data.getKeys( false ) ) {
				Base base = Base.deserialise( data.getString( key ) );
				bases.add( base );
				
			}
			
		}
	}

	public void addBase( Base base ) {
		synchronized( lock ) {
			try {
				data.set( base.getName(), Base.serialise( base ) );
				data.save( dataFile );
				bases.add( base );
				
			} catch( IOException e ) { e.printStackTrace(); }
		}		
	}
	
	public EventStartResult startEvent( String name ) {
		for( Base b : bases ) {
			if( b.getName().equals( name ) ) {
				if( !b.isEventStarted() ) {
					b.startEvent( new Location( Bukkit.getWorld( "world" ), 0, 80, 0 ) );
					
				} else
					return EventStartResult.ALREADY_IN_PROGRESS;
				
				
			} else
				continue;
			
		}
		
		return EventStartResult.DOESNT_EXIST;
		
	}
	
	public enum EventStartResult {
		
		ALREADY_IN_PROGRESS, DOESNT_EXIST;
		
	}
		
	
}