package tk.sherrao.bukkit.fishingplus.data;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.fishingplus.FishingPlus;
import tk.sherrao.bukkit.fishingplus.RewardItem;
import tk.sherrao.bukkit.utils.config.SherConfigurationAlt;
import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;

public class PlayerDataManager extends SherPluginFeature {

	private final class Lock {}
	private final Object lock = new Lock();
	
	protected SherConfigurationAlt data;
	protected Map<UUID, List<ItemStack>> cache;
	
	public PlayerDataManager( FishingPlus pl ) {
		super( pl );
	
		this.data = pl.getPlayerData();
		this.cache = Collections.synchronizedMap( new HashMap<>() );
		
	}
	
	public void load() {
		synchronized( lock ) {
			for( String key : data.getKeys( false ) ) {
				UUID id = UUID.fromString( key );
				List<ItemStack> items = new ArrayList<>();
				for( String str : data.getRawStringList( id.toString() ) ) 
					items.add( RewardItem.deserializeStack( str ) );
					
				cache.put( id, items );
				
			}
			
			log.info( "Loaded data for PlayerDataManager for " + cache.size() + " players!" );
			
		}
	}
	
	public void addItem( Player player, ItemStack item ) {
		synchronized( lock ) {
			UUID id = player.getUniqueId();
			List<ItemStack> itemsCached = cache.containsKey( id.toString() ) ? cache.get( id.toString() ) : new ArrayList<>();
			itemsCached.add( item );
			
			List<String> itemsData = data.contains( id.toString() ) ? data.getRawStringList( id.toString() ) : new ArrayList<>();
			itemsData.add( RewardItem.serializeStack( item ) );
			
			cache.put( id, itemsCached );
			data.set( id.toString(), itemsData );
			data.save();
			
		}
	}

	public void removeItem( Player player, ItemStack item ) {
		synchronized( lock ) {
			UUID id = player.getUniqueId();
			List<ItemStack> itemsCached = cache.containsKey( id ) ? cache.get( id ) : new ArrayList<>();
			itemsCached.remove( item );
			
			List<String> itemsData = data.contains( id.toString() ) ? data.getRawStringList( id.toString() ) : new ArrayList<>();
			itemsData.remove( RewardItem.serializeStack( item ) );
			
			cache.put( id, itemsCached );
			data.set( id.toString(), itemsData );
			data.save();
			
		}		
	}
	
	public List<ItemStack> getItems( Player player ) {
		synchronized( lock ) {
			return cache.containsKey( player.getUniqueId() ) ? cache.get( player.getUniqueId() ) : new ArrayList<>();
			
		}
	}
	
}