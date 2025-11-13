package tk.sherrao.bukkit.fishingplus;

import java.util.List;

import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.fishingplus.data.PlayerDataManager;
import tk.sherrao.bukkit.utils.ItemBuilder;
import tk.sherrao.bukkit.utils.SherGUI;
import tk.sherrao.bukkit.utils.plugin.SherPluginFeature;

public class FishingGuiLoader extends SherPluginFeature {

	protected PlayerDataManager data;
	
	protected String guiTitle;
	protected ItemStack guiOutlineSlot, guiNextPageSlot, guiPrevPageSlot;
	
	
	public FishingGuiLoader( FishingPlus pl ) {
		super( pl );
		
		this.data = pl.getPlayerDataManager();
		
		this.guiTitle = config.getString( "gui.title" );
		this.guiOutlineSlot = new ItemBuilder( config.getMaterial( "gui.items.outline.type" ) )
				.setName( config.getString( "gui.items.outline.title" ) )
				.setDurability( (short) config.getInt( "gui.items.outline.damage" ) )
				.setLore( config.getStringList( "gui.items.outline.lore" ) )
				.toItemStack();
		
		this.guiNextPageSlot = new ItemBuilder( config.getMaterial( "gui.items.next-page.type" ) )
				.setName( config.getString( "gui.items.next-page.title" ) )
				.setDurability( (short) config.getInt( "gui.items.next-page.damage" ) )
				.setLore( config.getStringList( "gui.items.next-page.lore" ) )
				.toItemStack();
		
		this.guiPrevPageSlot = new ItemBuilder( config.getMaterial( "gui.items.prev-page.type" ) )
				.setName( config.getString( "gui.items.prev-page.title" ) )
				.setDurability( (short) config.getInt( "gui.items.prev-page.damage" ) )
				.setLore( config.getStringList( "gui.items.prev-page.lore" ) )
				.toItemStack();
		
		
	}
	
	public void show( Player player, int page ) {
		if( page < 0 )
			page = 0;
		
		List<ItemStack> items = data.getItems( player );
		SherGUI gui = new SherGUI( pl, guiTitle, 54 );
		gui.setClickableItems( true );
		fillSides( gui, items, page, player );
		fillItems( gui, items, page );	
		
		gui.open( player );
		
	}
	
	private void fillSides( SherGUI gui, List<ItemStack> items, int page, Player player ) {
		for( int x = 0; x < 9; x++ ) {
			if( x == 2 ) {
 				gui.addItem( guiPrevPageSlot, x );
				gui.doOnClickOf( x, (InventoryClickEvent event) -> {
					if( event.getAction() == InventoryAction.PICKUP_ALL && page != 0 ) {
						gui.clearItems();
						player.closeInventory();
						show( player, page - 1 );
						
					} else
						event.setCancelled( true );
					
				} );
 				
			} else if( x == 6 ) {
				gui.addItem( guiNextPageSlot, x );
				gui.doOnClickOf( x, (InventoryClickEvent event) -> {
					if( event.getAction() == InventoryAction.PICKUP_ALL && page * 36 < items.size() ) {
						gui.clearItems();
						player.closeInventory();
						show( player, page + 1 );
						
					} else 
						event.setCancelled( true );

				} );
				
			} else {
				gui.addItem( guiOutlineSlot, x );
				gui.doOnClickOf( x, (InventoryClickEvent event) -> {
					event.setCancelled( true );
					
				} );
			}
			
		}
		
		for( int x = 45; x < 54; x++ ) {
			gui.addItem( guiOutlineSlot, x );
			gui.doOnClickOf( x, (InventoryClickEvent event) -> {
				event.setCancelled( true );
				
			} );
		}
		
	}
	
	
	private void fillItems( SherGUI gui, final List<ItemStack> items, int page ) {
		int index = (page * 36);
		for( int slot = 9; slot <= 44; slot++ ) {
			if( items.size() > index ) {
				gui.addItem( items.get( index ), slot );
				gui.doOnClickOf( slot, (event) -> { return; } );
				index++;
				
			} else continue;
		}
	}
	
}