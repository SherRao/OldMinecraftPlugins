package tk.sherrao.bukkit.asc;

import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Objects;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import me.clip.autosell.SellHandler;
import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;

public class Shops extends SherPluginFeature {

	private final class Lock {}
	private final Object lock = new Lock();
	
	protected String first, second, third, fourth, fifth;
	protected List<Shop> shops;
	protected long updateTime;
	
	public Shops( AutoSellGui pl ) {
		super( pl );

		this.first = pl.shopName1;
		this.second = pl.shopName2;
		this.third = pl.shopName3;
		this.fourth = pl.shopName4;
		this.fifth = pl.shopName5;
		this.shops = new ArrayList<>(5);
		this.updateTime = config.getLong( "time-between-price-cache-update" );
		
	}
	
	public void load() {
		synchronized( lock ) {
			AutoSellGui pl = (AutoSellGui) super.pl;
			me.clip.autosell.objects.Shop s1 = SellHandler.getShop( first );
			if( Objects.isNull( s1 ) ) {
				SellHandler.addShop( new me.clip.autosell.objects.Shop( first ) );
				SellHandler.getShop( first ).getPrices().put( new ItemStack( Material.DIRT ), 100.0D );
				s1 = SellHandler.getShop( first );
				
			}
			shops.add( new Shop( pl, s1.getName(), updateTime ) );
			
			me.clip.autosell.objects.Shop s2 = SellHandler.getShop( second );
			if( Objects.isNull( s2 ) ) {
				SellHandler.addShop( new me.clip.autosell.objects.Shop( second ) );
				SellHandler.getShop( second ).getPrices().put( new ItemStack( Material.DIRT ), 100.0D );
				s2 = SellHandler.getShop( second );
				
			}
			shops.add( new Shop( pl, s2.getName(), updateTime ) );

			me.clip.autosell.objects.Shop s3 = SellHandler.getShop( third );
			if( Objects.isNull( s3 ) ) {
				SellHandler.addShop( new me.clip.autosell.objects.Shop( third ) );
				SellHandler.getShop( third ).getPrices().put( new ItemStack( Material.DIRT ), 100.0D );
				s3 = SellHandler.getShop( third );
				
			}
			shops.add( new Shop( pl, s3.getName(), updateTime ) );
			
			me.clip.autosell.objects.Shop s4 = SellHandler.getShop( fourth );
			if( Objects.isNull( s4 ) ) {
				SellHandler.addShop( new me.clip.autosell.objects.Shop( fourth ) );
				SellHandler.getShop( fourth ).getPrices().put( new ItemStack( Material.DIRT ), 100.0D );
				s4 = SellHandler.getShop( fourth );
				
			}
			shops.add( new Shop( pl, s4.getName(), updateTime ) );
			
			me.clip.autosell.objects.Shop s5 = SellHandler.getShop( fifth );
			if( Objects.isNull( s5 ) ) {
				SellHandler.addShop( new me.clip.autosell.objects.Shop( fifth ) );
				SellHandler.getShop( fifth ).getPrices().put( new ItemStack( Material.DIRT ), 100.0D );
				s5 = SellHandler.getShop( fifth );
				
			} 
				
			shops.add( new Shop( pl, s5.getName(), updateTime ) );
			
		}
	}
	
	public List<Entry<ItemStack, Double>> getItemsFor( String shop, int page ) {
		synchronized( lock ) {
			for( Shop s : shops ) {
				if( s.getName().equalsIgnoreCase( shop ) ) {
					s.tryUpdate();
					return s.getItems( page );
					
				} else continue;			
			
			} 

			return null;
			
		}
	}
	
}
