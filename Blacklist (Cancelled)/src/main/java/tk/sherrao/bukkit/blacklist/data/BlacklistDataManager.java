package tk.sherrao.bukkit.blacklist.data;

import java.util.List;
import java.util.UUID;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import tk.sherrao.bukkit.blacklist.PlayerBlacklist;
import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;

public class BlacklistDataManager extends SherPluginFeature {

	private final class Lock {}
	private final Object lock = new Lock();
	
	protected FileConfiguration data;
	protected List<BlacklistEntry> cache;
	
	public BlacklistDataManager( PlayerBlacklist pl ) {
		super( pl ); 
		
		this.data = YamlConfiguration.loadConfiguration( pl.createFile( "data.yml" ) );
		for( String key : data.getConfigurationSection( "data" ).getKeys( false ) ) {
			UUID id = UUID.fromString( key );
			String ip = data.getString( key + ".ip" );
			long date = data.getLong( key + ".blacklisted-on" );
			cache.add( new BlacklistEntry( id, ip, date ) );
			
		}
		
		
		
	}
	
	public void addBlacklist( UUID id ) {
		synchronized( lock ) {
			
			
		}
	}
	
	public void removeBlackList( UUID id ) {
		synchronized( lock ) {
			
		}
	}

	private BlacklistEntry contains( UUID id ) {
		synchronized( lock ) {
			for( BlacklistEntry entry : cache ) {
				if( entry.getId().equals( id ) )
					return entry;
				
				else continue;
				
			}
			
			return null;
			
		}
	}
	
}
