package tk.sherrao.bukkit.asc;

import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;

import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import me.clip.autosell.SellHandler;
import tk.sherrao.bukkit.utils.ItemBuilder;
import tk.sherrao.bukkit.utils.SherGUI;
import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;

public class Gui extends SherPluginFeature {

	protected SherGUI main;
	protected Shops shops;
	
	protected String first, second, third, fourth, fifth;
	protected String itemFormat;
	protected List<String> loreFormat;
	
	protected String noItemsMsg, successMsg, noPermsMsg, cantSellMsg;
	protected Sound noItemsSound, successSound, noPermsSound, cantSellSound;
	
	public Gui( AutoSellGui pl ) {
		super( pl );
		
		this.main = new SherGUI( pl, config.getString( "gui.title" ), 9 );
		this.shops = pl.getShopsContainer();
		
		this.first = pl.shopName1;
		this.second = pl.shopName2;
		this.third = pl.shopName3;
		this.fourth = pl.shopName4;
		this.fifth = pl.shopName5;
		this.itemFormat = config.getString( "gui.price-format" );
		this.loreFormat = config.getStringList( "gui.lore-format" );
		
		this.noItemsMsg = config.getString( "messages.no-items-to-sell" );
		this.successMsg = config.getString( "messages.successfully-sold" );
		this.noPermsMsg = config.getString( "messages.no-perms" );
		this.cantSellMsg = config.getString( "messages.cant-sell" );

		this.noItemsSound = config.getSound( "sounds.no-items-to-sell" );
		this.successSound = config.getSound( "sounds.successfully-sold" );
		this.noPermsSound = config.getSound( "sounds.no-perms" );
		this.cantSellSound = config.getSound( "sounds.cant-sell" );
		init();
		
	}
	
	public void open( Player player ) {
		if( player.hasPermission( "autosellgui.use" ) )
			main.open( player );
		
		else {
			player.sendMessage( noPermsMsg );
			pl.playSound( player, noPermsSound );
			
		}
	}

	private void init() {
		main.addItem( new ItemBuilder( config.getMaterial( "gui.items.first.item" ) )
				.setName( config.getString( "gui.items.first.title" ) )
				.setDurability( (short) config.getInt( "gui.items.first.dura" ) )
				.setLore( getFirst() )
				.toItemStack(), 2 );
		main.doOnClickOf( 2, (event) -> {
			Player player = (Player) event.getWhoClicked();
			event.setCancelled( true );
			try {
				switch( SellHandler.sellInventory( player, SellHandler.getShop( first ) ).getResponseType() ) {
					case FAIL_NO_ITEMS:
						player.sendMessage( noItemsMsg );
						pl.playSound( player, noItemsSound );
						break;
				
					case SUCCESS:
						player.sendMessage( successMsg );
						pl.playSound( player, successSound );
						break;
					
					
					case FAIL_NO_SHOP:
						player.sendMessage( cantSellMsg );
						pl.playSound( player, cantSellSound );
						break;
				
					default:
						break;
				
				}
			
			} catch( NullPointerException e ) {
				player.sendMessage( cantSellMsg );
				pl.playSound( player, cantSellSound );
				
			}
		} );
		
			
		main.addItem( new ItemBuilder( config.getMaterial( "gui.items.second.item" ) )
				.setName( config.getString( "gui.items.second.title" ) )
				.setDurability( (short) config.getInt( "gui.items.second.dura" ) )
				.setLore( getSecond() )
				.toItemStack(), 3 );
		main.doOnClickOf( 3, (event) -> {
			Player player = (Player) event.getWhoClicked();
			event.setCancelled( true );
			try {
				switch( SellHandler.sellInventory( player, SellHandler.getShop( second ) ).getResponseType() ) {
					case FAIL_NO_ITEMS:
						player.sendMessage( noItemsMsg );
						pl.playSound( player, noItemsSound );
						break;
				
					case SUCCESS:
						player.sendMessage( successMsg );
						pl.playSound( player, successSound );
						break;
					
					
					case FAIL_NO_SHOP:
						player.sendMessage( cantSellMsg );
						pl.playSound( player, cantSellSound );
						break;
				
					default:
						break;
				
				}
			
			} catch( NullPointerException e ) {
				player.sendMessage( cantSellMsg );
				pl.playSound( player, cantSellSound );
				
			}
		} );
		
		
		main.addItem( new ItemBuilder( config.getMaterial( "gui.items.third.item" ) )
				.setName( config.getString( "gui.items.third.title" ) )
				.setDurability( (short) config.getInt( "gui.items.third.dura" ) )
				.setLore( getThird() )
				.toItemStack(), 4 );
		main.doOnClickOf( 4, (event) -> {
			Player player = (Player) event.getWhoClicked();
			event.setCancelled( true );
			try {
				switch( SellHandler.sellInventory( player, SellHandler.getShop( third ) ).getResponseType() ) {
					case FAIL_NO_ITEMS:
						player.sendMessage( noItemsMsg );
						pl.playSound( player, noItemsSound );
						break;
				
					case SUCCESS:
						player.sendMessage( successMsg );
						pl.playSound( player, successSound );
						break;
					
					
					case FAIL_NO_SHOP:
						player.sendMessage( cantSellMsg );
						pl.playSound( player, cantSellSound );
						break;
				
					default:
						break;
				
				}
			
			} catch( NullPointerException e ) {
				player.sendMessage( cantSellMsg );
				pl.playSound( player, cantSellSound );
				
			}
		} );
		
		
		main.addItem( new ItemBuilder( config.getMaterial( "gui.items.fourth.item" ) )
				.setName( config.getString( "gui.items.fourth.title" ) )
				.setDurability( (short) config.getInt( "gui.items.fourth.dura" ) )
				.setLore( getFourth() )
				.toItemStack(), 5 );
		main.doOnClickOf( 5, (event) -> {
			Player player = (Player) event.getWhoClicked();
			event.setCancelled( true );
			try {
				switch( SellHandler.sellInventory( player, SellHandler.getShop( fourth ) ).getResponseType() ) {
					case FAIL_NO_ITEMS:
						player.sendMessage( noItemsMsg );
						pl.playSound( player, noItemsSound );
						break;
				
					case SUCCESS:
						player.sendMessage( successMsg );
						pl.playSound( player, successSound );
						break;
					
					
					case FAIL_NO_SHOP:
						player.sendMessage( cantSellMsg );
						pl.playSound( player, cantSellSound );
						break;
				
					default:
						break;
				
				}
			
			} catch( NullPointerException e ) {
				player.sendMessage( cantSellMsg );
				pl.playSound( player, cantSellSound );
				
			}
		} );
		
		
		main.addItem( new ItemBuilder( config.getMaterial( "gui.items.fifth.item" ) )
				.setName( config.getString( "gui.items.fifth.title" ) )
				.setDurability( (short) config.getInt( "gui.items.fifth.dura" ) )
				.setLore( getFifth() )
				.toItemStack(), 6 );
		main.doOnClickOf( 6, (event) -> {
			Player player = (Player) event.getWhoClicked();
			event.setCancelled( true );
			try {
				switch( SellHandler.sellInventory( player, SellHandler.getShop( fifth ) ).getResponseType() ) {
					case FAIL_NO_ITEMS:
						player.sendMessage( noItemsMsg );
						pl.playSound( player, noItemsSound );
						break;
				
					case SUCCESS:
						player.sendMessage( successMsg );
						pl.playSound( player, successSound );
						break;
					
					
					case FAIL_NO_SHOP:
						player.sendMessage( cantSellMsg );
						pl.playSound( player, cantSellSound );
						break;
				
					default:
						break;
				
				}
			
			} catch( NullPointerException e ) {
				player.sendMessage( cantSellMsg );
				pl.playSound( player, cantSellSound );
				
			}
		} );
		
	}
	
	public List<String> getFirst() {
		List<String> list = new ArrayList<>();
		list.addAll( loreFormat );
		for( Entry<ItemStack, Double> entry : shops.getItemsFor( first, 0 ) ) {
			ItemStack is = entry.getKey();
			list.add( itemFormat.replace( "[item]", is.getItemMeta().hasDisplayName() ? is.getItemMeta().getDisplayName() : is.getType().toString() )
					.replace( "[price]", String.valueOf( entry.getValue() ) ) );
			
		}
		
		return list;
		
	}
	
	public List<String> getSecond() {
		List<String> list = new ArrayList<>();
		list.addAll( loreFormat );
		for( Entry<ItemStack, Double> entry : shops.getItemsFor( second, 0 ) ) {
			ItemStack is = entry.getKey();
			list.add( itemFormat.replace( "[item]", is.getItemMeta().hasDisplayName() ? is.getItemMeta().getDisplayName() : is.getType().toString() )
					.replace( "[price]", String.valueOf( entry.getValue() ) ) );
			
		}
		
		return list;
		
	}

	public List<String> getThird() {
		List<String> list = new ArrayList<>();
		list.addAll( loreFormat );
		for( Entry<ItemStack, Double> entry : shops.getItemsFor( third, 0 ) ) {
			ItemStack is = entry.getKey();
			list.add( itemFormat.replace( "[item]", is.getItemMeta().hasDisplayName() ? is.getItemMeta().getDisplayName() : is.getType().toString() )
					.replace( "[price]", String.valueOf( entry.getValue() ) ) );
			
		}
		
		return list;
		
	}
	
	public List<String> getFourth() {
		List<String> list = new ArrayList<>();
		list.addAll( loreFormat );
		for( Entry<ItemStack, Double> entry : shops.getItemsFor( fourth, 0 ) ) {
			ItemStack is = entry.getKey();
			list.add( itemFormat.replace( "[item]", is.getItemMeta().hasDisplayName() ? is.getItemMeta().getDisplayName() : is.getType().toString() )
					.replace( "[price]", String.valueOf( entry.getValue() ) ) );
			
		}
		
		return list;
		
	}
	
	public List<String> getFifth() {
		List<String> list = new ArrayList<>();
		list.addAll( loreFormat );
		for( Entry<ItemStack, Double> entry : shops.getItemsFor( first, 0 ) ) {
			ItemStack is = entry.getKey();
			list.add( itemFormat.replace( "[item]", is.getItemMeta().hasDisplayName() ? is.getItemMeta().getDisplayName() : is.getType().toString() )
					.replace( "[price]", String.valueOf( entry.getValue() ) ) );
			
		}
		
		return list;
		
	}
	
}