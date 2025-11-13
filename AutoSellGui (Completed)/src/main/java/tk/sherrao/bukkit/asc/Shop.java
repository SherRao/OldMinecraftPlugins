package tk.sherrao.bukkit.asc;

import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;

import org.bukkit.inventory.ItemStack;

import com.google.common.collect.Lists;

import me.clip.autosell.SellHandler;
import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;
import tk.sherrao.utils.TimeUtils;

public class Shop extends SherPluginFeature {

	protected String shop;
	protected long updateTime, lastUpdate;
	protected ArrayList<Entry<ItemStack, Double>> items;
	
	public Shop( AutoSellGui pl, String shopName, long updateTime ) {
		super( pl );
		
		this.shop = shopName;
		this.updateTime = updateTime;
		this.items = new ArrayList<>();
		tryUpdate();
		
	}

	public boolean tryUpdate() {
		if( TimeUtils.isTimedOut( lastUpdate, updateTime ) ) {
			items.clear();
			items.addAll( SellHandler.getShop( shop ).getPrices().entrySet() );
			lastUpdate = System.currentTimeMillis();
			return true;
			
		} else return false;
		
	}
	
	public List<Entry<ItemStack, Double>> getItems( int page ) {
		List<List< Entry<ItemStack, Double> >> part = Lists.partition( items, 36 );
		return page > part.size() ? part.get( part.size()-1 ) : part.get( page );
		
	}
	
	public String getName() {
		return shop;
		
	}
	
}
