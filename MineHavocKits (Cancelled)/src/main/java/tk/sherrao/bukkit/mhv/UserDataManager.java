package tk.sherrao.bukkit.mhv;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;

public class UserDataManager extends SherPluginFeature {

	private final class Lock {}
	private final Object lock = new Lock();
	
	protected File dataFile;
	protected FileConfiguration data;
	
	public UserDataManager( MineHavocKits pl ) {
		super(pl);
		
		this.dataFile = pl.createFile( "userdata.yml" );
		this.data = YamlConfiguration.loadConfiguration( dataFile );
		
	}
	
	/*********** ECON METHODS ***********/
	
	public void addToBalance( Player player, int amount ) {
		synchronized( lock ) {
			UUID id = player.getUniqueId();
			try {
				if( !data.contains( "data." + id.toString() + ".balance" ) ) {
					data.set( "data." + id.toString() + ".balance", amount );
					data.save( dataFile );

				} else {
					data.set( "data." + id.toString() + ".balance", data.getInt( "data." + id.toString() + ".balance" ) + amount );
					data.save( dataFile );
				
				}

			} catch( IOException e ) { log.severe( "Failed to save data for " + player.getName() + " (" + id + ")", e ); }
		}
	}
	
	public void removeFromBalance( Player player, int amount ) {
		synchronized( lock ) {
			UUID id = player.getUniqueId();
			try {
				if( !data.contains( "data." + id.toString() + ".balance" ) ) {
					data.set( "data." + id.toString() + ".balance", -amount );
					data.save( dataFile );

				} else {
					data.set( "data." + id.toString() + ".balance", data.getInt( "data." + id.toString() + ".balance" ) - amount );
					data.save( dataFile );
				
				}

			} catch( IOException e ) { log.severe( "Failed to save data for " + player.getName() + " (" + id + ")", e ); }
		}
	}
	
	public int getBalanceOf( Player player ) {
		synchronized( lock ) {
			UUID id = player.getUniqueId();
			if( !data.contains( "data." + id.toString() + ".balance" ) ) {
				try {
					data.set( "data." + id.toString() + ".balance", 0 );
					data.save( dataFile );
				
				} catch( IOException e ) { log.severe( "Failed to save data for " + player.getName() + " (" + id + ")", e ); }
			
			} else {
				return data.getInt( "data." + id.toString() + ".balance" );
			
			}
		
			return 0;
		
		}		
	}
	

	/*********** KIT METHODS ***********/
	
	public void unlockKit( Player player, String kit ) {
		synchronized( lock ) {
			UUID id = player.getUniqueId();
			if( ((MineHavocKits) pl).isKit( kit ) ) {
				try {
					if( !data.contains( "data." + id.toString() + ".kits" ) ) {
						data.set( "data." + id.toString() + ".kits", Arrays.asList( kit ) );
						data.save( dataFile );
					} else if( data.getStringList( "data." + id.toString() + ".kits" ).contains( kit ) ) {
						return;
						
					} else {
						List<String> list = data.getStringList( "data." + id.toString() + ".kits" );
						list.add( kit );
						data.set( "data." + id.toString() + ".kits", list );
						data.save( dataFile );
					
					}
					
				} catch( IOException e ) { log.severe( "Failed to save data for " + player.getName() + " (" + id + ")", e ); }

			} else 
				throw new IllegalArgumentException( "Invalid Kitname: " + kit );
			
		}
	}
	
	public boolean hasKit( Player player, String kit ) {
		synchronized( lock ) {
			if( ((MineHavocKits) pl).isKit( kit ) )
				return data.getStringList( "data." + player.getUniqueId().toString() + ".kits" ).contains( kit );
				
			else
				throw new IllegalArgumentException( "Invalid Kitname: " + kit );
			
		}
	}
	
	public List<String> getKits( Player player ) {
		synchronized( lock ) {
			return data.getStringList( "data." + player.getUniqueId() + ".kits" );
		
		}
	}
	
}