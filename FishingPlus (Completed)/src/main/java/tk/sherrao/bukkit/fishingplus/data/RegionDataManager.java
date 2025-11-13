package tk.sherrao.bukkit.fishingplus.data;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.inventory.ItemStack;

import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;

import tk.sherrao.bukkit.fishingplus.FishingPlus;
import tk.sherrao.bukkit.fishingplus.RewardItem;
import tk.sherrao.bukkit.utils.config.SherConfigurationAlt;
import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;

public class RegionDataManager extends SherPluginFeature {

	public enum RegionAddResult {
		
		ALREADY_IN_CACHE(), INVALID_NAME(), SUCCESS();
		
	}
	
	private final class Lock {}
	private final Object lock = new Lock();
	
	protected SherConfigurationAlt data;
	protected Map< ProtectedRegion, List<RewardItem> > cache;
	protected List<RewardItem> globalItems;
	protected WorldGuardPlugin wg;
	protected String prefix;
	
	public RegionDataManager( FishingPlus pl ) {
		super( pl );
		
		this.data = pl.getRegionData();
		this.cache = Collections.synchronizedMap( new HashMap<>() );
		this.globalItems = new ArrayList<>();
		this.wg = pl.getWorldGuardPlugin();

	}
	
	public void load() {
		synchronized( lock ) {
			cache.clear();
			for( World world : Bukkit.getWorlds() ) {
				for( Entry<String, ProtectedRegion> entry : wg.getRegionManager( world ).getRegions().entrySet() ) {
					if( data.contains( entry.getValue().getId() ) ) {
						ProtectedRegion region = entry.getValue();
						List<RewardItem> items = new ArrayList<>();
						for( String str : data.getRawStringList( region.getId() ) ) {
							RewardItem item = RewardItem.deserializeReward( str );
							for( int i = 0; i < item.getChance() ; i++ )
								items.add( item );
							
						}
						
						cache.put( region, items );
						log.info( "Loaded region '" + region.getId() + "' with " + items.size() + " fishing rewards!" );	
						
					} else
						continue;
					
				}
			}
			
			log.info( "Loaded data for RewardDataManager for " + cache.size() + " regions!" );
			
		}
	}
	
	public boolean addItem( String regionName, ItemStack is, double chance, String name ) {
		synchronized( lock ) {
			for( Entry<ProtectedRegion, List<RewardItem> > entry : cache.entrySet() ) {
				if( entry.getKey().getId().equals( regionName ) ) {
					ProtectedRegion region = entry.getKey();
					RewardItem item = new RewardItem( is, chance, name );
					
					List<RewardItem> cachedRewards = cache.containsKey( region ) ? cache.get( region ) : new ArrayList<>();
					cachedRewards.add( item );
					
					List<String> dataRewards = data.contains( region.getId() ) ? data.getRawStringList( region.getId() ) : new ArrayList<>();
					dataRewards.add( RewardItem.serializeReward( item ) );
					
					cache.put( region, cachedRewards );
					data.set( region.getId(), dataRewards );
					data.save();
					return true;
					
				} else
					continue;
				
			}
		
			return false;
		
		}
	}	
	
	public RegionAddResult addNewRegion( String name ) {
		synchronized( lock ) {
			for( World world : Bukkit.getWorlds() ) {
				for( ProtectedRegion region : wg.getRegionManager( world ).getRegions().values() ) {
					if( region.getId().equals( name ) ) {
						if( !cache.keySet().contains( region ) ) {
							cache.put( region, new ArrayList<>() );
							data.set( "regions." + region.getId(), new ArrayList<>() );
							data.save();
							return RegionAddResult.SUCCESS;
							
						} else 
							return RegionAddResult.ALREADY_IN_CACHE;
						
					} else
						continue;

				}
			}
			
			return RegionAddResult.INVALID_NAME;
			
		}			
	}
	
	public List<RewardItem> getRewards( Location location ) {
		synchronized( lock ) {
			for( Entry<ProtectedRegion, List<RewardItem> > entry : cache.entrySet() ) {
				if( entry.getKey().contains( location.getBlockX(), location.getBlockY(), location.getBlockZ() ) ) 
					return entry.getValue();
				
				else
					continue;
				
			}
			
			return null;
			
		}
	}	
	
	public void addGlobalItem( ItemStack is, double chance, String name ) {
		synchronized( lock ) {
			
			
		}
	}

	
	public List<RewardItem> getGlobalRewards() {
		synchronized( lock ) {
			return globalItems;
			
		}
	}
	
}