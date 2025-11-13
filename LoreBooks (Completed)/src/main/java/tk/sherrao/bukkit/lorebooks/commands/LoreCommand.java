package tk.sherrao.bukkit.lorebooks.commands;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import tk.sherrao.bukkit.lorebooks.BookUtil;
import tk.sherrao.bukkit.lorebooks.LoreBooks;
import tk.sherrao.bukkit.lorebooks.data.LoreBookManager;
import tk.sherrao.bukkit.lorebooks.data.PlayerLoreBooksInventoryManager;
import tk.sherrao.bukkit.utils.ItemBuilder;
import tk.sherrao.bukkit.utils.SherGUI;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherCommand;

public class LoreCommand extends SherCommand {

	protected LoreBookManager lbm;
	protected PlayerLoreBooksInventoryManager plbm;
	
	protected int slots, centerSlot;
	protected SherGUI gui;
	protected ItemStack emptyItem;
	
	protected List<String> userbooks;
	
	protected String noPermsMsg, wrongCmdUsageMsg, notNumberMsg, notPlayerMsg;
	protected Sound noPermsSound, wrongCmdUsageSound, notNumberSound;
	
	public LoreCommand( LoreBooks pl ) {
		super( "lore", pl );
		
		this.lbm = pl.getLoreBookManager();
		this.plbm = pl.getPlayerLoreBookManager();
		
		this.slots = config.getInt( "lorebooks-gui.slots" );
		this.centerSlot = config.getInt( "lorebooks-gui.no-books-item-slot-position" ) - 1;
		this.gui = new SherGUI( pl, config.getString( "lorebooks-gui.title" ), slots );
		this.emptyItem = new ItemBuilder( config.getMaterial( "lorebooks-gui.no-books-item" ) )
				.setName( config.getString( "lorebooks-gui.no-books-item-name" ) )
				.setLore( config.getStringList( "lorebooks-gui.no-books-item-lore" ) )
				.toItemStack();
		
		this.userbooks = new ArrayList<>();
		
		this.noPermsMsg = config.getString( "messages.no-perms" );
		this.wrongCmdUsageMsg = config.getString( "messages.wrong-cmd-usage-lore" );
		this.notNumberMsg = config.getString( "messages.invalid-number" );
		this.notPlayerMsg = config.getString( "messages.you-arent-a-player" );
		this.noPermsSound = config.getSound( "sounds.no-perms" );
		this.wrongCmdUsageSound = config.getSound( "sounds.wrong-cmd-usage-lore" );
		this.notNumberSound = config.getSound( "sounds.invalid-number" );

	}

	@Override
	protected void onExecute( CommandBundle bundle ) {
		if( bundle.isPlayer() ) {
			if( bundle.hasArgs() ) {
				try {
					Player player = (Player) bundle.sender;
					int page = Integer.valueOf( bundle.argAt(0) );
					buildGui( player, page ); 
					gui.open( player );
					
				} catch( NumberFormatException e ) { bundle.messageSound( notNumberMsg.replace( "[input]", bundle.argAt(0) ), notNumberSound ); }
				
			} else 
				bundle.messageSound( wrongCmdUsageMsg.replace( "[input]", "N/A" ), wrongCmdUsageSound );
				
		} else 
			bundle.message( notPlayerMsg );
		
	}
	
	private void buildGui( Player player, int page ) { 
		gui.clearItems();
		gui.setClickableItems( false );
		userbooks.clear();
		userbooks.addAll( plbm.getLoreBooksFor( player ) );
		
		if( userbooks.size() == 0 )
			gui.addItem( emptyItem, centerSlot );
			
		else if( userbooks.size() <= slots || page == 1 ) {
			ListIterator<String> it = userbooks.listIterator();
			for( ;it.hasNext(); ) 
				buildBook( player, it.next(), it.nextIndex() - 1 );

		} else {
			int lastIndex = ((page * slots) + slots) > userbooks.size() ? userbooks.size() : ((page * slots) + slots);
			ListIterator<String> it = userbooks.subList( (page - 1) * slots, lastIndex ).listIterator();
			for( ;it.hasNext(); ) 
				buildBook( player, it.next(), it.nextIndex() - 1 );
				
		}
	}
	
	private void buildBook( Player player, String book, int index ) {
		ItemStack stack = lbm.getLoreBook( book );
		gui.addItem( stack, index );
		gui.doOnClickOf( index, (event) -> {
			BookUtil.openBook( lbm.getLoreBook( book ), player );
			
		} );
	}

}