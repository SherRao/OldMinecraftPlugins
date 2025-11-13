package tk.sherrao.bukkit.salvageplugin;

import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;

public class SalvageDataManager extends SherPluginFeature {

	private final class Lock {}
	private final Object lock = new Lock();
	
	protected File dataFile;
	protected FileConfiguration data;
	protected Map<Location, ToolGrade> cache;
	
	public SalvageDataManager( SalvagePlugin pl ) {
		super( pl );
		
		this.dataFile = pl.createFile( "data.yml" );
		this.data = YamlConfiguration.loadConfiguration( dataFile );
		this.cache = Collections.synchronizedMap( new HashMap<>() );
		
	}
	
	public void load() {
		synchronized( lock ) {
			for( String str : data.getStringList( "blocks" ) ) {
				String[] entry = str.replace( "x=", "" )
						.replace( "world=", "" )
						.replace( "x=", "" )
						.replace( "y=", "" )
						.replace( "z=", "" )
						.replace( "type=", "" )
						.split( "," );
				
				cache.put( new Location( Bukkit.getWorld( UUID.fromString( entry[0] ) ),
						Double.valueOf( entry[1] ), Double.valueOf( entry[2] ), Double.valueOf( entry[3] ) ), ToolGrade.get( entry[4] ) );
				
			}
			
			log.info( "Loaded " + cache.size() + " block locations for salvage blocks!" );
			
		}
	}
	
	public void add( Block block, ToolGrade type ) {
		synchronized( lock ) {
			try {
				List<String> list = data.getStringList( "blocks" );
				list.add( new StringBuilder()
						.append( "world=" )
						.append( block.getWorld().getUID() )
						.append( ",x=" )
						.append( block.getLocation().getX() )
						.append( ",y=" )
						.append( block.getLocation().getY() )
						.append( ",z=" )
						.append( block.getLocation().getZ() )
						.append( ",type=" )
						.append( type.toString() )
						.toString() );
			
				data.set( "blocks", list );
				data.save( dataFile );
				cache.put( block.getLocation(), type );
			
			} catch( IOException e ) { log.severe( "Failed to save data with IOException, printing stacktrace!", e ); }
		}
	}
	
	public void remove( Block block ) {
		synchronized( lock ) {
			try {
				List<String> list = data.getStringList( "blocks" );
				list.remove( new StringBuilder()
						.append( "world=" )
						.append( block.getWorld().getUID() )
						.append( ",x=" )
						.append( block.getLocation().getX() )
						.append( ",y=" )
						.append( block.getLocation().getY() )
						.append( ",z=" )
						.append( block.getLocation().getZ() )
						.toString() );
		
				data.set( "blocks", list );
				data.save( dataFile );
				cache.remove( block.getLocation() );			
			
			} catch( IOException e ) { log.severe( "Failed to save data with IOException, printing stacktrace!", e ); }
		}
	}
	
	public ToolGrade getGrade( Block block ) {
		synchronized( lock ) {
			if( cache.containsKey( block.getLocation() ) )
				return cache.get( block.getLocation() );
			
			else
				return null;
			
		}
	}
	

}
