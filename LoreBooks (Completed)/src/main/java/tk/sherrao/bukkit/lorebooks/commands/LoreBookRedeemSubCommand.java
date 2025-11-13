package tk.sherrao.bukkit.lorebooks.commands;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.command.CommandException;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.BookMeta;

import tk.sherrao.bukkit.lorebooks.LoreBooks;
import tk.sherrao.bukkit.lorebooks.data.LoreBookManager;
import tk.sherrao.bukkit.lorebooks.data.PlayerLoreBooksInventoryManager;
import tk.sherrao.bukkit.utils.command.CommandBundle;
import tk.sherrao.bukkit.utils.command.SherSubCommand;

public class LoreBookRedeemSubCommand extends SherSubCommand {

	protected LoreBookManager lbm;
	protected PlayerLoreBooksInventoryManager plbim;
	
	protected String notEnoughArgsMsg, nonExistenceMsg, bookUnlockedForMsg, bookUnlockedMsg, invalidPlayerMsg;
	protected Sound notEnoughArgsSound, nonExistenceSound, bookUnlockedForSound, bookUnlockedSound, invalidPlayerSound;
	
	public LoreBookRedeemSubCommand( LoreBooks pl ) {
		super( "redeem", pl );
	
		this.lbm = pl.getLoreBookManager();
		this.plbim = pl.getPlayerLoreBookManager();
		
		this.notEnoughArgsMsg = config.getString( "messages.wrong-cmd-usage-lorebook" );
		this.nonExistenceMsg = config.getString( "messages.books.non-existent" );
		this.bookUnlockedForMsg = config.getString( "messages.books.unlocked-successfully-for" );
		this.bookUnlockedMsg = config.getString( "messages.books.unlocked-successfully" );
		this.invalidPlayerMsg = config.getString( "messages.invalid-player" );
		this.notEnoughArgsSound = config.getSound( "sounds.wrong-cmd-usage-lorebook" );
		this.nonExistenceSound = config.getSound( "sounds.books.non-existent" );
		this.bookUnlockedForSound = config.getSound( "sounds.books.unlocked-successfully-for" );
		this.bookUnlockedSound = config.getSound( "sounds.books.unlocked-successfully" );
		
	}

	@Override
	public void onExecute( CommandBundle bundle ) {
		if( !bundle.argsLessThan(3) ) {
			try {
				Player receiver = Bukkit.matchPlayer( bundle.argAt(1) ).get(0);
				String id = bundle.argAt(2);
				if( id.equals( "*" ) )
					for( String str : lbm.getAllLoreBooks() )
						plbim.addLoreBookFor( receiver, str );
				
				if( receiver != null ) {
					if( lbm.isLoreBook(id) ) {
						ItemStack book = lbm.getLoreBook(id);
						String name = ((BookMeta) book.getItemMeta()).getTitle();
						plbim.addLoreBookFor( receiver, id );
						receiver.sendMessage( bookUnlockedMsg.replace( "[name]", name ) );
						receiver.playSound( receiver.getLocation(), bookUnlockedSound, 1F, 1F );
						bundle.messageSound( bookUnlockedForMsg.replace( "[name]", name )
								.replace( "[player]", receiver.getName() ), bookUnlockedForSound );

					} else
						bundle.messageSound( nonExistenceMsg.replace( "[input]", id ), nonExistenceSound );
						
				} else
					bundle.messageSound( invalidPlayerMsg.replace( "[input]", bundle.argAt(0) ), invalidPlayerSound );
				
			} catch( CommandException | IndexOutOfBoundsException e ) {
				bundle.messageSound( invalidPlayerMsg.replace( "[input]", bundle.argAt(0) ), invalidPlayerSound );
				
			} 
			
		} else
			bundle.messageSound( notEnoughArgsMsg.replace( "[cmd]", bundle.alias ), notEnoughArgsSound );

	}
	
	@Override
	public List<String> onTab( CommandBundle bundle ) {
		if( bundle.argsLessThan(2) ) {
			List<String> list = new ArrayList<>( Bukkit.getOnlinePlayers().size() );
			for( Player player : Bukkit.getOnlinePlayers() ) 
				list.add( player.getName() );
			
			return list;
			
		} else if( bundle.argsEqualTo(3) ) { 
			return lbm.getAllLoreBooks();

		} else
			return null;
	
	}	
}